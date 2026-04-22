package com.qrx.common.util.date;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalAdjusters;
import java.util.Calendar;
import java.util.Date;
import java.util.Objects;

/**
 * 日期时间工具类
 *
 * <p>提供常用的日期时间操作方法，包括格式化、解析、计算等功能</p>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public final class DateUtil {

    /**
     * ISO标准日期格式：yyyy-MM-dd
     */
    public static final String DATE_PATTERN = "yyyy-MM-dd";

    /**
     * ISO标准时间格式：HH:mm:ss
     */
    public static final String TIME_PATTERN = "HH:mm:ss";

    /**
     * ISO标准日期时间格式：yyyy-MM-dd HH:mm:ss
     */
    public static final String DATETIME_PATTERN = "yyyy-MM-dd HH:mm:ss";

    /**
     * ISO标准日期时间格式（无分隔符）：yyyyMMddHHmmss
     */
    public static final String DATETIME_PATTERN_COMPACT = "yyyyMMddHHmmss";

    /**
     * 日期格式：yyyyMMdd
     */
    public static final String DATE_PATTERN_COMPACT = "yyyyMMdd";

    /**
     * 时间戳格式：yyyy-MM-dd HH:mm:ss.SSS
     */
    public static final String DATETIME_PATTERN_MILLIS = "yyyy-MM-dd HH:mm:ss.SSS";

    /**
     * 月份格式：yyyy-MM
     */
    public static final String MONTH_PATTERN = "yyyy-MM";

    /**
     * 中文日期格式：yyyy年MM月dd日
     */
    public static final String DATE_PATTERN_CN = "yyyy年MM月dd日";

    /**
     * 中文时间格式：HH时mm分ss秒
     */
    public static final String TIME_PATTERN_CN = "HH时mm分ss秒";

    /**
     * 私有构造函数，防止实例化
     */
    private DateUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * 获取当前日期
     *
     * @return 当前日期对象
     */
    public static Date now() {
        return new Date();
    }

    /**
     * 获取当前日期字符串
     *
     * @return 日期字符串，格式：yyyy-MM-dd
     */
    public static String today() {
        return format(now(), DATE_PATTERN);
    }

    /**
     * 获取当前日期时间字符串
     *
     * @return 日期时间字符串，格式：yyyy-MM-dd HH:mm:ss
     */
    public static String nowDateTime() {
        return format(now(), DATETIME_PATTERN);
    }

    /**
     * 格式化日期为字符串
     *
     * @param date    日期对象
     * @param pattern 日期格式
     * @return 格式化后的日期字符串
     */
    public static String format(final Date date, final String pattern) {
        if (date == null) {
            return null;
        }
        SimpleDateFormat sdf = new SimpleDateFormat(pattern);
        return sdf.format(date);
    }

    /**
     * 格式化LocalDate为字符串
     *
     * @param localDate LocalDate对象
     * @param pattern   日期格式
     * @return 格式化后的日期字符串
     */
    public static String format(final LocalDate localDate, final String pattern) {
        if (localDate == null) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return localDate.format(formatter);
    }

    /**
     * 格式化LocalDateTime为字符串
     *
     * @param localDateTime LocalDateTime对象
     * @param pattern       日期格式
     * @return 格式化后的日期字符串
     */
    public static String format(final LocalDateTime localDateTime, final String pattern) {
        if (localDateTime == null) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return localDateTime.format(formatter);
    }

    /**
     * 解析字符串为Date对象
     *
     * @param dateStr 日期字符串
     * @param pattern 日期格式
     * @return Date对象
     */
    public static Date parse(final String dateStr, final String pattern) {
        if (dateStr == null || dateStr.isEmpty()) {
            return null;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat(pattern);
            return sdf.parse(dateStr);
        } catch (ParseException e) {
            throw new IllegalArgumentException("Failed to parse date: " + dateStr + " with pattern: " + pattern, e);
        }
    }

    /**
     * 解析字符串为LocalDate对象
     *
     * @param dateStr 日期字符串
     * @param pattern 日期格式
     * @return LocalDate对象
     */
    public static LocalDate parseLocalDate(final String dateStr, final String pattern) {
        if (dateStr == null || dateStr.isEmpty()) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return LocalDate.parse(dateStr, formatter);
    }

    /**
     * 解析字符串为LocalDateTime对象
     *
     * @param dateStr 日期字符串
     * @param pattern 日期格式
     * @return LocalDateTime对象
     */
    public static LocalDateTime parseLocalDateTime(final String dateStr, final String pattern) {
        if (dateStr == null || dateStr.isEmpty()) {
            return null;
        }
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return LocalDateTime.parse(dateStr, formatter);
    }

    /**
     * Date转换为LocalDate
     *
     * @param date Date对象
     * @return LocalDate对象
     */
    public static LocalDate toLocalDate(final Date date) {
        if (date == null) {
            return null;
        }
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
    }

    /**
     * Date转换为LocalDateTime
     *
     * @param date Date对象
     * @return LocalDateTime对象
     */
    public static LocalDateTime toLocalDateTime(final Date date) {
        if (date == null) {
            return null;
        }
        return date.toInstant().atZone(ZoneId.systemDefault()).toLocalDateTime();
    }

    /**
     * LocalDate转换为Date
     *
     * @param localDate LocalDate对象
     * @return Date对象
     */
    public static Date toDate(final LocalDate localDate) {
        if (localDate == null) {
            return null;
        }
        return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
    }

    /**
     * LocalDateTime转换为Date
     *
     * @param localDateTime LocalDateTime对象
     * @return Date对象
     */
    public static Date toDate(final LocalDateTime localDateTime) {
        if (localDateTime == null) {
            return null;
        }
        return Date.from(localDateTime.atZone(ZoneId.systemDefault()).toInstant());
    }

    /**
     * 获取日期的开始时间（00:00:00）
     *
     * @param date 日期对象
     * @return 该日期的开始时间
     */
    public static Date startOfDay(final Date date) {
        if (date == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        calendar.set(Calendar.MILLISECOND, 0);
        return calendar.getTime();
    }

    /**
     * 获取日期的结束时间（23:59:59）
     *
     * @param date 日期对象
     * @return 该日期的结束时间
     */
    public static Date endOfDay(final Date date) {
        if (date == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        calendar.set(Calendar.MILLISECOND, 999);
        return calendar.getTime();
    }

    /**
     * 日期加减天数
     *
     * @param date  日期对象
     * @param days  要加减的天数（正数为加，负数为减）
     * @return 计算后的日期对象
     */
    public static Date addDays(final Date date, final int days) {
        if (date == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DAY_OF_MONTH, days);
        return calendar.getTime();
    }

    /**
     * 日期加减小时
     *
     * @param date  日期对象
     * @param hours 要加减的小时数（正数为加，负数为减）
     * @return 计算后的日期对象
     */
    public static Date addHours(final Date date, final int hours) {
        if (date == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.HOUR_OF_DAY, hours);
        return calendar.getTime();
    }

    /**
     * 日期加减分钟
     *
     * @param date    日期对象
     * @param minutes 要加减的分钟数（正数为加，负数为减）
     * @return 计算后的日期对象
     */
    public static Date addMinutes(final Date date, final int minutes) {
        if (date == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.MINUTE, minutes);
        return calendar.getTime();
    }

    /**
     * 日期加减月数
     *
     * @param date  日期对象
     * @param months 要加减的月数（正数为加，负数为减）
     * @return 计算后的日期对象
     */
    public static Date addMonths(final Date date, final int months) {
        if (date == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.MONTH, months);
        return calendar.getTime();
    }

    /**
     * 日期加减年数
     *
     * @param date  日期对象
     * @param years 要加减的年数（正数为加，负数为减）
     * @return 计算后的日期对象
     */
    public static Date addYears(final Date date, final int years) {
        if (date == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.YEAR, years);
        return calendar.getTime();
    }

    /**
     * 计算两个日期之间的天数差
     *
     * @param startDate 开始日期
     * @param endDate   结束日期
     * @return 天数差
     */
    public static long daysBetween(final Date startDate, final Date endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("startDate and endDate cannot be null");
        }
        long diff = endDate.getTime() - startDate.getTime();
        return diff / (24 * 60 * 60 * 1000);
    }

    /**
     * 计算两个日期之间的天数差（使用LocalDate）
     *
     * @param startDate 开始日期
     * @param endDate   结束日期
     * @return 天数差
     */
    public static long daysBetween(final LocalDate startDate, final LocalDate endDate) {
        if (startDate == null || endDate == null) {
            throw new IllegalArgumentException("startDate and endDate cannot be null");
        }
        return ChronoUnit.DAYS.between(startDate, endDate);
    }

    /**
     * 计算两个日期时间之间的小时数差
     *
     * @param startDateTime 开始时间
     * @param endDateTime   结束时间
     * @return 小时数差
     */
    public static long hoursBetween(final LocalDateTime startDateTime, final LocalDateTime endDateTime) {
        if (startDateTime == null || endDateTime == null) {
            throw new IllegalArgumentException("startDateTime and endDateTime cannot be null");
        }
        return ChronoUnit.HOURS.between(startDateTime, endDateTime);
    }

    /**
     * 计算两个日期时间之间的分钟数差
     *
     * @param startDateTime 开始时间
     * @param endDateTime   结束时间
     * @return 分钟数差
     */
    public static long minutesBetween(final LocalDateTime startDateTime, final LocalDateTime endDateTime) {
        if (startDateTime == null || endDateTime == null) {
            throw new IllegalArgumentException("startDateTime and endDateTime cannot be null");
        }
        return ChronoUnit.MINUTES.between(startDateTime, endDateTime);
    }

    /**
     * 获取日期中的年
     *
     * @param date 日期对象
     * @return 年份
     */
    public static int getYear(final Date date) {
        if (date == null) {
            throw new IllegalArgumentException("date cannot be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(Calendar.YEAR);
    }

    /**
     * 获取日期中的月
     *
     * @param date 日期对象
     * @return 月份（1-12）
     */
    public static int getMonth(final Date date) {
        if (date == null) {
            throw new IllegalArgumentException("date cannot be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(Calendar.MONTH) + 1;
    }

    /**
     * 获取日期中的日
     *
     * @param date 日期对象
     * @return 日期（1-31）
     */
    public static int getDay(final Date date) {
        if (date == null) {
            throw new IllegalArgumentException("date cannot be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(Calendar.DAY_OF_MONTH);
    }

    /**
     * 获取小时
     *
     * @param date 日期对象
     * @return 小时（0-23）
     */
    public static int getHour(final Date date) {
        if (date == null) {
            throw new IllegalArgumentException("date cannot be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(Calendar.HOUR_OF_DAY);
    }

    /**
     * 获取分钟
     *
     * @param date 日期对象
     * @return 分钟（0-59）
     */
    public static int getMinute(final Date date) {
        if (date == null) {
            throw new IllegalArgumentException("date cannot be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(Calendar.MINUTE);
    }

    /**
     * 获取秒数
     *
     * @param date 日期对象
     * @return 秒数（0-59）
     */
    public static int getSecond(final Date date) {
        if (date == null) {
            throw new IllegalArgumentException("date cannot be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(Calendar.SECOND);
    }

    /**
     * 判断是否为同一天
     *
     * @param date1 日期1
     * @param date2 日期2
     * @return true-是同一天，false-不是同一天
     */
    public static boolean isSameDay(final Date date1, final Date date2) {
        if (date1 == null || date2 == null) {
            return false;
        }
        LocalDate localDate1 = toLocalDate(date1);
        LocalDate localDate2 = toLocalDate(date2);
        return localDate1.equals(localDate2);
    }

    /**
     * 判断日期1是否在日期2之前
     *
     * @param date1 日期1
     * @param date2 日期2
     * @return true-日期1在日期2之前，false-日期1在日期2之后
     */
    public static boolean isBefore(final Date date1, final Date date2) {
        if (date1 == null || date2 == null) {
            return false;
        }
        return date1.before(date2);
    }

    /**
     * 判断日期1是否在日期2之后
     *
     * @param date1 日期1
     * @param date2 日期2
     * @return true-日期1在日期2之后，false-日期1在日期2之前
     */
    public static boolean isAfter(final Date date1, final Date date2) {
        if (date1 == null || date2 == null) {
            return false;
        }
        return date1.after(date2);
    }

    /**
     * 获取本月的第一天
     *
     * @param date 日期对象
     * @return 本月第一天的日期对象
     */
    public static Date firstDayOfMonth(final Date date) {
        if (date == null) {
            return null;
        }
        LocalDate localDate = toLocalDate(date);
        LocalDate firstDay = localDate.with(TemporalAdjusters.firstDayOfMonth());
        return toDate(firstDay);
    }

    /**
     * 获取本月的最后一天
     *
     * @param date 日期对象
     * @return 本月最后一天的日期对象
     */
    public static Date lastDayOfMonth(final Date date) {
        if (date == null) {
            return null;
        }
        LocalDate localDate = toLocalDate(date);
        LocalDate lastDay = localDate.with(TemporalAdjusters.lastDayOfMonth());
        return toDate(lastDay);
    }

    /**
     * 获取本周的第一天（周一）
     *
     * @param date 日期对象
     * @return 本周第一天的日期对象
     */
    public static Date firstDayOfWeek(final Date date) {
        if (date == null) {
            return null;
        }
        LocalDate localDate = toLocalDate(date);
        LocalDate monday = localDate.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
        return toDate(monday);
    }

    /**
     * 获取本周的最后一天（周日）
     *
     * @param date 日期对象
     * @return 本周最后一天的日期对象
     */
    public static Date lastDayOfWeek(final Date date) {
        if (date == null) {
            return null;
        }
        LocalDate localDate = toLocalDate(date);
        LocalDate sunday = localDate.with(TemporalAdjusters.nextOrSame(DayOfWeek.SUNDAY));
        return toDate(sunday);
    }

    /**
     * 判断是否为工作日
     *
     * @param date 日期对象
     * @return true-是工作日，false-是周末
     */
    public static boolean isWorkday(final Date date) {
        if (date == null) {
            throw new IllegalArgumentException("date cannot be null");
        }
        LocalDate localDate = toLocalDate(date);
        DayOfWeek dayOfWeek = localDate.getDayOfWeek();
        return dayOfWeek != DayOfWeek.SATURDAY && dayOfWeek != DayOfWeek.SUNDAY;
    }

    /**
     * 判断是否为周末
     *
     * @param date 日期对象
     * @return true-是周末，false-是工作日
     */
    public static boolean isWeekend(final Date date) {
        return !isWorkday(date);
    }

    /**
     * 将日期转换为时间戳（毫秒）
     *
     * @param date 日期对象
     * @return 时间戳（毫秒）
     */
    public static long toTimestamp(final Date date) {
        if (date == null) {
            throw new IllegalArgumentException("date cannot be null");
        }
        return date.getTime();
    }

    /**
     * 将时间戳（毫秒）转换为日期
     *
     * @param timestamp 时间戳（毫秒）
     * @return 日期对象
     */
    public static Date fromTimestamp(final long timestamp) {
        return new Date(timestamp);
    }

    /**
     * 获取年龄
     *
     * @param birthDate 出生日期
     * @return 年龄
     */
    public static int getAge(final Date birthDate) {
        if (birthDate == null) {
            throw new IllegalArgumentException("birthDate cannot be null");
        }
        LocalDate birth = toLocalDate(birthDate);
        LocalDate today = LocalDate.now();
        int age = today.getYear() - birth.getYear();
        if (today.getDayOfYear() < birth.getDayOfYear()) {
            age--;
        }
        return age;
    }

    /**
     * 判断是否为闰年
     *
     * @param year 年份
     * @return true-是闰年，false-不是闰年
     */
    public static boolean isLeapYear(final int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    /**
     * 获取星期几
     *
     * @param date 日期对象
     * @return 星期几（1=周日，2=周一，...，7=周六）
     */
    public static int getDayOfWeek(final Date date) {
        if (date == null) {
            throw new IllegalArgumentException("date cannot be null");
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return calendar.get(Calendar.DAY_OF_WEEK);
    }

    /**
     * 获取星期几名称
     *
     * @param date 日期对象
     * @return 星期几的中文名称
     */
    public static String getDayOfWeekName(final Date date) {
        int dayOfWeek = getDayOfWeek(date);
        String[] weekNames = {"", "星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六"};
        return weekNames[dayOfWeek];
    }
}
