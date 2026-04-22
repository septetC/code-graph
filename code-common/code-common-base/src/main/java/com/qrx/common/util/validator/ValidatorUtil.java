package com.qrx.common.util.validator;

import java.util.Collection;
import java.util.Map;
import java.util.regex.Pattern;

/**
 * 参数校验工具类
 *
 * <p>提供常用的参数校验方法，包括非空、格式、范围等校验</p>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public final class ValidatorUtil {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$"
    );

    private static final Pattern PHONE_PATTERN = Pattern.compile("^1[3-9]\\d{9}$");

    private static final Pattern ID_CARD_PATTERN = Pattern.compile(
            "^[1-9]\\d{5}(18|19|20)\\d{2}(0[1-9]|1[0-2])(0[1-9]|[12]\\d|3[01])\\d{3}[\\dXx]$"
    );

    private static final Pattern URL_PATTERN = Pattern.compile(
            "^(https?|ftp)://[a-zA-Z0-9-]+(\\.[a-zA-Z0-9-]+)+([/?].*)?$"
    );

    private static final Pattern IP_PATTERN = Pattern.compile(
            "^((25[0-5]|2[0-4]\\d|[01]?\\d\\d?)\\.){3}(25[0-5]|2[0-4]\\d|[01]?\\d\\d?)$"
    );

    private static final Pattern ZIP_CODE_PATTERN = Pattern.compile("^\\d{6}$");

    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9_]{4,16}$");

    private static final Pattern PASSWORD_PATTERN = Pattern.compile(
            "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)[a-zA-Z\\d@$!%*?&]{8,16}$"
    );

    /**
     * 私有构造函数，防止实例化
     */
    private ValidatorUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * 判断对象是否为空
     *
     * @param obj 待校验的对象
     * @return true-为空，false-非空
     */
    public static boolean isNull(final Object obj) {
        return obj == null;
    }

    /**
     * 判断对象是否非空
     *
     * @param obj 待校验的对象
     * @return true-非空，false-为空
     */
    public static boolean isNotNull(final Object obj) {
        return obj != null;
    }

    /**
     * 判断字符串是否为空
     *
     * @param str 待校验的字符串
     * @return true-为空，false-非空
     */
    public static boolean isEmpty(final String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     * 判断字符串是否非空
     *
     * @param str 待校验的字符串
     * @return true-非空，false-为空
     */
    public static boolean isNotEmpty(final String str) {
        return !isEmpty(str);
    }

    /**
     * 判断集合是否为空
     *
     * @param collection 待校验的集合
     * @return true-为空，false-非空
     */
    public static boolean isEmpty(final Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    /**
     * 判断集合是否非空
     *
     * @param collection 待校验的集合
     * @return true-非空，false-为空
     */
    public static boolean isNotEmpty(final Collection<?> collection) {
        return !isEmpty(collection);
    }

    /**
     * 判断Map是否为空
     *
     * @param map 待校验的Map
     * @return true-为空，false-非空
     */
    public static boolean isEmpty(final Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    /**
     * 判断Map是否非空
     *
     * @param map 待校验的Map
     * @return true-非空，false-为空
     */
    public static boolean isNotEmpty(final Map<?, ?> map) {
        return !isEmpty(map);
    }

    /**
     * 判断数组是否为空
     *
     * @param array 待校验的数组
     * @return true-为空，false-非空
     */
    public static boolean isEmpty(final Object[] array) {
        return array == null || array.length == 0;
    }

    /**
     * 判断数组是否非空
     *
     * @param array 待校验的数组
     * @return true-非空，false-为空
     */
    public static boolean isNotEmpty(final Object[] array) {
        return !isEmpty(array);
    }

    /**
     * 校验字符串非空，如果为空则抛出异常
     *
     * @param str       待校验的字符串
     * @param fieldName 字段名称
     * @throws IllegalArgumentException 如果字符串为空
     */
    public static void requireNonEmpty(final String str, final String fieldName) {
        if (isEmpty(str)) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }

    /**
     * 校验对象非空，如果为空则抛出异常
     *
     * @param obj       待校验的对象
     * @param fieldName 字段名称
     * @throws IllegalArgumentException 如果对象为空
     */
    public static void requireNonNull(final Object obj, final String fieldName) {
        if (obj == null) {
            throw new IllegalArgumentException(fieldName + " cannot be null");
        }
    }

    /**
     * 校验集合非空，如果为空则抛出异常
     *
     * @param collection 待校验的集合
     * @param fieldName  字段名称
     * @throws IllegalArgumentException 如果集合为空
     */
    public static void requireNonEmpty(final Collection<?> collection, final String fieldName) {
        if (isEmpty(collection)) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
    }

    /**
     * 判断字符串长度是否在指定范围内
     *
     * @param str   待校验的字符串
     * @param min   最小长度
     * @param max   最大长度
     * @return true-在范围内，false-不在范围内
     */
    public static boolean isLengthInRange(final String str, final int min, final int max) {
        if (str == null) {
            return false;
        }
        int length = str.length();
        return length >= min && length <= max;
    }

    /**
     * 判断数值是否在指定范围内
     *
     * @param value 待校验的数值
     * @param min   最小值
     * @param max   最大值
     * @return true-在范围内，false-不在范围内
     */
    public static boolean isInRange(final long value, final long min, final long max) {
        return value >= min && value <= max;
    }

    /**
     * 判断数值是否在指定范围内
     *
     * @param value 待校验的数值
     * @param min   最小值
     * @param max   最大值
     * @return true-在范围内，false-不在范围内
     */
    public static boolean isInRange(final double value, final double min, final double max) {
        return value >= min && value <= max;
    }

    /**
     * 判断邮箱格式是否正确
     *
     * @param email 邮箱地址
     * @return true-格式正确，false-格式错误
     */
    public static boolean isEmail(final String email) {
        if (isEmpty(email)) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches();
    }

    /**
     * 判断手机号格式是否正确
     *
     * @param phone 手机号
     * @return true-格式正确，false-格式错误
     */
    public static boolean isPhone(final String phone) {
        if (isEmpty(phone)) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches();
    }

    /**
     * 判断身份证号格式是否正确
     *
     * @param idCard 身份证号
     * @return true-格式正确，false-格式错误
     */
    public static boolean isIdCard(final String idCard) {
        if (isEmpty(idCard)) {
            return false;
        }
        if (!ID_CARD_PATTERN.matcher(idCard).matches()) {
            return false;
        }
        if (idCard.length() == 18) {
            try {
                int[] factors = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};
                char[] checkCodes = {'1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'};
                int sum = 0;
                for (int i = 0; i < 17; i++) {
                    sum += Character.getNumericValue(idCard.charAt(i)) * factors[i];
                }
                char checkCode = checkCodes[sum % 11];
                return checkCode == Character.toUpperCase(idCard.charAt(17));
            } catch (Exception e) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断URL格式是否正确
     *
     * @param url URL地址
     * @return true-格式正确，false-格式错误
     */
    public static boolean isUrl(final String url) {
        if (isEmpty(url)) {
            return false;
        }
        return URL_PATTERN.matcher(url).matches();
    }

    /**
     * 判断IP地址格式是否正确
     *
     * @param ip IP地址
     * @return true-格式正确，false-格式错误
     */
    public static boolean isIp(final String ip) {
        if (isEmpty(ip)) {
            return false;
        }
        return IP_PATTERN.matcher(ip).matches();
    }

    /**
     * 判断邮政编码格式是否正确
     *
     * @param zipCode 邮政编码
     * @return true-格式正确，false-格式错误
     */
    public static boolean isZipCode(final String zipCode) {
        if (isEmpty(zipCode)) {
            return false;
        }
        return ZIP_CODE_PATTERN.matcher(zipCode).matches();
    }

    /**
     * 判断用户名格式是否正确
     *
     * <p>用户名长度为4-16位，只能包含字母、数字和下划线</p>
     *
     * @param username 用户名
     * @return true-格式正确，false-格式错误
     */
    public static boolean isUsername(final String username) {
        if (isEmpty(username)) {
            return false;
        }
        return USERNAME_PATTERN.matcher(username).matches();
    }

    /**
     * 判断密码格式是否正确
     *
     * <p>密码长度为8-16位，必须包含大小写字母和数字</p>
     *
     * @param password 密码
     * @return true-格式正确，false-格式错误
     */
    public static boolean isPassword(final String password) {
        if (isEmpty(password)) {
            return false;
        }
        return PASSWORD_PATTERN.matcher(password).matches();
    }

    /**
     * 判断字符串是否只包含字母
     *
     * @param str 待校验的字符串
     * @return true-只包含字母，false-包含其他字符
     */
    public static boolean isAlpha(final String str) {
        if (isEmpty(str)) {
            return false;
        }
        for (char c : str.toCharArray()) {
            if (!Character.isLetter(c)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断字符串是否只包含字母和数字
     *
     * @param str 待校验的字符串
     * @return true-只包含字母和数字，false-包含其他字符
     */
    public static boolean isAlphanumeric(final String str) {
        if (isEmpty(str)) {
            return false;
        }
        for (char c : str.toCharArray()) {
            if (!Character.isLetterOrDigit(c)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断字符串是否只包含数字
     *
     * @param str 待校验的字符串
     * @return true-只包含数字，false-包含其他字符
     */
    public static boolean isNumeric(final String str) {
        if (isEmpty(str)) {
            return false;
        }
        for (char c : str.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    /**
     * 判断字符串是否包含中文字符
     *
     * @param str 待校验的字符串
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
     * 判断字符串是否符合正则表达式
     *
     * @param str   待校验的字符串
     * @param regex 正则表达式
     * @return true-匹配，false-不匹配
     */
    public static boolean matches(final String str, final String regex) {
        if (isEmpty(str) || isEmpty(regex)) {
            return false;
        }
        return Pattern.matches(regex, str);
    }

    /**
     * 校验邮箱格式，如果格式错误则抛出异常
     *
     * @param email 邮箱地址
     * @throws IllegalArgumentException 如果邮箱格式错误
     */
    public static void requireEmail(final String email) {
        if (!isEmail(email)) {
            throw new IllegalArgumentException("Invalid email format: " + email);
        }
    }

    /**
     * 校验手机号格式，如果格式错误则抛出异常
     *
     * @param phone 手机号
     * @throws IllegalArgumentException 如果手机号格式错误
     */
    public static void requirePhone(final String phone) {
        if (!isPhone(phone)) {
            throw new IllegalArgumentException("Invalid phone format: " + phone);
        }
    }

    /**
     * 校验身份证号格式，如果格式错误则抛出异常
     *
     * @param idCard 身份证号
     * @throws IllegalArgumentException 如果身份证号格式错误
     */
    public static void requireIdCard(final String idCard) {
        if (!isIdCard(idCard)) {
            throw new IllegalArgumentException("Invalid ID card format: " + idCard);
        }
    }

    /**
     * 校验URL格式，如果格式错误则抛出异常
     *
     * @param url URL地址
     * @throws IllegalArgumentException 如果URL格式错误
     */
    public static void requireUrl(final String url) {
        if (!isUrl(url)) {
            throw new IllegalArgumentException("Invalid URL format: " + url);
        }
    }

    /**
     * 校验用户名格式，如果格式错误则抛出异常
     *
     * @param username 用户名
     * @throws IllegalArgumentException 如果用户名格式错误
     */
    public static void requireUsername(final String username) {
        if (!isUsername(username)) {
            throw new IllegalArgumentException("Invalid username format: " + username);
        }
    }

    /**
     * 校验密码格式，如果格式错误则抛出异常
     *
     * @param password 密码
     * @throws IllegalArgumentException 如果密码格式错误
     */
    public static void requirePassword(final String password) {
        if (!isPassword(password)) {
            throw new IllegalArgumentException("Invalid password format: " + password);
        }
    }
}
