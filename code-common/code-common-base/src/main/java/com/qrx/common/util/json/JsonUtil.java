package com.qrx.common.util.json;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * JSON工具类
 *
 * <p>提供JSON序列化与反序列化功能，基于Jackson实现</p>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public final class JsonUtil {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private static final ObjectMapper IGNORE_NULL_MAPPER = new ObjectMapper();

    static {
        OBJECT_MAPPER.registerModule(new JavaTimeModule());
        OBJECT_MAPPER.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        OBJECT_MAPPER.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        OBJECT_MAPPER.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));

        IGNORE_NULL_MAPPER.registerModule(new JavaTimeModule());
        IGNORE_NULL_MAPPER.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        IGNORE_NULL_MAPPER.disable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);
        IGNORE_NULL_MAPPER.setSerializationInclusion(JsonInclude.Include.NON_NULL);
        IGNORE_NULL_MAPPER.setDateFormat(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss"));
    }

    /**
     * 私有构造函数，防止实例化
     */
    private JsonUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * 将对象序列化为JSON字符串
     *
     * @param obj 待序列化的对象
     * @return JSON字符串
     */
    public static String toJson(final Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return OBJECT_MAPPER.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize object to JSON", e);
        }
    }

    /**
     * 将对象序列化为JSON字符串（忽略null值）
     *
     * @param obj 待序列化的对象
     * @return JSON字符串
     */
    public static String toJsonIgnoreNull(final Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return IGNORE_NULL_MAPPER.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize object to JSON", e);
        }
    }

    /**
     * 将对象序列化为格式化JSON字符串
     *
     * @param obj 待序列化的对象
     * @return 格式化后的JSON字符串
     */
    public static String toJsonPretty(final Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return OBJECT_MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to serialize object to pretty JSON", e);
        }
    }

    /**
     * 将JSON字符串反序列化为对象
     *
     * @param json  JSON字符串
     * @param clazz 目标类型
     * @param <T>   类型参数
     * @return 反序列化后的对象
     */
    public static <T> T fromJson(final String json, final Class<T> clazz) {
        if (json == null || clazz == null) {
            return null;
        }
        try {
            return OBJECT_MAPPER.readValue(json, clazz);
        } catch (IOException e) {
            throw new RuntimeException("Failed to deserialize JSON to object", e);
        }
    }

    /**
     * 将JSON字符串反序列化为复杂类型对象
     *
     * <p>适用于泛型类型，如 List&lt;User&gt;、Map&lt;String, User&gt;等</p>
     *
     * @param json         JSON字符串
     * @param typeReference 类型引用
     * @param <T>          类型参数
     * @return 反序列化后的对象
     */
    public static <T> T fromJson(final String json, final TypeReference<T> typeReference) {
        if (json == null || typeReference == null) {
            return null;
        }
        try {
            return OBJECT_MAPPER.readValue(json, typeReference);
        } catch (IOException e) {
            throw new RuntimeException("Failed to deserialize JSON to object", e);
        }
    }

    /**
     * 将JSON字符串反序列化为List
     *
     * @param json  JSON字符串
     * @param clazz 列表元素类型
     * @param <T>   类型参数
     * @return 反序列化后的列表
     */
    public static <T> List<T> fromJsonToList(final String json, final Class<T> clazz) {
        if (json == null || clazz == null) {
            return null;
        }
        try {
            JavaType javaType = OBJECT_MAPPER.getTypeFactory().constructCollectionType(List.class, clazz);
            return OBJECT_MAPPER.readValue(json, javaType);
        } catch (IOException e) {
            throw new RuntimeException("Failed to deserialize JSON to List", e);
        }
    }

    /**
     * 将JSON字符串反序列化为Set
     *
     * @param json  JSON字符串
     * @param clazz 集合元素类型
     * @param <T>   类型参数
     * @return 反序列化后的集合
     */
    public static <T> Set<T> fromJsonToSet(final String json, final Class<T> clazz) {
        if (json == null || clazz == null) {
            return null;
        }
        try {
            JavaType javaType = OBJECT_MAPPER.getTypeFactory().constructCollectionType(Set.class, clazz);
            return OBJECT_MAPPER.readValue(json, javaType);
        } catch (IOException e) {
            throw new RuntimeException("Failed to deserialize JSON to Set", e);
        }
    }

    /**
     * 将JSON字符串反序列化为Map
     *
     * @param json      JSON字符串
     * @param keyClass  键类型
     * @param valueClass 值类型
     * @param <K>       键类型参数
     * @param <V>       值类型参数
     * @return 反序列化后的Map
     */
    public static <K, V> Map<K, V> fromJsonToMap(final String json, final Class<K> keyClass, final Class<V> valueClass) {
        if (json == null) {
            return null;
        }
        try {
            JavaType javaType = OBJECT_MAPPER.getTypeFactory().constructMapType(Map.class, keyClass, valueClass);
            return OBJECT_MAPPER.readValue(json, javaType);
        } catch (IOException e) {
            throw new RuntimeException("Failed to deserialize JSON to Map", e);
        }
    }

    /**
     * 将JSON字符串反序列化为HashMap
     *
     * @param json JSON字符串
     * @return 反序列化后的HashMap
     */
    public static Map<String, Object> fromJsonToMap(final String json) {
        if (json == null) {
            return null;
        }
        try {
            return OBJECT_MAPPER.readValue(json, new TypeReference<Map<String, Object>>() {});
        } catch (IOException e) {
            throw new RuntimeException("Failed to deserialize JSON to Map", e);
        }
    }

    /**
     * 判断字符串是否为有效的JSON
     *
     * @param json JSON字符串
     * @return true-是有效的JSON，false-不是有效的JSON
     */
    public static boolean isValidJson(final String json) {
        if (json == null) {
            return false;
        }
        try {
            OBJECT_MAPPER.readTree(json);
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    /**
     * 深拷贝对象
     *
     * <p>通过JSON序列化和反序列化实现对象的深拷贝</p>
     *
     * @param obj   待拷贝的对象
     * @param clazz 目标类型
     * @param <T>   类型参数
     * @return 深拷贝后的对象
     */
    public static <T> T deepCopy(final Object obj, final Class<T> clazz) {
        if (obj == null) {
            return null;
        }
        String json = toJson(obj);
        return fromJson(json, clazz);
    }

    /**
     * 更新对象的部分属性
     *
     * <p>将json中的非null值更新到目标对象中</p>
     *
     * @param target 目标对象
     * @param json   包含更新值的JSON字符串
     */
    public static void updateObject(final Object target, final String json) {
        if (target == null || json == null) {
            return;
        }
        try {
            OBJECT_MAPPER.readerForUpdating(target).readValue(json);
        } catch (IOException e) {
            throw new RuntimeException("Failed to update object", e);
        }
    }

    /**
     * 将对象转换为Map
     *
     * @param obj 待转换的对象
     * @return 转换后的Map
     */
    public static Map<String, Object> toMap(final Object obj) {
        if (obj == null) {
            return null;
        }
        return OBJECT_MAPPER.convertValue(obj, new TypeReference<Map<String, Object>>() {});
    }

    /**
     * 将Map转换为对象
     *
     * @param map   Map对象
     * @param clazz 目标类型
     * @param <T>   类型参数
     * @return 转换后的对象
     */
    public static <T> T fromMap(final Map<String, Object> map, final Class<T> clazz) {
        if (map == null || clazz == null) {
            return null;
        }
        return OBJECT_MAPPER.convertValue(map, clazz);
    }

    /**
     * 获取ObjectMapper实例
     *
     * @return ObjectMapper实例
     */
    public static ObjectMapper getObjectMapper() {
        return OBJECT_MAPPER;
    }
}
