package com.qrx.common.util.http;

import okhttp3.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/**
 * HTTP工具类
 *
 * <p>提供常用的HTTP操作方法，包括GET、POST、PUT、DELETE请求等，基于OkHttp实现</p>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public final class HttpUtil {

    private static final MediaType JSON_MEDIA_TYPE = MediaType.get("application/json; charset=utf-8");
    private static final MediaType FORM_MEDIA_TYPE = MediaType.get("application/x-www-form-urlencoded; charset=utf-8");

    private static final OkHttpClient CLIENT;

    static {
        CLIENT = new OkHttpClient.Builder()
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .retryOnConnectionFailure(true)
                .build();
    }

    /**
     * 私有构造函数，防止实例化
     */
    private HttpUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * 发送GET请求
     *
     * @param url 请求URL
     * @return 响应字符串
     */
    public static String get(final String url) {
        return get(url, null, null);
    }

    /**
     * 发送GET请求（带请求头）
     *
     * @param url     请求URL
     * @param headers 请求头
     * @return 响应字符串
     */
    public static String get(final String url, final Map<String, String> headers) {
        return get(url, headers, null);
    }

    /**
     * 发送GET请求（带查询参数）
     *
     * @param url    请求URL
     * @param params 查询参数
     * @return 响应字符串
     */
    public static String get(final String url, final Map<String, String> headers, final Map<String, String> params) {
        String fullUrl = buildUrl(url, params);
        Request.Builder requestBuilder = new Request.Builder().url(fullUrl).get();
        addHeaders(requestBuilder, headers);
        return executeRequest(requestBuilder.build());
    }

    /**
     * 发送POST请求（JSON格式）
     *
     * @param url  请求URL
     * @param json JSON格式的请求体
     * @return 响应字符串
     */
    public static String postJson(final String url, final String json) {
        return postJson(url, null, json);
    }

    /**
     * 发送POST请求（JSON格式，带请求头）
     *
     * @param url     请求URL
     * @param headers 请求头
     * @param json    JSON格式的请求体
     * @return 响应字符串
     */
    public static String postJson(final String url, final Map<String, String> headers, final String json) {
        RequestBody body = RequestBody.create(json, JSON_MEDIA_TYPE);
        Request.Builder requestBuilder = new Request.Builder().url(url).post(body);
        addHeaders(requestBuilder, headers);
        return executeRequest(requestBuilder.build());
    }

    /**
     * 发送POST请求（表单格式）
     *
     * @param url    请求URL
     * @param params 表单参数
     * @return 响应字符串
     */
    public static String postForm(final String url, final Map<String, String> params) {
        return postForm(url, null, params);
    }

    /**
     * 发送POST请求（表单格式，带请求头）
     *
     * @param url     请求URL
     * @param headers 请求头
     * @param params  表单参数
     * @return 响应字符串
     */
    public static String postForm(final String url, final Map<String, String> headers, final Map<String, String> params) {
        FormBody.Builder formBuilder = new FormBody.Builder();
        if (params != null) {
            params.forEach(formBuilder::add);
        }
        RequestBody body = formBuilder.build();
        Request.Builder requestBuilder = new Request.Builder().url(url).post(body);
        addHeaders(requestBuilder, headers);
        return executeRequest(requestBuilder.build());
    }

    /**
     * 发送PUT请求（JSON格式）
     *
     * @param url  请求URL
     * @param json JSON格式的请求体
     * @return 响应字符串
     */
    public static String putJson(final String url, final String json) {
        return putJson(url, null, json);
    }

    /**
     * 发送PUT请求（JSON格式，带请求头）
     *
     * @param url     请求URL
     * @param headers 请求头
     * @param json    JSON格式的请求体
     * @return 响应字符串
     */
    public static String putJson(final String url, final Map<String, String> headers, final String json) {
        RequestBody body = RequestBody.create(json, JSON_MEDIA_TYPE);
        Request.Builder requestBuilder = new Request.Builder().url(url).put(body);
        addHeaders(requestBuilder, headers);
        return executeRequest(requestBuilder.build());
    }

    /**
     * 发送DELETE请求
     *
     * @param url 请求URL
     * @return 响应字符串
     */
    public static String delete(final String url) {
        return delete(url, null, null);
    }

    /**
     * 发送DELETE请求（带查询参数）
     *
     * @param url    请求URL
     * @param params 查询参数
     * @return 响应字符串
     */
    public static String delete(final String url, final Map<String, String> params) {
        return delete(url, null, params);
    }

    /**
     * 发送DELETE请求（带请求头）
     *
     * @param url     请求URL
     * @param headers 请求头
     * @param params  查询参数
     * @return 响应字符串
     */
    public static String delete(final String url, final Map<String, String> headers, final Map<String, String> params) {
        String fullUrl = buildUrl(url, params);
        Request.Builder requestBuilder = new Request.Builder().url(fullUrl).delete();
        addHeaders(requestBuilder, headers);
        return executeRequest(requestBuilder.build());
    }

    /**
     * 发送DELETE请求（带请求体）
     *
     * @param url     请求URL
     * @param headers 请求头
     * @param json    JSON格式的请求体
     * @return 响应字符串
     */
    public static String deleteWithBody(final String url, final Map<String, String> headers, final String json) {
        RequestBody body = RequestBody.create(json, JSON_MEDIA_TYPE);
        Request.Builder requestBuilder = new Request.Builder().url(url).delete(body);
        addHeaders(requestBuilder, headers);
        return executeRequest(requestBuilder.build());
    }

    /**
     * 发送PATCH请求（JSON格式）
     *
     * @param url  请求URL
     * @param json JSON格式的请求体
     * @return 响应字符串
     */
    public static String patchJson(final String url, final String json) {
        return patchJson(url, null, json);
    }

    /**
     * 发送PATCH请求（JSON格式，带请求头）
     *
     * @param url     请求URL
     * @param headers 请求头
     * @param json    JSON格式的请求体
     * @return 响应字符串
     */
    public static String patchJson(final String url, final Map<String, String> headers, final String json) {
        RequestBody body = RequestBody.create(json, JSON_MEDIA_TYPE);
        Request.Builder requestBuilder = new Request.Builder().url(url).patch(body);
        addHeaders(requestBuilder, headers);
        return executeRequest(requestBuilder.build());
    }

    /**
     * 下载文件
     *
     * @param url          文件URL
     * @param destFilePath 目标文件路径
     */
    public static void downloadFile(final String url, final String destFilePath) {
        Request request = new Request.Builder().url(url).get().build();
        try (Response response = CLIENT.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Failed to download file: " + response);
            }
            ResponseBody body = response.body();
            if (body != null) {
                Files.write(Paths.get(destFilePath), body.bytes());
            }
        } catch (IOException e) {
            throw new RuntimeException("File download failed", e);
        }
    }

    /**
     * 判断URL是否可访问
     *
     * @param url 请求URL
     * @return true-可访问，false-不可访问
     */
    public static boolean isUrlAccessible(final String url) {
        try {
            Request request = new Request.Builder().url(url).head().build();
            try (Response response = CLIENT.newCall(request).execute()) {
                return response.isSuccessful();
            }
        } catch (IOException e) {
            return false;
        }
    }

    /**
     * 构建带查询参数的URL
     *
     * @param url    基础URL
     * @param params 查询参数
     * @return 完整的URL
     */
    private static String buildUrl(final String url, final Map<String, String> params) {
        if (url == null || url.isEmpty()) {
            return url;
        }
        if (params == null || params.isEmpty()) {
            return url;
        }
        StringBuilder sb = new StringBuilder(url);
        if (!url.contains("?")) {
            sb.append("?");
        } else if (!url.endsWith("&")) {
            sb.append("&");
        }
        params.forEach((key, value) -> {
            if (key != null && !key.isEmpty() && value != null) {
                try {
                    sb.append(key).append("=").append(java.net.URLEncoder.encode(value, "UTF-8")).append("&");
                } catch (java.io.UnsupportedEncodingException e) {
                    sb.append(key).append("=").append(value).append("&");
                }
            }
        });
        String result = sb.toString();
        if (result.endsWith("&")) {
            result = result.substring(0, result.length() - 1);
        }
        return result;
    }

    /**
     * 添加请求头
     *
     * @param requestBuilder 请求构建器
     * @param headers        请求头
     */
    private static void addHeaders(final Request.Builder requestBuilder, final Map<String, String> headers) {
        if (headers != null && !headers.isEmpty()) {
            headers.forEach((key, value) -> {
                if (key != null && !key.isEmpty() && value != null) {
                    requestBuilder.addHeader(key, value);
                }
            });
        }
    }

    /**
     * 执行HTTP请求
     *
     * @param request 请求对象
     * @return 响应字符串
     */
    private static String executeRequest(final Request request) {
        try (Response response = CLIENT.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("HTTP request failed with code: " + response.code());
            }
            ResponseBody body = response.body();
            if (body != null) {
                return body.string();
            }
            return null;
        } catch (IOException e) {
            throw new RuntimeException("HTTP request execution failed", e);
        }
    }

    /**
     * HTTP响应对象
     */
    public static class HttpResponse {
        private int code;
        private String message;
        private String body;
        private Map<String, String> headers;

        public int getCode() {
            return code;
        }

        public void setCode(int code) {
            this.code = code;
        }

        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public String getBody() {
            return body;
        }

        public void setBody(String body) {
            this.body = body;
        }

        public Map<String, String> getHeaders() {
            return headers;
        }

        public void setHeaders(Map<String, String> headers) {
            this.headers = headers;
        }

        public boolean isSuccessful() {
            return code >= 200 && code < 300;
        }
    }
}
