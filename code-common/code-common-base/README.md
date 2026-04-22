# code-common-base 公共基础组件库

## 1. 简介

`code-common-base` 是项目的公共基础组件库，提供通用工具类、异常体系、通用模型、配置管理等基础能力，为后续开发提供统一的技术底座。

### 1.1 模块定位

- **通用性**：提供所有模块共用的工具类和基础组件
- **稳定性**：作为基础依赖，必须高度稳定，避免频繁变更
- **可扩展性**：设计时预留扩展点，支持未来功能迭代
- **标准化**：统一编码规范、异常处理、日志格式等标准

### 1.2 技术栈

| 技术/依赖 | 版本 | 用途 |
|---------|------|------|
| Java | 11 | 开发语言 |
| Lombok | 1.18.30 | 简化代码 |
| Apache Commons | 3.14.0+ | 工具类库 |
| Guava | 32.1.2-jre | 通用工具 |
| Jackson | 2.13.5 | JSON处理 |
| OkHttp | 4.10.0 | HTTP客户端 |
| Hutool | 5.8.25 | 国产工具库 |
| Spring Boot | 2.7.18 | 基础框架 |

---

## 2. 目录结构

```
code-common-base/
├── src/main/java/com/qrx/common/
│   ├── annotation/          # 通用注解
│   │   ├── Log.java        # 日志记录注解
│   │   ├── RateLimit.java  # 限流注解
│   │   └── Cache.java       # 缓存注解
│   ├── aspect/              # 通用切面
│   │   ├── LogAspect.java  # 日志切面
│   │   └── PerformanceAspect.java  # 性能监控切面
│   ├── config/              # 通用配置
│   │   ├── CommonConfig.java  # 通用配置
│   │   └── AsyncConfig.java   # 异步配置
│   ├── constant/            # 常量定义
│   │   ├── SystemConstant.java   # 系统常量
│   │   └── BusinessConstant.java # 业务常量
│   ├── exception/           # 异常体系
│   │   ├── BaseException.java          # 基础异常
│   │   ├── BusinessException.java       # 业务异常
│   │   ├── SystemException.java        # 系统异常
│   │   ├── ValidationException.java    # 参数验证异常
│   │   └── GlobalExceptionHandler.java # 全局异常处理
│   ├── model/               # 通用模型
│   │   ├── dto/
│   │   │   └── PageQuery.java    # 分页查询
│   │   └── vo/
│   │       ├── Response.java     # 统一响应
│   │       └── PageResult.java   # 分页结果
│   └── util/                # 工具类
│       ├── string/
│       │   └── StringUtil.java    # 字符串工具
│       ├── date/
│       │   └── DateUtil.java     # 日期工具
│       ├── crypto/
│       │   └── CryptoUtil.java   # 加密工具
│       ├── json/
│       │   └── JsonUtil.java     # JSON工具
│       ├── http/
│       │   └── HttpUtil.java     # HTTP工具
│       ├── file/
│       │   └── FileUtil.java     # 文件工具
│       └── validator/
│           └── ValidatorUtil.java # 参数校验工具
├── src/main/resources/
└── pom.xml
```

---

## 3. 工具类模块

### 3.1 StringUtil 字符串工具类

提供常用的字符串操作方法。

#### 主要功能

| 方法 | 说明 |
|------|------|
| `isEmpty(String)` | 判断字符串是否为空 |
| `isBlank(String)` | 判断字符串是否为空白 |
| `isNotEmpty(String)` | 判断字符串是否不为空 |
| `isNotBlank(String)` | 判断字符串是否不为空白 |
| `capitalize(String)` | 字符串首字母大写 |
| `uncapitalize(String)` | 字符串首字母小写 |
| `format(String, Object...)` | 字符串格式化 |
| `toLong(String)` | 转换为Long类型 |
| `toInteger(String)` | 转换为Integer类型 |
| `toDouble(String)` | 转换为Double类型 |
| `toBoolean(String)` | 转换为Boolean类型 |
| `matches(String, String)` | 正则匹配 |
| `containsIgnoreCase(String, String)` | 忽略大小写包含判断 |
| `maskPhone(String)` | 手机号脱敏 |
| `maskEmail(String)` | 邮箱脱敏 |
| `truncate(String, int, String)` | 字符串截断 |
| `join(Collection)` | 集合转逗号分隔字符串 |
| `repeat(String, int)` | 重复字符串 |
| `camelToUnderscore(String)` | 驼峰转下划线 |
| `underscoreToCamel(String)` | 下划线转驼峰 |
| `containsChinese(String)` | 判断是否包含中文 |

#### 使用示例

```java
import com.qrx.common.util.string.StringUtil;

// 字符串判空
if (StringUtil.isNotEmpty(username)) {
    // ...
}

// 手机号脱敏
String maskedPhone = StringUtil.maskPhone("13812345678");  // 结果: 138****5678

// 驼峰转下划线
String underscore = StringUtil.camelToUnderscore("userName");  // 结果: user_name

// 邮箱脱敏
String maskedEmail = StringUtil.maskEmail("test@example.com");  // 结果: te***@example.com
```

---

### 3.2 DateUtil 日期工具类

提供常用的日期时间操作方法。

#### 主要功能

| 方法 | 说明 |
|------|------|
| `now()` | 获取当前日期 |
| `today()` | 获取当前日期字符串 |
| `nowDateTime()` | 获取当前日期时间字符串 |
| `format(Date, String)` | 格式化日期 |
| `parse(String, String)` | 解析日期字符串 |
| `addDays(Date, int)` | 日期加减天数 |
| `addHours(Date, int)` | 日期加减小时 |
| `addMinutes(Date, int)` | 日期加减分钟 |
| `addMonths(Date, int)` | 日期加减月数 |
| `addYears(Date, int)` | 日期加减年数 |
| `daysBetween(Date, Date)` | 计算天数差 |
| `hoursBetween(LocalDateTime, LocalDateTime)` | 计算小时差 |
| `minutesBetween(LocalDateTime, LocalDateTime)` | 计算分钟差 |
| `getYear(Date)` | 获取年份 |
| `getMonth(Date)` | 获取月份 |
| `getDay(Date)` | 获取日期 |
| `isSameDay(Date, Date)` | 判断是否为同一天 |
| `isBefore(Date, Date)` | 判断是否之前 |
| `isAfter(Date, Date)` | 判断是否之后 |
| `firstDayOfMonth(Date)` | 获取本月第一天 |
| `lastDayOfMonth(Date)` | 获取本月最后一天 |
| `isWorkday(Date)` | 判断是否为工作日 |
| `isWeekend(Date)` | 判断是否为周末 |
| `getAge(Date)` | 计算年龄 |
| `isLeapYear(int)` | 判断是否为闰年 |

#### 使用示例

```java
import com.qrx.common.util.date.DateUtil;
import java.util.Date;

// 格式化日期
String dateStr = DateUtil.format(new Date(), DateUtil.DATETIME_PATTERN);  // 2024-01-01 12:00:00

// 日期加减
Date nextWeek = DateUtil.addDays(new Date(), 7);

// 计算天数差
long days = DateUtil.daysBetween(startDate, endDate);

// 判断是否为工作日
boolean isWorkday = DateUtil.isWorkday(new Date());
```

---

### 3.3 CryptoUtil 加密工具类

提供常用的加密解密算法。

#### 主要功能

| 方法 | 说明 |
|------|------|
| `md5(String)` | MD5加密 |
| `sha1(String)` | SHA-1加密 |
| `sha256(String)` | SHA-256加密 |
| `sha512(String)` | SHA-512加密 |
| `hmacSha256(String, String)` | HMAC-SHA256加密 |
| `base64Encode(byte[])` | Base64编码 |
| `base64Decode(String)` | Base64解码 |
| `aesEncrypt(String, String)` | AES加密 |
| `aesDecrypt(String, String)` | AES解密 |
| `desEncrypt(String, String)` | DES加密 |
| `desDecrypt(String, String)` | DES解密 |
| `desedeEncrypt(String, String)` | 3DES加密 |
| `desedeDecrypt(String, String)` | 3DES解密 |
| `rsaEncrypt(String, String)` | RSA加密 |
| `rsaDecrypt(String, String)` | RSA解密 |
| `generateRsaKeyPair(int)` | 生成RSA密钥对 |
| `generateAesKey(int)` | 生成AES密钥 |
| `encryptPassword(String, String)` | 密码加密 |
| `verifyPassword(String, String, String)` | 密码验证 |
| `generateSalt(int)` | 生成盐值 |
| `generateUuid()` | 生成UUID |

#### 使用示例

```java
import com.qrx.common.util.crypto.CryptoUtil;

// MD5加密
String md5Hash = CryptoUtil.md5("password");

// Base64编码
String encoded = CryptoUtil.base64Encode("hello".getBytes());

// AES加密
String aesEncrypted = CryptoUtil.aesEncrypt("plaintext", "secretKey1234567");

// 密码加密和验证
String salt = CryptoUtil.generateSalt(16);
String encryptedPwd = CryptoUtil.encryptPassword("123456", salt);
boolean verified = CryptoUtil.verifyPassword("123456", encryptedPwd, salt);

// 生成UUID
String uuid = CryptoUtil.generateUuid();
```

---

### 3.4 JsonUtil JSON工具类

提供JSON序列化与反序列化功能。

#### 主要功能

| 方法 | 说明 |
|------|------|
| `toJson(Object)` | 对象序列化为JSON |
| `toJsonIgnoreNull(Object)` | 序列化（忽略null值） |
| `toJsonPretty(Object)` | 格式化JSON字符串 |
| `fromJson(String, Class<T>)` | JSON反序列化 |
| `fromJson(String, TypeReference<T>)` | 反序列化（复杂类型） |
| `fromJsonToList(String, Class<T>)` | 反序列化为List |
| `fromJsonToSet(String, Class<T>)` | 反序列化为Set |
| `fromJsonToMap(String)` | 反序列化为Map |
| `isValidJson(String)` | 判断是否为有效JSON |
| `deepCopy(Object, Class<T>)` | 深拷贝对象 |
| `updateObject(Object, String)` | 更新对象部分属性 |
| `toMap(Object)` | 对象转Map |
| `fromMap(Map, Class<T>)` | Map转对象 |

#### 使用示例

```java
import com.qrx.common.util.json.JsonUtil;
import java.util.List;
import java.util.Map;

// 对象序列化
String json = JsonUtil.toJson(user);

// JSON反序列化
User user = JsonUtil.fromJson(json, User.class);

// JSON反序列化为List
List<User> users = JsonUtil.fromJsonToList(jsonArray, User.class);

// JSON反序列化为Map
Map<String, Object> map = JsonUtil.fromJsonToMap(json);

// 深拷贝
User copied = JsonUtil.deepCopy(user, User.class);
```

---

### 3.5 HttpUtil HTTP工具类

提供HTTP请求方法，基于OkHttp实现。

#### 主要功能

| 方法 | 说明 |
|------|------|
| `get(String url)` | 发送GET请求 |
| `get(String url, Map headers, Map params)` | GET请求（带请求头和参数） |
| `postJson(String url, String json)` | POST JSON请求 |
| `postJson(String url, Map headers, String json)` | POST JSON请求（带请求头） |
| `postForm(String url, Map params)` | POST表单请求 |
| `putJson(String url, String json)` | PUT JSON请求 |
| `delete(String url)` | DELETE请求 |
| `deleteWithBody(String url, Map headers, String json)` | DELETE请求（带请求体） |
| `patchJson(String url, String json)` | PATCH JSON请求 |
| `downloadFile(String url, String destFilePath)` | 下载文件 |
| `isUrlAccessible(String url)` | 判断URL是否可访问 |

#### 使用示例

```java
import com.qrx.common.util.http.HttpUtil;
import java.util.HashMap;
import java.util.Map;

// GET请求
String result = HttpUtil.get("https://api.example.com/data");

// POST JSON请求
String jsonBody = "{\"username\":\"admin\",\"password\":\"123456\"}";
String response = HttpUtil.postJson("https://api.example.com/login", jsonBody);

// GET请求（带请求头和参数）
Map<String, String> headers = new HashMap<>();
headers.put("Authorization", "Bearer token");
Map<String, String> params = new HashMap<>();
params.put("page", "1");
params.put("size", "10");
String result = HttpUtil.get("https://api.example.com/users", headers, params);

// 下载文件
HttpUtil.downloadFile("https://example.com/file.pdf", "/tmp/file.pdf");
```

---

### 3.6 FileUtil 文件工具类

提供常用的文件操作方法。

#### 主要功能

| 方法 | 说明 |
|------|------|
| `readToString(String filePath)` | 读取文件内容 |
| `readToString(String filePath, Charset charset)` | 读取文件（指定编码） |
| `readToBytes(String filePath)` | 读取文件到字节数组 |
| `writeToFile(String filePath, String content)` | 写入字符串到文件 |
| `writeToFile(String filePath, byte[] bytes)` | 写入字节数组到文件 |
| `readLines(String filePath)` | 按行读取文件 |
| `writeLines(String filePath, List<String> lines)` | 按行写入文件 |
| `copyFile(String source, String dest)` | 复制文件 |
| `moveFile(String source, String dest)` | 移动文件 |
| `deleteFile(String filePath)` | 删除文件 |
| `deleteDirectory(String dirPath)` | 删除目录（递归） |
| `createDirectory(String dirPath)` | 创建目录 |
| `exists(String path)` | 判断文件是否存在 |
| `getFileSize(String filePath)` | 获取文件大小 |
| `getFileSizeFormatted(String filePath)` | 获取文件大小（格式化） |
| `getFileExtension(String filePath)` | 获取文件扩展名 |
| `getFileName(String filePath)` | 获取文件名 |
| `listFiles(String dirPath)` | 列出目录下所有文件 |
| `listDirectories(String dirPath)` | 列出目录下所有子目录 |

#### 使用示例

```java
import com.qrx.common.util.file.FileUtil;

// 读取文件
String content = FileUtil.readToString("/path/to/file.txt");

// 写入文件
FileUtil.writeToFile("/path/to/output.txt", "Hello, World!");

// 复制文件
FileUtil.copyFile("/source/file.txt", "/dest/file.txt");

// 移动文件
FileUtil.moveFile("/old/path/file.txt", "/new/path/file.txt");

// 获取文件大小
String size = FileUtil.getFileSizeFormatted("/path/to/file.txt");  // "1.5 MB"

// 列出目录文件
List<String> files = FileUtil.listFiles("/path/to/dir");
```

---

### 3.7 ValidatorUtil 参数校验工具类

提供常用的参数校验方法。

#### 主要功能

| 方法 | 说明 |
|------|------|
| `isNull(Object)` | 判断对象是否为空 |
| `isNotNull(Object)` | 判断对象是否非空 |
| `isEmpty(String)` | 判断字符串是否为空 |
| `isNotEmpty(String)` | 判断字符串是否非空 |
| `isEmpty(Collection)` | 判断集合是否为空 |
| `isNotEmpty(Collection)` | 判断集合是否非空 |
| `isEmpty(Map)` | 判断Map是否为空 |
| `isNotEmpty(Map)` | 判断Map是否非空 |
| `isLengthInRange(String, int, int)` | 字符串长度范围校验 |
| `isInRange(long, long, long)` | 数值范围校验 |
| `isEmail(String)` | 邮箱格式校验 |
| `isPhone(String)` | 手机号格式校验 |
| `isIdCard(String)` | 身份证号格式校验 |
| `isUrl(String)` | URL格式校验 |
| `isIp(String)` | IP地址格式校验 |
| `isZipCode(String)` | 邮政编码格式校验 |
| `isUsername(String)` | 用户名格式校验 |
| `isPassword(String)` | 密码格式校验 |
| `isAlpha(String)` | 是否只包含字母 |
| `isAlphanumeric(String)` | 是否只包含字母和数字 |
| `isNumeric(String)` | 是否只包含数字 |
| `containsChinese(String)` | 是否包含中文 |
| `matches(String, String)` | 正则匹配校验 |

#### 使用示例

```java
import com.qrx.common.util.validator.ValidatorUtil;

// 基本校验
if (ValidatorUtil.isNotEmpty(username) && ValidatorUtil.isNotEmpty(password)) {
    // ...
}

// 格式校验
if (ValidatorUtil.isEmail(email) && ValidatorUtil.isPhone(phone)) {
    // ...
}

// 密码强度校验
if (ValidatorUtil.isPassword(password)) {
    // 密码格式符合要求
} else {
    // 密码格式不符合要求
}

// 范围校验
if (ValidatorUtil.isInRange(age, 0, 150)) {
    // 年龄在有效范围内
}

// 抛出异常
ValidatorUtil.requireNonEmpty(username, "username");
ValidatorUtil.requireEmail(email);
ValidatorUtil.requirePhone(phone);
```

---

## 4. 异常体系

### 4.1 BaseException 基础异常

所有业务异常的基类。

#### 构造方法

```java
BaseException(int code, String message)
BaseException(int code, String message, boolean known)
BaseException(int code, String message, Throwable cause)
BaseException(int code, String message, String detail)
```

#### 主要方法

```java
int getCode()           // 获取错误码
String getMessage()      // 获取错误信息
String getDetail()       // 获取详细错误信息
boolean isKnown()        // 是否为已知异常
String getFullMessage()  // 获取完整错误描述
```

### 4.2 BusinessException 业务异常

用于处理业务逻辑中的异常情况。

#### 构造方法

```java
BusinessException(String message)
BusinessException(int code, String message)
BusinessException(String message, Throwable cause)
BusinessException(int code, String message, Object data)
```

#### 使用示例

```java
// 静态工厂方法
throw BusinessException.of("用户名不存在");
throw BusinessException.of(2001, "用户名已注册");
throw BusinessException.of("数据不存在", data);
```

### 4.3 SystemException 系统异常

用于处理系统层面的异常情况。

#### 构造方法

```java
SystemException(String message)
SystemException(int code, String message)
SystemException(String message, Throwable cause)
SystemException(int code, String message, String detail)
```

#### 便捷方法

```java
SystemException.database("连接失败");          // 错误码5001
SystemException.cache("缓存服务不可用");       // 错误码5002
SystemException.network("网络连接超时");       // 错误码5003
SystemException.thirdParty("支付服务", "签名错误");  // 错误码5004
```

### 4.4 ValidationException 参数验证异常

用于处理参数校验失败的情况。

#### 构造方法

```java
ValidationException(String message)
ValidationException(String message, String fieldName, Object rejectedValue)
```

#### 便捷方法

```java
ValidationException.required("username");           // 必填校验
ValidationException.length("name", 2, 20, 25);    // 长度校验
ValidationException.range("age", 0, 150, 200);   // 范围校验
ValidationException.format("email", "xxx@xx.xx", actual);  // 格式校验
```

### 4.5 GlobalExceptionHandler 全局异常处理

统一处理项目中的所有异常。

#### 支持的异常类型

- `BusinessException` - 业务异常
- `SystemException` - 系统异常
- `ValidationException` - 参数验证异常
- `MethodArgumentNotValidException` - 方法参数验证异常
- `ConstraintViolationException` - 约束违反异常
- `BindException` - 参数绑定异常
- `MissingServletRequestParameterException` - 缺少请求参数异常
- `MethodArgumentTypeMismatchException` - 方法参数类型不匹配异常
- `HttpRequestMethodNotSupportedException` - HTTP请求方法不支持异常
- `NoHandlerFoundException` - 未找到处理器异常

---

## 5. 通用模型

### 5.1 Response 统一响应

提供标准化的API响应格式。

#### 响应格式

```json
{
    "code": 200,
    "message": "success",
    "data": {...},
    "timestamp": 1704067200000
}
```

#### 静态工厂方法

```java
Response.success()                          // 成功响应
Response.success(T data)                     // 成功响应（带数据）
Response.success(String message)             // 成功响应（带自定义消息）
Response.success(String message, T data)    // 成功响应（带消息和数据）
Response.error(int code, String message)    // 错误响应
Response.error(ResponseCode errorCode)     // 错误响应（使用枚举）
```

#### 响应码枚举

| 枚举值 | 状态码 | 说明 |
|--------|--------|------|
| SUCCESS | 200 | 成功 |
| BAD_REQUEST | 400 | 请求错误 |
| UNAUTHORIZED | 401 | 未授权 |
| FORBIDDEN | 403 | 禁止访问 |
| NOT_FOUND | 404 | 未找到 |
| METHOD_NOT_ALLOWED | 405 | 请求方法不支持 |
| CONFLICT | 409 | 资源冲突 |
| INVALID_PARAMETER | 422 | 请求参数错误 |
| INTERNAL_SERVER_ERROR | 500 | 系统内部错误 |
| SERVICE_UNAVAILABLE | 503 | 服务不可用 |

#### 使用示例

```java
// 成功响应
return Response.success(user);

// 成功响应（带分页）
return Response.success("查询成功", pageResult);

// 错误响应
return Response.error(400, "参数错误");

// 错误响应（带详情）
Map<String, Object> errors = new HashMap<>();
errors.put("field", "username");
errors.put("message", "用户名已存在");
return Response.error(400, "验证失败", errors);
```

### 5.2 PageQuery 分页查询

提供分页查询所需的基本参数。

#### 属性

| 属性 | 类型 | 默认值 | 说明 |
|------|------|--------|------|
| pageNum | int | 1 | 页码（从1开始） |
| pageSize | int | 10 | 每页大小 |
| orderBy | String | null | 排序字段 |
| orderDirection | String | "asc" | 排序方向 |

#### 主要方法

```java
int getOffset()              // 计算偏移量
boolean hasOrderBy()         // 判断是否需要排序
boolean isAscending()        // 判断是否为升序
void validate()              // 校验参数有效性
```

### 5.3 PageResult 分页结果

封装分页查询的结果。

#### 属性

| 属性 | 类型 | 说明 |
|------|------|------|
| total | long | 总记录数 |
| pages | int | 总页数 |
| pageNum | int | 当前页码 |
| pageSize | int | 每页大小 |
| hasPrevious | boolean | 是否有上一页 |
| hasNext | boolean | 是否有下一页 |
| isFirst | boolean | 是否为首页 |
| isLast | boolean | 是否为末页 |
| list | List<T> | 当前页数据 |

#### 静态工厂方法

```java
PageResult.empty()  // 空的翻页结果
PageResult.of(List<T> list, long total, int pageNum, int pageSize)
```

---

## 6. 常量定义

### 6.1 SystemConstant 系统常量

定义系统级别的常量。

#### 分类常量

| 常量类 | 说明 |
|--------|------|
| DEFAULT_CHARSET | 默认字符编码 |
| DEFAULT_DATE_FORMAT | 默认日期格式 |
| DEFAULT_PAGE_NUM | 默认页码 |
| DEFAULT_PAGE_SIZE | 默认分页大小 |
| MAX_PAGE_SIZE | 最大分页大小 |
| HTTP_CONNECT_TIMEOUT | HTTP连接超时 |
| HTTP_READ_TIMEOUT | HTTP读取超时 |
| MAX_FILE_UPLOAD_SIZE | 文件上传最大大小 |
| MIN_PASSWORD_LENGTH | 密码最小长度 |
| MAX_PASSWORD_LENGTH | 密码最大长度 |
| VERIFICATION_CODE_LENGTH | 验证码长度 |
| CACHE_KEY_USER_TOKEN | 用户Token缓存键前缀 |
| HEADER_TOKEN | Token请求头 |
| CONTENT_TYPE_JSON | JSON内容类型 |

### 6.2 BusinessConstant 业务常量

定义业务级别的常量。

#### 错误码范围

| 范围 | 说明 |
|------|------|
| 1000-1999 | 通用业务错误码 |
| 2000-2999 | 用户业务错误码 |
| 3000-3999 | 订单业务错误码 |
| 4000-4999 | 支付业务错误码 |
| 5000-5999 | 账户业务错误码 |
| 6000-6999 | 商品业务错误码 |
| 7000-7999 | 消息业务错误码 |

---

## 7. 通用注解

### 7.1 @Log 日志记录注解

自动记录方法调用信息。

#### 注解属性

```java
String value() default "";           // 日志描述
LogType type() default LogType.OPERATION;  // 日志类型
boolean logParams() default true;    // 是否记录参数
boolean logResult() default false;   // 是否记录返回值
boolean logExecutionTime() default true;  // 是否记录执行时间
boolean logException() default true;  // 是否记录异常
int maskParamsLength() default 0;    // 参数脱敏长度
String[] excludeParams() default {"password", "token", "secret"};
```

#### 日志类型

```java
enum LogType {
    OPERATION,   // 操作日志
    LOGIN,        // 登录日志
    LOGOUT,       // 登出日志
    CREATE,       // 创建操作
    UPDATE,       // 更新操作
    DELETE,       // 删除操作
    QUERY,        // 查询操作
    EXPORT,       // 导出操作
    IMPORT,       // 导入操作
    AUDIT,        // 审核操作
    OTHER         // 其他操作
}
```

#### 使用示例

```java
@Log(value = "用户登录", type = LogType.LOGIN)
public void login(String username, String password) {
    // ...
}

@Log(value = "创建订单", type = LogType.CREATE, excludeParams = {"password"})
public Order createOrder(Order order) {
    // ...
}
```

### 7.2 @RateLimit 限流注解

防止接口被恶意调用或突发流量冲击。

#### 注解属性

```java
String key() default "";              // 限流key
int limit() default 100;              // 限流次数
int period() default 60;              // 时间周期（秒）
LimitType type() default LimitType.DEFAULT;  // 限流类型
String message() default "Too many requests";  // 提示消息
boolean enabled() default true;       // 是否启用
```

#### 限流类型

```java
enum LimitType {
    DEFAULT,    // 默认限流（基于IP）
    USER,       // 基于用户限流
    METHOD,     // 基于接口限流
    IP_USER,    // 基于IP+用户组合限流
    IP_METHOD   // 基于IP+方法组合限流
}
```

#### 使用示例

```java
@RateLimit(key = "user:login", limit = 10, period = 60)
public void login(String username, String password) {
    // ...
}

@RateLimit(key = "#userId", limit = 100, period = 60, type = LimitType.USER)
public void getUserInfo(Long userId) {
    // ...
}
```

### 7.3 @Cache/@CacheEvict/@CachePut 缓存注解

用于标记需要缓存的方法。

#### Cacheable 注解属性

```java
String key();                         // 缓存key
long expire() default 3600;            // 过期时间
TimeUnit unit() default TimeUnit.SECONDS;  // 时间单位
String condition() default "";         // 缓存条件
boolean enabled() default true;       // 是否启用
```

#### CacheEvict 注解属性

```java
String key();                         // 缓存key
boolean allEntries() default false;   // 是否删除所有匹配缓存
String condition() default "";         // 删除条件
boolean enabled() default true;       // 是否启用
```

#### 使用示例

```java
@Cacheable(key = "'user:' + #userId", expire = 3600)
public User getUser(Long userId) {
    return userDao.findById(userId);
}

@CacheEvict(key = "'user:' + #userId")
public void updateUser(Long userId, User user) {
    userDao.update(user);
}

@CachePut(key = "'user:' + #user.id")
public User refreshUser(User user) {
    return userDao.update(user);
}
```

---

## 8. 通用切面

### 8.1 LogAspect 日志切面

自动拦截标注了@Log注解的方法，记录方法调用日志。

#### 功能特点

- 自动记录方法名称和类名
- 支持参数脱敏和排除
- 支持记录方法返回值
- 支持记录方法执行时间
- 支持记录异常信息

### 8.2 PerformanceAspect 性能监控切面

自动拦截Spring管理的Bean方法，记录方法执行时间和调用统计。

#### 功能特点

- 记录方法执行时间
- 记录方法调用次数
- 统计平均、最大、最小执行时间
- 自动识别慢方法（默认3秒）

#### 统计信息

```java
// 获取方法统计信息
PerformanceAspect.MethodStats stats = performanceAspect.getMethodStats("UserService.getUser");

// 获取调用次数
long count = stats.getCount();

// 获取平均执行时间
long avgTime = stats.getAverageTime();

// 获取最大执行时间
long maxTime = stats.getMaxTime();

// 打印统计信息
performanceAspect.printStats();
```

---

## 9. 配置类

### 9.1 CommonConfig 通用配置

提供Web MVC的通用配置。

#### 配置内容

- Jackson ObjectMapper 配置
- JSON HttpMessageConverter 配置
- CORS 跨域配置
- 静态资源处理配置

### 9.2 AsyncConfig 异步配置

提供异步任务的线程池配置。

#### 线程池类型

| 线程池 | 核心线程 | 最大线程 | 队列容量 | 适用场景 |
|--------|----------|----------|----------|----------|
| asyncExecutor | 5 | 10 | 200 | 默认异步任务 |
| businessAsyncExecutor | 10 | 20 | 500 | 业务逻辑异步处理 |
| ioAsyncExecutor | 20 | 50 | 1000 | IO密集型任务 |
| commonTaskExecutor | 8 | 16 | 500 | 通用任务 |
| scheduledTaskExecutor | 4 | 8 | 100 | 定时任务 |
| batchTaskExecutor | 4 | 8 | 100 | 批处理任务 |

---

## 10. 使用指南

### 10.1 引入依赖

在项目的pom.xml中添加依赖：

```xml
<dependency>
    <groupId>com.qrx</groupId>
    <artifactId>code-common-base</artifactId>
    <version>1.0-SNAPSHOT</version>
</dependency>
```

### 10.2 启用组件扫描

在Spring Boot启动类上添加组件扫描：

```java
@SpringBootApplication
@ComponentScan(basePackages = {"com.qrx.common", "com.qrx"})
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```

### 10.3 全局异常处理

在Spring Boot启动类上启用全局异常处理：

```java
@SpringBootApplication
@Import(com.qrx.common.exception.GlobalExceptionHandler.class)
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}
```

### 10.4 使用示例

#### Controller层示例

```java
@RestController
@RequestMapping("/api/users")
public class UserController {

    @Log(value = "获取用户信息", type = LogType.QUERY)
    @GetMapping("/{id}")
    public Response<User> getUser(@PathVariable Long id) {
        User user = userService.getUser(id);
        return Response.success(user);
    }

    @Log(value = "创建用户", type = LogType.CREATE)
    @PostMapping
    public Response<User> createUser(@RequestBody @Valid UserDTO userDTO) {
        User user = userService.createUser(userDTO);
        return Response.success("用户创建成功", user);
    }

    @RateLimit(key = "'user:login'", limit = 10, period = 60)
    @PostMapping("/login")
    public Response<LoginVO> login(@RequestBody LoginDTO loginDTO) {
        LoginVO loginVO = userService.login(loginDTO);
        return Response.success(loginVO);
    }
}
```

#### Service层示例

```java
@Service
public class UserServiceImpl implements UserService {

    @Cacheable(key = "'user:' + #id", expire = 3600)
    @Override
    public User getUser(Long id) {
        return userRepository.findById(id)
            .orElseThrow(() -> BusinessException.of("用户不存在"));
    }

    @CacheEvict(key = "'user:' + #id")
    @Override
    public void updateUser(Long id, User user) {
        // 更新用户逻辑
    }
}
```

#### 参数校验示例

```java
@PostMapping("/register")
public Response<Void> register(@RequestBody UserDTO userDTO) {
    // 使用工具类校验
    ValidatorUtil.requireNonEmpty(userDTO.getUsername(), "username");
    ValidatorUtil.requireEmail(userDTO.getEmail());
    ValidatorUtil.requirePhone(userDTO.getPhone());
    ValidatorUtil.requirePassword(userDTO.getPassword());

    // 业务逻辑
    userService.register(userDTO);
    return Response.success("注册成功");
}
```

---

## 11. 版本历史

| 版本 | 日期 | 说明 |
|------|------|------|
| 1.0.0 | 2024-01-01 | 初始版本，包含基础工具类、异常体系、通用模型等 |

---

## 12. 贡献指南

### 12.1 代码规范

- 遵循阿里巴巴Java开发规范
- 所有类和方法必须有Javadoc注释
- 单元测试覆盖率≥80%
- 使用Lombok简化代码

### 12.2 提交规范

- feat: 新功能
- fix: Bug修复
- docs: 文档更新
- style: 代码格式调整
- refactor: 重构
- test: 测试相关
- chore: 构建相关

---

## 13. 许可证

本项目采用 MIT 许可证。
