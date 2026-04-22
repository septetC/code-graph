package com.qrx.scanner.infrastructure.parser.matcher;

import com.qrx.scanner.domain.java.*;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 调用链匹配器
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Component
@RequiredArgsConstructor
public class CallChainMatcher {
    private static final Logger logger = LogManager.getLogger(CallChainMatcher.class);

    private final TypeMatcher typeMatcher;

    /**
     * 构建完整调用链
     *
     * @param parseResult 解析结果
     * @return 调用链列表
     */
    public List<CallChain> buildChains(ParseResult parseResult) {
        if (parseResult == null) {
            return Collections.emptyList();
        }

        List<CallChain> chains = new ArrayList<>();

        Map<String, ParsedService> serviceMap = buildServiceMap(parseResult.getServices());
        Map<String, ParsedMapper> mapperMap = buildMapperMap(parseResult.getMappers());

        for (ParsedController controller : parseResult.getControllers()) {
            for (ParsedHttpMethod method : controller.getMethods()) {
                chains.addAll(buildChainsForMethod(controller, method, serviceMap, mapperMap));
            }
        }

        logger.info("Built {} call chains", chains.size());
        return chains;
    }

    /**
     * 构建Service索引
     *
     * @param services Service列表
     * @return Service索引Map
     */
    private Map<String, ParsedService> buildServiceMap(List<ParsedService> services) {
        return services.stream()
                .collect(Collectors.toMap(
                        s -> s.getClassName().toLowerCase(),
                        s -> s,
                        (a, b) -> a
                ));
    }

    /**
     * 构建Mapper索引
     *
     * @param mappers Mapper列表
     * @return Mapper索引Map
     */
    private Map<String, ParsedMapper> buildMapperMap(List<ParsedMapper> mappers) {
        return mappers.stream()
                .collect(Collectors.toMap(
                        m -> m.getClassName().toLowerCase(),
                        m -> m,
                        (a, b) -> a
                ));
    }

    /**
     * 为单个HTTP方法构建调用链
     *
     * @param controller Controller信息
     * @param method     HTTP方法信息
     * @param serviceMap Service索引
     * @param mapperMap  Mapper索引
     * @return 调用链列表
     */
    private List<CallChain> buildChainsForMethod(ParsedController controller,
                                                 ParsedHttpMethod method,
                                                 Map<String, ParsedService> serviceMap,
                                                 Map<String, ParsedMapper> mapperMap) {
        List<CallChain> chains = new ArrayList<>();

        for (String serviceRef : method.getCalledServices()) {
            ParsedService service = findService(serviceRef, serviceMap);

            CallChain chain = CallChain.builder()
                    .controller(controller)
                    .controllerMethod(method)
                    .service(service)
                    .mappers(new ArrayList<>())
                    .tables(new ArrayList<>())
                    .fields(new ArrayList<>())
                    .build();

            if (service != null) {
                enrichChainWithMappers(chain, service, mapperMap);
            }

            chains.add(chain);
        }

        // 如果没有调用任何Service，也记录一条调用链
        if (method.getCalledServices().isEmpty()) {
            CallChain chain = CallChain.builder()
                    .controller(controller)
                    .controllerMethod(method)
                    .mappers(new ArrayList<>())
                    .tables(new ArrayList<>())
                    .fields(new ArrayList<>())
                    .build();
            chains.add(chain);
        }

        return chains;
    }

    /**
     * 查找Service
     *
     * @param ref        引用名
     * @param serviceMap Service索引
     * @return Service信息
     */
    private ParsedService findService(String ref, Map<String, ParsedService> serviceMap) {
        String key = ref.toLowerCase();

        if (serviceMap.containsKey(key)) {
            return serviceMap.get(key);
        }

        String resolvedName = typeMatcher.resolveServiceImplementation(ref);
        return serviceMap.get(resolvedName.toLowerCase());
    }

    /**
     * 丰富调用链中的Mapper信息
     *
     * @param chain     调用链
     * @param service   Service信息
     * @param mapperMap Mapper索引
     */
    private void enrichChainWithMappers(CallChain chain,
                                        ParsedService service,
                                        Map<String, ParsedMapper> mapperMap) {
        for (ParsedServiceMethod svcMethod : service.getMethods()) {
            for (String mapperRef : svcMethod.getCalledMappers()) {
                ParsedMapper mapper = findMapper(mapperRef, mapperMap);
                if (mapper != null) {
                    chain.getMappers().add(mapper);
                }
            }
        }
    }

    /**
     * 查找Mapper
     *
     * @param ref       引用名
     * @param mapperMap Mapper索引
     * @return Mapper信息
     */
    private ParsedMapper findMapper(String ref, Map<String, ParsedMapper> mapperMap) {
        return mapperMap.get(ref.toLowerCase());
    }
}