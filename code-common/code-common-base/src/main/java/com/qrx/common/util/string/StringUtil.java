package com.qrx.common.util.string;

import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * 字符串工具类
 *
 * <p>提供常用的字符串操作方法，包括判空、格式化、正则匹配等功能</p>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public final class StringUtil {

    /**
     * 空字符串常量
     */
    public static final String EMPTY = "";

    /**
     * 私有构造函数，防止实例化
     */
    private StringUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * 判断字符串是否为空
     *
     * @param str 待判断的字符串
     * @return true-为空，false-非空
     */
    public static boolean isEmpty(final String str) {
        return str == null || str.length() == 0;
    }

    /**
     * 判断字符串是否为空白
     *
     * @param str 待判断的字符串
     * @return true-为空白，false-非空白
     */
    public static boolean isBlank(final String str) {
        if (isEmpty(str)) {
            return true;
        }
        for (int i = 0; i < str.length(); i++) {
            if (!Character.isWhitespace(str.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断字符串是否不为空
     *
     * @param str 待判断的字符串
     * @return true-非空，false-为空
     */
    public static boolean isNotEmpty(final String str) {
        return !isEmpty(str);
    }

    /**
     * 判断字符串是否不为空白
     *
     * @param str 待判断的字符串
     * @return true-非空白，false-为空白
     */
    public static boolean isNotBlank(final String str) {
        return !isBlank(str);
    }

    /**
     * 字符串首字母大写
     *
     * @param str 待转换的字符串
     * @return 首字母大写的字符串
     */
    public static String capitalize(final String str) {
        if (isEmpty(str)) {
            return str;
        }
        return Character.toTitleCase(str.charAt(0)) + str.substring(1);
    }

    /**
     * 字符串首字母小写
     *
     * @param str 待转换的字符串
     * @return 首字母小写的字符串
     */
    public static String uncapitalize(final String str) {
        if (isEmpty(str)) {
            return str;
        }
        return Character.toLowerCase(str.charAt(0)) + str.substring(1);
    }

    /**
     * 字符串格式化
     *
     * <p>使用{@link String#format}方法进行格式化</p>
     *
     * @param template 格式化模板
     * @param args     参数列表
     * @return 格式化后的字符串
     */
    public static String format(final String template, final Object... args) {
        if (isEmpty(template)) {
            return template;
        }
        return String.format(template, args);
    }

    /**
     * 将字符串转换为Long类型
     *
     * @param str 待转换的字符串
     * @return 转换后的Long值，转换失败返回null
     */
    public static Long toLong(final String str) {
        if (isEmpty(str)) {
            return null;
        }
        try {
            return Long.parseLong(str.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * 将字符串转换为Integer类型
     *
     * @param str 待转换的字符串
     * @return 转换后的Integer值，转换失败返回null
     */
    public static Integer toInteger(final String str) {
        if (isEmpty(str)) {
            return null;
        }
        try {
            return Integer.parseInt(str.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * 将字符串转换为Double类型
     *
     * @param str 待转换的字符串
     * @return 转换后的Double值，转换失败返回null
     */
    public static Double toDouble(final String str) {
        if (isEmpty(str)) {
            return null;
        }
        try {
            return Double.parseDouble(str.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    /**
     * 将字符串转换为Boolean类型
     *
     * <p>字符串"true"（不区分大小写）返回true，否则返回false</p>
     *
     * @param str 待转换的字符串
     * @return 转换后的Boolean值
     */
    public static Boolean toBoolean(final String str) {
        if (isEmpty(str)) {
            return false;
        }
        return Boolean.parseBoolean(str.trim());
    }

    /**
     * 判断字符串是否匹配指定正则表达式
     *
     * @param str     待匹配的字符串
     * @param regex   正则表达式
     * @return true-匹配成功，false-匹配失败
     */
    public static boolean matches(final String str, final String regex) {
        if (isEmpty(str) || isEmpty(regex)) {
            return false;
        }
        return Pattern.matches(regex, str);
    }

    /**
     * 判断字符串是否包含指定子串（忽略大小写）
     *
     * @param str       主字符串
     * @param searchStr 待查找的子串
     * @return true-包含，false-不包含
     */
    public static boolean containsIgnoreCase(final String str, final String searchStr) {
        if (isEmpty(str) || isEmpty(searchStr)) {
            return false;
        }
        return str.toLowerCase().contains(searchStr.toLowerCase());
    }

    /**
     * 字符串脱敏处理
     *
     * <p>对字符串进行部分字符替换，常用于手机号、身份证等敏感信息显示</p>
     *
     * @param str   待脱敏的字符串
     * @param start 开始脱敏的索引位置（从0开始）
     * @param end   结束脱敏的索引位置（exclusive）
     * @param pad   用于替换的字符
     * @return 脱敏后的字符串
     */
    public static String mask(final String str, final int start, final int end, final char pad) {
        if (isEmpty(str)) {
            return str;
        }
        if (start < 0 || end > str.length() || start >= end) {
            return str;
        }
        StringBuilder sb = new StringBuilder(str);
        for (int i = start; i < end; i++) {
            sb.setCharAt(i, pad);
        }
        return sb.toString();
    }

    /**
     * 手机号脱敏
     *
     * <p>显示前3位和后4位数字，中间用*替代</p>
     *
     * @param phone 待脱敏的手机号
     * @return 脱敏后的手机号
     */
    public static String maskPhone(final String phone) {
        if (isEmpty(phone) || phone.length() < 7) {
            return phone;
        }
        return mask(phone, 3, phone.length() - 4, '*');
    }

    /**
     * 邮箱脱敏
     *
     * <p>显示邮箱前缀的前2位和后缀的域名部分，中间用***替代</p>
     *
     * @param email 待脱敏的邮箱
     * @return 脱敏后的邮箱
     */
    public static String maskEmail(final String email) {
        if (isEmpty(email) || !email.contains("@")) {
            return email;
        }
        String[] parts = email.split("@");
        String prefix = parts[0];
        if (prefix.length() <= 2) {
            return prefix.charAt(0) + "***@" + parts[1];
        }
        return prefix.substring(0, 2) + "***@" + parts[1];
    }

    /**
     * 字符串截断
     *
     * <p>如果字符串长度超过指定长度，则截断并添加后缀</p>
     *
     * @param str       待截断的字符串
     * @param maxLength 最大长度
     * @param suffix    截断后缀
     * @return 截断后的字符串
     */
    public static String truncate(final String str, final int maxLength, final String suffix) {
        if (isEmpty(str) || str.length() <= maxLength) {
            return str;
        }
        return str.substring(0, maxLength) + (suffix != null ? suffix : EMPTY);
    }

    /**
     * 将集合转换为逗号分隔的字符串
     *
     * @param collection 待转换的集合
     * @return 逗号分隔的字符串
     */
    public static String join(final Collection<?> collection) {
        return join(collection, ",");
    }

    /**
     * 将集合转换为指定分隔符分隔的字符串
     *
     * @param collection 待转换的集合
     * @param separator   分隔符
     * @return 分隔符分隔的字符串
     */
    public static String join(final Collection<?> collection, final String separator) {
        if (collection == null || collection.isEmpty()) {
            return EMPTY;
        }
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (Object item : collection) {
            if (!first) {
                sb.append(separator);
            }
            sb.append(item);
            first = false;
        }
        return sb.toString();
    }

    /**
     * 将数组转换为逗号分隔的字符串
     *
     * @param array 待转换的数组
     * @return 逗号分隔的字符串
     */
    public static String join(final Object[] array) {
        return join(array, ",");
    }

    /**
     * 将数组转换为指定分隔符分隔的字符串
     *
     * @param array     待转换的数组
     * @param separator 分隔符
     * @return 分隔符分隔的字符串
     */
    public static String join(final Object[] array, final String separator) {
        if (array == null || array.length == 0) {
            return EMPTY;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < array.length; i++) {
            if (i > 0) {
                sb.append(separator);
            }
            sb.append(array[i]);
        }
        return sb.toString();
    }

    /**
     * 重复指定次数的字符串
     *
     * @param str   待重复的字符串
     * @param times 重复次数
     * @return 重复后的字符串
     */
    public static String repeat(final String str, final int times) {
        if (isEmpty(str) || times <= 0) {
            return EMPTY;
        }
        StringBuilder sb = new StringBuilder(str.length() * times);
        for (int i = 0; i < times; i++) {
            sb.append(str);
        }
        return sb.toString();
    }

    /**
     * 替换字符串中的多个占位符
     *
     * <p>占位符格式为{0}、{1}、{2}...</p>
     *
     * @param template 模板字符串
     * @param args     参数数组
     * @return 替换后的字符串
     */
    public static String replacePlaceholders(final String template, final Object... args) {
        if (isEmpty(template) || args == null || args.length == 0) {
            return template;
        }
        String result = template;
        for (int i = 0; i < args.length; i++) {
            result = result.replace("{" + i + "}", args[i] == null ? "null" : args[i].toString());
        }
        return result;
    }

    /**
     * 驼峰转下划线
     *
     * <p>将驼峰命名格式转换为下划线命名格式</p>
     * <p>例如：userName -> user_name, userId -> user_id</p>
     *
     * @param str 驼峰格式的字符串
     * @return 下划线格式的字符串
     */
    public static String camelToUnderscore(final String str) {
        if (isEmpty(str)) {
            return str;
        }
        return str.replaceAll("([A-Z])", "_$1").toLowerCase().replaceAll("^_", "");
    }

    /**
     * 下划线转驼峰
     *
     * <p>将下划线命名格式转换为驼峰命名格式</p>
     * <p>例如：user_name -> userName, user_id -> userId</p>
     *
     * @param str 下划线格式的字符串
     * @return 驼峰格式的字符串
     */
    public static String underscoreToCamel(final String str) {
        if (isEmpty(str)) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        boolean upperNext = false;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == '_') {
                upperNext = true;
            } else if (upperNext) {
                sb.append(Character.toUpperCase(c));
                upperNext = false;
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * 判断字符串中是否包含中文字符
     *
     * @param str 待检查的字符串
     * @return true-包含中文，false-不包含中文
     */
    public static boolean containsChinese(final String str) {
        if (isEmpty(str)) {
            return false;
        }
        for (char c : str.toCharArray()) {
            if (Character.UnicodeBlock.of(c) == Character.UnicodeBlock.CJK_UNIFIED_IDEOGRAPHS) {
                return true;
            }
        }
        return false;
    }

    /**
     * 移除字符串两端的空白字符
     *
     * @param str 待处理的字符串
     * @return 移除两端空白后的字符串
     */
    public static String trim(final String str) {
        return str == null ? null : str.trim();
    }

    /**
     * 移除字符串两端的空白字符，如果为null则返回空字符串
     *
     * @param str 待处理的字符串
     * @return 移除两端空白后的字符串，为null时返回空字符串
     */
    public static String trimToEmpty(final String str) {
        return str == null ? EMPTY : str.trim();
    }

    /**
     * 移除字符串两端的空白字符，如果为null或空白则返回null
     *
     * @param str 待处理的字符串
     * @return 移除两端空白后的字符串，为null或空白时返回null
     */
    public static String trimToNull(final String str) {
        String trimmed = trim(str);
        return isEmpty(trimmed) ? null : trimmed;
    }

    /**
     * 判断两个字符串是否相等（忽略大小写）
     *
     * @param str1 第一个字符串
     * @param str2 第二个字符串
     * @return true-相等，false-不相等
     */
    public static boolean equalsIgnoreCase(final String str1, final String str2) {
        if (str1 == null) {
            return str2 == null;
        }
        return str1.equalsIgnoreCase(str2);
    }

    /**
     * 判断两个字符串是否相等
     *
     * @param str1 第一个字符串
     * @param str2 第二个字符串
     * @return true-相等，false-不相等
     */
    public static boolean equals(final String str1, final String str2) {
        if (str1 == null) {
            return str2 == null;
        }
        return str1.equals(str2);
    }

    /**
     * 返回字符串的字节数组表示
     *
     * @param str     字符串
     * @param charset 字符编码
     * @return 字节数组
     */
    public static byte[] getBytes(final String str, final String charset) {
        if (isEmpty(str)) {
            return new byte[0];
        }
        try {
            return str.getBytes(charset);
        } catch (Exception e) {
            return str.getBytes();
        }
    }

    /**
     * 从字节数组创建字符串
     *
     * @param bytes   字节数组
     * @param charset 字符编码
     * @return 字符串
     */
    public static String newString(final byte[] bytes, final String charset) {
        if (bytes == null || bytes.length == 0) {
            return EMPTY;
        }
        try {
            return new String(bytes, charset);
        } catch (Exception e) {
            return new String(bytes);
        }
    }

    /**
     * 左填充字符串到指定长度
     *
     * @param str     待填充的字符串
     * @param length  目标长度
     * @param padChar 填充字符
     * @return 填充后的字符串
     */
    public static String leftPad(final String str, final int length, final char padChar) {
        if (str == null) {
            return null;
        }
        int pads = length - str.length();
        if (pads <= 0) {
            return str;
        }
        return repeat(String.valueOf(padChar), pads) + str;
    }

    /**
     * 右填充字符串到指定长度
     *
     * @param str     待填充的字符串
     * @param length  目标长度
     * @param padChar 填充字符
     * @return 填充后的字符串
     */
    public static String rightPad(final String str, final int length, final char padChar) {
        if (str == null) {
            return null;
        }
        int pads = length - str.length();
        if (pads <= 0) {
            return str;
        }
        return str + repeat(String.valueOf(padChar), pads);
    }

    /**
     * 将Map转换为URL查询参数字符串
     *
     * @param map Map对象
     * @return URL查询参数字符串
     */
    public static String mapToUrlParams(final Map<String, ?> map) {
        if (map == null || map.isEmpty()) {
            return EMPTY;
        }
        StringBuilder sb = new StringBuilder();
        boolean first = true;
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            if (!first) {
                sb.append("&");
            }
            sb.append(entry.getKey()).append("=").append(entry.getValue());
            first = false;
        }
        return sb.toString();
    }
}
