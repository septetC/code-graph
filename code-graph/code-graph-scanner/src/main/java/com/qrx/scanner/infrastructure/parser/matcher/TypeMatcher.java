package com.qrx.scanner.infrastructure.parser.matcher;


import com.qrx.scanner.infrastructure.common.constant.ParserConstant;
import org.springframework.stereotype.Component;

/**
 * 类型匹配器
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Component
public class TypeMatcher {

    /**
     * 根据引用查找Service实现类
     *
     * @param ref 引用名
     * @return 可能的实现类名
     */
    public String resolveServiceImplementation(String ref) {
        String lowerRef = ref.toLowerCase();

        // 处理 IUserService -> UserServiceImpl
        if (lowerRef.startsWith("i") && lowerRef.endsWith(ParserConstant.ClassSuffix.SERVICE_SUFFIX)) {
            return ref.substring(1).replace(ParserConstant.ClassSuffix.SERVICE_SUFFIX,
                    ParserConstant.ClassSuffix.SERVICE_IMPL_SUFFIX);
        }

        // 处理 UserService -> UserServiceImpl
        if (lowerRef.endsWith(ParserConstant.ClassSuffix.SERVICE_SUFFIX)) {
            return ref + "impl";
        }

        return ref;
    }
}