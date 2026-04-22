package com.qrx.common.constant;

/**
 * 系统常量类
 *
 * <p>定义系统级别的常量，包括版本号、配置键名、超时时间等</p>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public final class SystemConstant {

    /**
     * 私有构造函数，防止实例化
     */
    private SystemConstant() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * 项目版本号
     */
    public static final String VERSION = "1.0.0";

    /**
     * 项目名称
     */
    public static final String PROJECT_NAME = "code-common-base";

    /**
     * 作者
     */
    public static final String AUTHOR = "qrx";

    /**
     * 默认字符编码
     */
    public static final String DEFAULT_CHARSET = "UTF-8";

    /**
     * 默认时区
     */
    public static final String DEFAULT_TIMEZONE = "Asia/Shanghai";

    /**
     * 默认日期格式
     */
    public static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";

    /**
     * 默认时间格式
     */
    public static final String DEFAULT_TIME_FORMAT = "HH:mm:ss";

    /**
     * 默认日期时间格式
     */
    public static final String DEFAULT_DATETIME_FORMAT = "yyyy-MM-dd HH:mm:ss";

    /**
     * 默认分页页码
     */
    public static final int DEFAULT_PAGE_NUM = 1;

    /**
     * 默认分页大小
     */
    public static final int DEFAULT_PAGE_SIZE = 10;

    /**
     * 最大分页大小
     */
    public static final int MAX_PAGE_SIZE = 1000;

    /**
     * HTTP连接超时时间（毫秒）
     */
    public static final int HTTP_CONNECT_TIMEOUT = 30000;

    /**
     * HTTP读取超时时间（毫秒）
     */
    public static final int HTTP_READ_TIMEOUT = 30000;

    /**
     * HTTP写入超时时间（毫秒）
     */
    public static final int HTTP_WRITE_TIMEOUT = 30000;

    /**
     * 文件上传最大大小（字节）
     */
    public static final long MAX_FILE_UPLOAD_SIZE = 10 * 1024 * 1024;

    /**
     * 缓存默认过期时间（秒）
     */
    public static final int DEFAULT_CACHE_EXPIRE_SECONDS = 3600;

    /**
     * 缓存默认过期时间（天）
     */
    public static final int DEFAULT_CACHE_EXPIRE_DAYS = 7;

    /**
     * Token默认过期时间（秒）
     */
    public static final int DEFAULT_TOKEN_EXPIRE_SECONDS = 7200;

    /**
     * Refresh Token默认过期时间（秒）
     */
    public static final int DEFAULT_REFRESH_TOKEN_EXPIRE_SECONDS = 604800;

    /**
     * 密码最小长度
     */
    public static final int MIN_PASSWORD_LENGTH = 6;

    /**
     * 密码最大长度
     */
    public static final int MAX_PASSWORD_LENGTH = 20;

    /**
     * 用户名最小长度
     */
    public static final int MIN_USERNAME_LENGTH = 4;

    /**
     * 用户名最大长度
     */
    public static final int MAX_USERNAME_LENGTH = 20;

    /**
     * 验证码长度
     */
    public static final int VERIFICATION_CODE_LENGTH = 6;

    /**
     * 验证码过期时间（分钟）
     */
    public static final int VERIFICATION_CODE_EXPIRE_MINUTES = 5;

    /**
     * Redis缓存键前缀：用户Token
     */
    public static final String CACHE_KEY_USER_TOKEN = "user:token:";

    /**
     * Redis缓存键前缀：验证码
     */
    public static final String CACHE_KEY_VERIFICATION_CODE = "verification:code:";

    /**
     * Redis缓存键前缀：用户信息
     */
    public static final String CACHE_KEY_USER_INFO = "user:info:";

    /**
     * Redis缓存键前缀：权限信息
     */
    public static final String CACHE_KEY_PERMISSION = "permission:";

    /**
     * 请求头：Token
     */
    public static final String HEADER_TOKEN = "Authorization";

    /**
     * 请求头：用户ID
     */
    public static final String HEADER_USER_ID = "X-User-Id";

    /**
     * 请求头：请求来源
     */
    public static final String HEADER_REQUEST_SOURCE = "X-Request-Source";

    /**
     * 请求头：请求追踪ID
     */
    public static final String HEADER_TRACE_ID = "X-Trace-Id";

    /**
     * 请求头：语言环境
     */
    public static final String HEADER_LOCALE = "Accept-Language";

    /**
     * 请求头：内容类型
     */
    public static final String HEADER_CONTENT_TYPE = "Content-Type";

    /**
     * 请求头：用户代理
     */
    public static final String HEADER_USER_AGENT = "User-Agent";

    /**
     * 内容类型：JSON
     */
    public static final String CONTENT_TYPE_JSON = "application/json";

    /**
     * 内容类型：表单
     */
    public static final String CONTENT_TYPE_FORM = "application/x-www-form-urlencoded";

    /**
     * 内容类型：multipart
     */
    public static final String CONTENT_TYPE_MULTIPART = "multipart/form-data";

    /**
     * 内容类型：XML
     */
    public static final String CONTENT_TYPE_XML = "application/xml";

    /**
     * 响应头：总记录数
     */
    public static final String HEADER_TOTAL_COUNT = "X-Total-Count";

    /**
     * 响应头：分页大小
     */
    public static final String HEADER_PAGE_SIZE = "X-Page-Size";

    /**
     * 响应头：当前页码
     */
    public static final String HEADER_PAGE_NUM = "X-Page-Num";

    /**
     * 文件路径：临时文件目录
     */
    public static final String TEMP_FILE_PATH = "/tmp";

    /**
     * 文件路径：上传文件目录
     */
    public static final String UPLOAD_FILE_PATH = "/uploads";

    /**
     * 文件路径：导出文件目录
     */
    public static final String EXPORT_FILE_PATH = "/exports";

    /**
     * 文件后缀：Excel
     */
    public static final String SUFFIX_EXCEL = ".xlsx";

    /**
     * 文件后缀：CSV
     */
    public static final String SUFFIX_CSV = ".csv";

    /**
     * 文件后缀：PDF
     */
    public static final String SUFFIX_PDF = ".pdf";

    /**
     * 文件后缀：ZIP
     */
    public static final String SUFFIX_ZIP = ".zip";

    /**
     * 文件后缀：JSON
     */
    public static final String SUFFIX_JSON = ".json";

    /**
     * 操作系统名称
     */
    public static final String OS_NAME = System.getProperty("os.name");

    /**
     * 操作系统架构
     */
    public static final String OS_ARCH = System.getProperty("os.arch");

    /**
     * 操作系统版本
     */
    public static final String OS_VERSION = System.getProperty("os.version");

    /**
     * Java版本
     */
    public static final String JAVA_VERSION = System.getProperty("java.version");

    /**
     * Java虚拟机名称
     */
    public static final String JVM_NAME = System.getProperty("java.vm.name");

    /**
     * 当前工作目录
     */
    public static final String USER_DIR = System.getProperty("user.dir");

    /**
     * 用户主目录
     */
    public static final String USER_HOME = System.getProperty("user.home");

    /**
     * 临时目录
     */
    public static final String TMP_DIR = System.getProperty("java.io.tmpdir");

    /**
     * 换行符（Windows）
     */
    public static final String CRLF = "\r\n";

    /**
     * 换行符（Unix/Linux/Mac）
     */
    public static final String LF = "\n";

    /**
     * 回车符
     */
    public static final String CR = "\r";

    /**
     * 水平制表符
     */
    public static final String TAB = "\t";

    /**
     * 空格
     */
    public static final String SPACE = " ";

    /**
     * 空字符串
     */
    public static final String EMPTY = "";

    /**
     * 点号
     */
    public static final String DOT = ".";

    /**
     * 斜杠
     */
    public static final String SLASH = "/";

    /**
     * 反斜杠
     */
    public static final String BACKSLASH = "\\";

    /**
     * 下划线
     */
    public static final String UNDERSCORE = "_";

    /**
     * 横线
     */
    public static final String HYPHEN = "-";

    /**
     * 逗号
     */
    public static final String COMMA = ",";

    /**
     * 分号
     */
    public static final String SEMICOLON = ";";

    /**
     * 冒号
     */
    public static final String COLON = ":";

    /**
     * 等号
     */
    public static final String EQUALS = "=";

    /**
     * 与号
     */
    public static final String AMPERSAND = "&";

    /**
     * 问号
     */
    public static final String QUESTION_MARK = "?";

    /**
     * 星号
     */
    public static final String ASTERISK = "*";

    /**
     * 井号
     */
    public static final String POUND = "#";

    /**
     * @字符
     */
    public static final String AT = "@";
}
