package com.qrx.scanner.domain.java;

import com.github.javaparser.ast.CompilationUnit;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.nio.file.Path;

/**
 * 解析后的文件模型
 *
 * @author yourcompany
 * @since 0.1.0
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ParsedFile {

    /**
     * 文件路径
     */
    private Path filePath;

    /**
     * 编译单元（AST）
     */
    private CompilationUnit compilationUnit;
}