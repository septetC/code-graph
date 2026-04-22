package com.qrx.common.util.file;

import java.io.*;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;

/**
 * 文件工具类
 *
 * <p>提供常用的文件操作方法，包括文件读写、复制、移动、删除等</p>
 *
 * @author qrx
 * @version 1.0.0
 * @since 2024-01-01
 */
public final class FileUtil {

    /**
     * 私有构造函数，防止实例化
     */
    private FileUtil() {
        throw new UnsupportedOperationException("Utility class cannot be instantiated");
    }

    /**
     * 读取文件内容（默认UTF-8编码）
     *
     * @param filePath 文件路径
     * @return 文件内容
     */
    public static String readToString(final String filePath) {
        return readToString(filePath, StandardCharsets.UTF_8);
    }

    /**
     * 读取文件内容
     *
     * @param filePath 文件路径
     * @param charset  字符编码
     * @return 文件内容
     */
    public static String readToString(final String filePath, final Charset charset) {
        try {
            return new String(Files.readAllBytes(Paths.get(filePath)), charset);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read file: " + filePath, e);
        }
    }

    /**
     * 读取文件内容到字节数组
     *
     * @param filePath 文件路径
     * @return 文件内容的字节数组
     */
    public static byte[] readToBytes(final String filePath) {
        try {
            return Files.readAllBytes(Paths.get(filePath));
        } catch (IOException e) {
            throw new RuntimeException("Failed to read file: " + filePath, e);
        }
    }

    /**
     * 写入字符串到文件（覆盖模式）
     *
     * @param filePath 文件路径
     * @param content  待写入的内容
     */
    public static void writeToFile(final String filePath, final String content) {
        writeToFile(filePath, content, StandardCharsets.UTF_8, false);
    }

    /**
     * 写入字符串到文件
     *
     * @param filePath 文件路径
     * @param content  待写入的内容
     * @param charset  字符编码
     * @param append   是否追加模式
     */
    public static void writeToFile(final String filePath, final String content, final Charset charset, final boolean append) {
        try {
            ensureParentDirExists(filePath);
            Files.write(Paths.get(filePath), content.getBytes(charset),
                    append ? StandardOpenOption.APPEND : StandardOpenOption.CREATE,
                    append ? StandardOpenOption.WRITE : StandardOpenOption.TRUNCATE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write file: " + filePath, e);
        }
    }

    /**
     * 写入字节数组到文件
     *
     * @param filePath 文件路径
     * @param bytes    待写入的字节数组
     */
    public static void writeToFile(final String filePath, final byte[] bytes) {
        try {
            ensureParentDirExists(filePath);
            Files.write(Paths.get(filePath), bytes);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write file: " + filePath, e);
        }
    }

    /**
     * 按行读取文件
     *
     * @param filePath 文件路径
     * @return 文件所有行的列表
     */
    public static java.util.List<String> readLines(final String filePath) {
        try {
            return Files.readAllLines(Paths.get(filePath), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to read file lines: " + filePath, e);
        }
    }

    /**
     * 按行写入文件
     *
     * @param filePath 文件路径
     * @param lines    待写入的行列表
     */
    public static void writeLines(final String filePath, final java.util.List<String> lines) {
        try {
            ensureParentDirExists(filePath);
            Files.write(Paths.get(filePath), lines, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Failed to write file lines: " + filePath, e);
        }
    }

    /**
     * 复制文件
     *
     * @param sourcePath 源文件路径
     * @param destPath   目标文件路径
     */
    public static void copyFile(final String sourcePath, final String destPath) {
        try {
            ensureParentDirExists(destPath);
            Files.copy(Paths.get(sourcePath), Paths.get(destPath), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Failed to copy file from " + sourcePath + " to " + destPath, e);
        }
    }

    /**
     * 复制文件（带进度回调）
     *
     * @param sourcePath 源文件路径
     * @param destPath   目标文件路径
     * @param callback   进度回调
     */
    public static void copyFileWithProgress(final String sourcePath, final String destPath,
                                            final java.util.function.Consumer<Long> callback) {
        try (FileInputStream fis = new FileInputStream(sourcePath);
             FileOutputStream fos = new FileOutputStream(destPath);
             FileChannel inChannel = fis.getChannel();
             FileChannel outChannel = fos.getChannel()) {

            ensureParentDirExists(destPath);
            long size = inChannel.size();
            long transferred = 0;
            long chunkSize = 1024 * 1024;
            long position = 0;

            while (transferred < size) {
                long remaining = size - transferred;
                long toTransfer = Math.min(chunkSize, remaining);
                transferred += outChannel.transferFrom(inChannel, position, toTransfer);
                position += toTransfer;
                if (callback != null) {
                    callback.accept(transferred * 100 / size);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to copy file with progress", e);
        }
    }

    /**
     * 移动文件
     *
     * @param sourcePath 源文件路径
     * @param destPath   目标文件路径
     */
    public static void moveFile(final String sourcePath, final String destPath) {
        try {
            ensureParentDirExists(destPath);
            Files.move(Paths.get(sourcePath), Paths.get(destPath),
                    StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
        } catch (IOException e) {
            throw new RuntimeException("Failed to move file from " + sourcePath + " to " + destPath, e);
        }
    }

    /**
     * 重命名文件
     *
     * @param oldName 旧文件名
     * @param newName 新文件名
     * @return true-重命名成功，false-重命名失败
     */
    public static boolean renameFile(final String oldName, final String newName) {
        File file = new File(oldName);
        return file.renameTo(new File(newName));
    }

    /**
     * 删除文件
     *
     * @param filePath 文件路径
     * @return true-删除成功，false-删除失败
     */
    public static boolean deleteFile(final String filePath) {
        try {
            return Files.deleteIfExists(Paths.get(filePath));
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete file: " + filePath, e);
        }
    }

    /**
     * 删除目录（递归删除所有子目录和文件）
     *
     * @param dirPath 目录路径
     * @return true-删除成功，false-删除失败
     */
    public static boolean deleteDirectory(final String dirPath) {
        try {
            Path path = Paths.get(dirPath);
            if (!Files.exists(path)) {
                return true;
            }
            Files.walk(path)
                    .sorted((a, b) -> b.compareTo(a))
                    .forEach(p -> {
                        try {
                            Files.delete(p);
                        } catch (IOException e) {
                            throw new RuntimeException("Failed to delete: " + p, e);
                        }
                    });
            return true;
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete directory: " + dirPath, e);
        }
    }

    /**
     * 创建目录（如果不存在）
     *
     * @param dirPath 目录路径
     */
    public static void createDirectory(final String dirPath) {
        try {
            Files.createDirectories(Paths.get(dirPath));
        } catch (IOException e) {
            throw new RuntimeException("Failed to create directory: " + dirPath, e);
        }
    }

    /**
     * 创建文件（如果不存在）
     *
     * @param filePath 文件路径
     */
    public static void createFile(final String filePath) {
        try {
            ensureParentDirExists(filePath);
            Files.createFile(Paths.get(filePath));
        } catch (IOException e) {
            throw new RuntimeException("Failed to create file: " + filePath, e);
        }
    }

    /**
     * 判断文件是否存在
     *
     * @param filePath 文件路径
     * @return true-存在，false-不存在
     */
    public static boolean exists(final String filePath) {
        return Files.exists(Paths.get(filePath));
    }

    /**
     * 判断是否为文件
     *
     * @param filePath 文件路径
     * @return true-是文件，false-不是文件
     */
    public static boolean isFile(final String filePath) {
        return Files.isRegularFile(Paths.get(filePath));
    }

    /**
     * 判断是否为目录
     *
     * @param dirPath 目录路径
     * @return true-是目录，false-不是目录
     */
    public static boolean isDirectory(final String dirPath) {
        return Files.isDirectory(Paths.get(dirPath));
    }

    /**
     * 获取文件大小（字节）
     *
     * @param filePath 文件路径
     * @return 文件大小（字节）
     */
    public static long getFileSize(final String filePath) {
        try {
            return Files.size(Paths.get(filePath));
        } catch (IOException e) {
            throw new RuntimeException("Failed to get file size: " + filePath, e);
        }
    }

    /**
     * 获取文件大小（人类可读格式）
     *
     * @param filePath 文件路径
     * @return 文件大小（如：1.5MB）
     */
    public static String getFileSizeFormatted(final String filePath) {
        long size = getFileSize(filePath);
        return formatFileSize(size);
    }

    /**
     * 格式化文件大小
     *
     * @param size 文件大小（字节）
     * @return 格式化后的大小字符串
     */
    public static String formatFileSize(final long size) {
        if (size < 1024) {
            return size + " B";
        } else if (size < 1024 * 1024) {
            return String.format("%.2f KB", size / 1024.0);
        } else if (size < 1024 * 1024 * 1024) {
            return String.format("%.2f MB", size / (1024.0 * 1024));
        } else {
            return String.format("%.2f GB", size / (1024.0 * 1024 * 1024));
        }
    }

    /**
     * 获取文件扩展名
     *
     * @param filePath 文件路径
     * @return 文件扩展名（不包含点号）
     */
    public static String getFileExtension(final String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            return "";
        }
        int lastDotIndex = filePath.lastIndexOf('.');
        int lastSeparatorIndex = filePath.lastIndexOf(File.separator);
        if (lastDotIndex <= lastSeparatorIndex) {
            return "";
        }
        return filePath.substring(lastDotIndex + 1);
    }

    /**
     * 获取文件名（不含扩展名）
     *
     * @param filePath 文件路径
     * @return 不含扩展名的文件名
     */
    public static String getFileNameWithoutExtension(final String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            return "";
        }
        String fileName = new File(filePath).getName();
        int lastDotIndex = fileName.lastIndexOf('.');
        if (lastDotIndex <= 0) {
            return fileName;
        }
        return fileName.substring(0, lastDotIndex);
    }

    /**
     * 获取文件名
     *
     * @param filePath 文件路径
     * @return 文件名
     */
    public static String getFileName(final String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            return "";
        }
        return new File(filePath).getName();
    }

    /**
     * 获取父目录路径
     *
     * @param filePath 文件路径
     * @return 父目录路径
     */
    public static String getParentPath(final String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            return "";
        }
        File file = new File(filePath);
        String parent = file.getParent();
        return parent != null ? parent : "";
    }

    /**
     * 列出目录下的所有文件
     *
     * @param dirPath 目录路径
     * @return 文件路径列表
     */
    public static java.util.List<String> listFiles(final String dirPath) {
        return listFiles(dirPath, false);
    }

    /**
     * 列出目录下的所有文件
     *
     * @param dirPath    目录路径
     * @param recursive  是否递归子目录
     * @return 文件路径列表
     */
    public static java.util.List<String> listFiles(final String dirPath, final boolean recursive) {
        java.util.List<String> files = new java.util.ArrayList<>();
        try {
            Path path = Paths.get(dirPath);
            if (!Files.isDirectory(path)) {
                return files;
            }
            if (recursive) {
                Files.walk(path, java.nio.file.FileVisitOption.FOLLOW_LINKS)
                        .filter(Files::isRegularFile)
                        .forEach(p -> files.add(p.toString()));
            } else {
                Files.list(path)
                        .filter(Files::isRegularFile)
                        .forEach(p -> files.add(p.toString()));
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to list files in directory: " + dirPath, e);
        }
        return files;
    }

    /**
     * 列出目录下的所有子目录
     *
     * @param dirPath 目录路径
     * @return 子目录路径列表
     */
    public static java.util.List<String> listDirectories(final String dirPath) {
        java.util.List<String> directories = new java.util.ArrayList<>();
        try {
            Path path = Paths.get(dirPath);
            if (!Files.isDirectory(path)) {
                return directories;
            }
            Files.list(path)
                    .filter(Files::isDirectory)
                    .forEach(p -> directories.add(p.toString()));
        } catch (IOException e) {
            throw new RuntimeException("Failed to list directories in: " + dirPath, e);
        }
        return directories;
    }

    /**
     * 确保父目录存在
     *
     * @param filePath 文件路径
     */
    private static void ensureParentDirExists(final String filePath) {
        Path parentPath = Paths.get(filePath).getParent();
        if (parentPath != null && !Files.exists(parentPath)) {
            try {
                Files.createDirectories(parentPath);
            } catch (IOException e) {
                throw new RuntimeException("Failed to create parent directory for: " + filePath, e);
            }
        }
    }

    /**
     * 创建临时文件
     *
     * @param prefix 文件名前缀
     * @param suffix 文件名后缀
     * @return 临时文件对象
     */
    public static File createTempFile(final String prefix, final String suffix) {
        try {
            return File.createTempFile(prefix, suffix);
        } catch (IOException e) {
            throw new RuntimeException("Failed to create temp file", e);
        }
    }

    /**
     * 创建临时目录
     *
     * @param prefix 目录名前缀
     * @return 临时目录对象
     */
    public static File createTempDirectory(final String prefix) {
        try {
            File tempDir = Files.createTempDirectory(prefix).toFile();
            return tempDir;
        } catch (IOException e) {
            throw new RuntimeException("Failed to create temp directory", e);
        }
    }

    /**
     * 设置文件修改时间
     *
     * @param filePath 文件路径
     * @param time     修改时间（毫秒）
     */
    public static void setLastModifiedTime(final String filePath, final long time) {
        try {
            File file = new File(filePath);
            file.setLastModified(time);
        } catch (Exception e) {
            throw new RuntimeException("Failed to set last modified time", e);
        }
    }

    /**
     * 获取文件修改时间
     *
     * @param filePath 文件路径
     * @return 修改时间（毫秒）
     */
    public static long getLastModifiedTime(final String filePath) {
        File file = new File(filePath);
        return file.lastModified();
    }
}
