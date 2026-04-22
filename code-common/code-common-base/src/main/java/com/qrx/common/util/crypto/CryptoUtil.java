package com.qrx.common.util.crypto;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.DESedeKeySpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.security.spec.EncodedKeySpec;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.UUID;

/**
 * 加密解密工具类
 *
 * <p>提供常用的加密解密算法，包括MD5、SHA、HMAC、AES、DES、DESede、RSA等</p>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public final class CryptoUtil {

    /**
     * 私有构造函数，防止实例化
     */
    private CryptoUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * MD5加密
     *
     * <p>将字符串转换为MD5摘要（32位十六进制字符串）</p>
     *
     * @param data 待加密的字符串
     * @return MD5摘要（32位十六进制字符串）
     */
    public static String md5(final String data) {
        if (data == null) {
            return null;
        }
        return hashAlgorithm("MD5", data);
    }

    /**
     * MD5加密（字节数组）
     *
     * @param data 待加密的字节数组
     * @return MD5摘要（32位十六进制字符串）
     */
    public static String md5(final byte[] data) {
        if (data == null) {
            return null;
        }
        return hashAlgorithm("MD5", data);
    }

    /**
     * SHA-1加密
     *
     * <p>将字符串转换为SHA-1摘要</p>
     *
     * @param data 待加密的字符串
     * @return SHA-1摘要（40位十六进制字符串）
     */
    public static String sha1(final String data) {
        if (data == null) {
            return null;
        }
        return hashAlgorithm("SHA-1", data);
    }

    /**
     * SHA-1加密（字节数组）
     *
     * @param data 待加密的字节数组
     * @return SHA-1摘要（40位十六进制字符串）
     */
    public static String sha1(final byte[] data) {
        if (data == null) {
            return null;
        }
        return hashAlgorithm("SHA-1", data);
    }

    /**
     * SHA-256加密
     *
     * <p>将字符串转换为SHA-256摘要</p>
     *
     * @param data 待加密的字符串
     * @return SHA-256摘要（64位十六进制字符串）
     */
    public static String sha256(final String data) {
        if (data == null) {
            return null;
        }
        return hashAlgorithm("SHA-256", data);
    }

    /**
     * SHA-256加密（字节数组）
     *
     * @param data 待加密的字节数组
     * @return SHA-256摘要（64位十六进制字符串）
     */
    public static String sha256(final byte[] data) {
        if (data == null) {
            return null;
        }
        return hashAlgorithm("SHA-256", data);
    }

    /**
     * SHA-512加密
     *
     * <p>将字符串转换为SHA-512摘要</p>
     *
     * @param data 待加密的字符串
     * @return SHA-512摘要（128位十六进制字符串）
     */
    public static String sha512(final String data) {
        if (data == null) {
            return null;
        }
        return hashAlgorithm("SHA-512", data);
    }

    /**
     * SHA-512加密（字节数组）
     *
     * @param data 待加密的字节数组
     * @return SHA-512摘要（128位十六进制字符串）
     */
    public static String sha512(final byte[] data) {
        if (data == null) {
            return null;
        }
        return hashAlgorithm("SHA-512", data);
    }

    /**
     * HmacSHA256加密
     *
     * <p>使用HMAC-SHA256算法进行加密</p>
     *
     * @param data 待加密的数据
     * @param key  密钥
     * @return 加密后的十六进制字符串
     */
    public static String hmacSha256(final String data, final String key) {
        if (data == null || key == null) {
            return null;
        }
        try {
            SecretKeySpec secretKey = new SecretKeySpec(key.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(secretKey);
            byte[] bytes = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(bytes);
        } catch (Exception e) {
            throw new RuntimeException("HmacSHA256 encryption failed", e);
        }
    }

    /**
     * BASE64编码
     *
     * @param data 待编码的字节数组
     * @return Base64编码后的字符串
     */
    public static String base64Encode(final byte[] data) {
        if (data == null) {
            return null;
        }
        return Base64.getEncoder().encodeToString(data);
    }

    /**
     * BASE64解码
     *
     * @param encodedData Base64编码的字符串
     * @return 解码后的字节数组
     */
    public static byte[] base64Decode(final String encodedData) {
        if (encodedData == null) {
            return null;
        }
        return Base64.getDecoder().decode(encodedData);
    }

    /**
     * BASE64编码（URL安全模式）
     *
     * @param data 待编码的字节数组
     * @return Base64编码后的字符串（URL安全）
     */
    public static String base64UrlEncode(final byte[] data) {
        if (data == null) {
            return null;
        }
        return Base64.getUrlEncoder().encodeToString(data);
    }

    /**
     * BASE64解码（URL安全模式）
     *
     * @param encodedData Base64编码的字符串（URL安全）
     * @return 解码后的字节数组
     */
    public static byte[] base64UrlDecode(final String encodedData) {
        if (encodedData == null) {
            return null;
        }
        return Base64.getUrlDecoder().decode(encodedData);
    }

    /**
     * AES加密
     *
     * <p>使用AES算法进行对称加密</p>
     *
     * @param data 待加密的数据
     * @param key  密钥（必须是16、24或32字节）
     * @return Base64编码的加密结果
     */
    public static String aesEncrypt(final String data, final String key) {
        if (data == null || key == null) {
            return null;
        }
        try {
            SecretKeySpec secretKey = new SecretKeySpec(padKey(key, 16).getBytes(StandardCharsets.UTF_8), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] bytes = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
            return base64Encode(bytes);
        } catch (Exception e) {
            throw new RuntimeException("AES encryption failed", e);
        }
    }

    /**
     * AES解密
     *
     * <p>使用AES算法进行对称解密</p>
     *
     * @param encryptedData Base64编码的加密数据
     * @param key           密钥（必须是16、24或32字节）
     * @return 解密后的字符串
     */
    public static String aesDecrypt(final String encryptedData, final String key) {
        if (encryptedData == null || key == null) {
            return null;
        }
        try {
            SecretKeySpec secretKey = new SecretKeySpec(padKey(key, 16).getBytes(StandardCharsets.UTF_8), "AES");
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] bytes = cipher.doFinal(base64Decode(encryptedData));
            return new String(bytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("AES decryption failed", e);
        }
    }

    /**
     * AES加密（指定密钥长度）
     *
     * @param data       待加密的数据
     * @param key        密钥
     * @param keyLength  密钥长度（128、192或256）
     * @return Base64编码的加密结果
     */
    public static String aesEncrypt(final String data, final String key, final int keyLength) {
        if (data == null || key == null) {
            return null;
        }
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(keyLength);
            SecretKey secretKey = keyGenerator.generateKey();
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] bytes = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
            return base64Encode(bytes);
        } catch (Exception e) {
            throw new RuntimeException("AES encryption failed", e);
        }
    }

    /**
     * DES加密
     *
     * <p>使用DES算法进行对称加密</p>
     *
     * @param data 待加密的数据
     * @param key  密钥（必须是8字节）
     * @return Base64编码的加密结果
     */
    public static String desEncrypt(final String data, final String key) {
        if (data == null || key == null) {
            return null;
        }
        try {
            DESKeySpec desKeySpec = new DESKeySpec(padKey(key, 8).getBytes(StandardCharsets.UTF_8));
            SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
            SecretKey secretKey = keyFactory.generateSecret(desKeySpec);
            Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] bytes = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
            return base64Encode(bytes);
        } catch (Exception e) {
            throw new RuntimeException("DES encryption failed", e);
        }
    }

    /**
     * DES解密
     *
     * <p>使用DES算法进行对称解密</p>
     *
     * @param encryptedData Base64编码的加密数据
     * @param key           密钥（必须是8字节）
     * @return 解密后的字符串
     */
    public static String desDecrypt(final String encryptedData, final String key) {
        if (encryptedData == null || key == null) {
            return null;
        }
        try {
            DESKeySpec desKeySpec = new DESKeySpec(padKey(key, 8).getBytes(StandardCharsets.UTF_8));
            SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DES");
            SecretKey secretKey = keyFactory.generateSecret(desKeySpec);
            Cipher cipher = Cipher.getInstance("DES/ECB/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] bytes = cipher.doFinal(base64Decode(encryptedData));
            return new String(bytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("DES decryption failed", e);
        }
    }

    /**
     * 3DES加密
     *
     * <p>使用DESede（Triple DES）算法进行对称加密</p>
     *
     * @param data 待加密的数据
     * @param key  密钥（必须是24字节）
     * @return Base64编码的加密结果
     */
    public static String desedeEncrypt(final String data, final String key) {
        if (data == null || key == null) {
            return null;
        }
        try {
            DESedeKeySpec desKeySpec = new DESedeKeySpec(padKey(key, 24).getBytes(StandardCharsets.UTF_8));
            SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DESede");
            SecretKey secretKey = keyFactory.generateSecret(desKeySpec);
            Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] bytes = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
            return base64Encode(bytes);
        } catch (Exception e) {
            throw new RuntimeException("3DES encryption failed", e);
        }
    }

    /**
     * 3DES解密
     *
     * <p>使用DESede（Triple DES）算法进行对称解密</p>
     *
     * @param encryptedData Base64编码的加密数据
     * @param key           密钥（必须是24字节）
     * @return 解密后的字符串
     */
    public static String desedeDecrypt(final String encryptedData, final String key) {
        if (encryptedData == null || key == null) {
            return null;
        }
        try {
            DESedeKeySpec desKeySpec = new DESedeKeySpec(padKey(key, 24).getBytes(StandardCharsets.UTF_8));
            SecretKeyFactory keyFactory = SecretKeyFactory.getInstance("DESede");
            SecretKey secretKey = keyFactory.generateSecret(desKeySpec);
            Cipher cipher = Cipher.getInstance("DESede/ECB/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] bytes = cipher.doFinal(base64Decode(encryptedData));
            return new String(bytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("3DES decryption failed", e);
        }
    }

    /**
     * RSA加密
     *
     * <p>使用RSA算法进行非对称加密</p>
     *
     * @param data       待加密的数据
     * @param publicKey  Base64编码的公钥
     * @return Base64编码的加密结果
     */
    public static String rsaEncrypt(final String data, final String publicKey) {
        if (data == null || publicKey == null) {
            return null;
        }
        try {
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            EncodedKeySpec keySpec = new X509EncodedKeySpec(base64Decode(publicKey));
            Key key = keyFactory.generatePublic(keySpec);
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] bytes = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
            return base64Encode(bytes);
        } catch (Exception e) {
            throw new RuntimeException("RSA encryption failed", e);
        }
    }

    /**
     * RSA解密
     *
     * <p>使用RSA算法进行非对称解密</p>
     *
     * @param encryptedData Base64编码的加密数据
     * @param privateKey    Base64编码的私钥
     * @return 解密后的字符串
     */
    public static String rsaDecrypt(final String encryptedData, final String privateKey) {
        if (encryptedData == null || privateKey == null) {
            return null;
        }
        try {
            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(base64Decode(privateKey));
            Key key = keyFactory.generatePrivate(keySpec);
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(Cipher.DECRYPT_MODE, key);
            byte[] bytes = cipher.doFinal(base64Decode(encryptedData));
            return new String(bytes, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("RSA decryption failed", e);
        }
    }

    /**
     * 生成RSA密钥对
     *
     * @param keySize 密钥长度（1024、2048、4096）
     * @return 包含公钥和私钥的数组 [publicKey, privateKey]
     */
    public static String[] generateRsaKeyPair(final int keySize) {
        try {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA");
            keyPairGenerator.initialize(keySize);
            KeyPair keyPair = keyPairGenerator.generateKeyPair();
            String publicKey = base64Encode(keyPair.getPublic().getEncoded());
            String privateKey = base64Encode(keyPair.getPrivate().getEncoded());
            return new String[]{publicKey, privateKey};
        } catch (Exception e) {
            throw new RuntimeException("RSA key pair generation failed", e);
        }
    }

    /**
     * 生成AES密钥
     *
     * @param keyLength 密钥长度（128、192或256）
     * @return Base64编码的密钥
     */
    public static String generateAesKey(final int keyLength) {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(keyLength);
            SecretKey secretKey = keyGenerator.generateKey();
            return base64Encode(secretKey.getEncoded());
        } catch (Exception e) {
            throw new RuntimeException("AES key generation failed", e);
        }
    }

    /**
     * 密码加密
     *
     * <p>使用MD5和盐值进行密码加密</p>
     *
     * @param password 原始密码
     * @param salt     盐值
     * @return 加密后的密码
     */
    public static String encryptPassword(final String password, final String salt) {
        if (password == null || salt == null) {
            return null;
        }
        return md5(md5(password) + salt);
    }

    /**
     * 密码验证
     *
     * <p>验证密码是否匹配</p>
     *
     * @param rawPassword     原始密码
     * @param encryptedPassword 加密后的密码
     * @param salt            盐值
     * @return true-匹配，false-不匹配
     */
    public static boolean verifyPassword(final String rawPassword, final String encryptedPassword, final String salt) {
        if (rawPassword == null || encryptedPassword == null || salt == null) {
            return false;
        }
        return encryptPassword(rawPassword, salt).equals(encryptedPassword);
    }

    /**
     * 字节数组转十六进制字符串
     *
     * @param bytes 字节数组
     * @return 十六进制字符串
     */
    private static String bytesToHex(final byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

    /**
     * 使用指定算法进行哈希运算
     *
     * @param algorithm 算法名称
     * @param data      待哈希的数据
     * @return 十六进制字符串
     */
    private static String hashAlgorithm(final String algorithm, final String data) {
        try {
            MessageDigest md = MessageDigest.getInstance(algorithm);
            byte[] bytes = md.digest(data.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Hash algorithm not found: " + algorithm, e);
        }
    }

    /**
     * 使用指定算法进行哈希运算（字节数组）
     *
     * @param algorithm 算法名称
     * @param data      待哈希的字节数组
     * @return 十六进制字符串
     */
    private static String hashAlgorithm(final String algorithm, final byte[] data) {
        try {
            MessageDigest md = MessageDigest.getInstance(algorithm);
            byte[] bytes = md.digest(data);
            return bytesToHex(bytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Hash algorithm not found: " + algorithm, e);
        }
    }

    /**
     * 密钥填充到指定长度
     *
     * @param key      原始密钥
     * @param length   目标长度
     * @return 填充后的密钥
     */
    private static String padKey(final String key, final int length) {
        if (key == null) {
            return null;
        }
        if (key.length() >= length) {
            return key.substring(0, length);
        }
        StringBuilder sb = new StringBuilder(key);
        while (sb.length() < length) {
            sb.append(key);
        }
        return sb.substring(0, length);
    }

    /**
     * 生成随机盐值
     *
     * @param length 盐值长度
     * @return 随机盐值
     */
    public static String generateSalt(final int length) {
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[length];
        random.nextBytes(salt);
        return base64Encode(salt).substring(0, length);
    }

    /**
     * 生成UUID
     *
     * @return UUID字符串
     */
    public static String generateUuid() {
        return UUID.randomUUID().toString().replace("-", "");
    }
}
