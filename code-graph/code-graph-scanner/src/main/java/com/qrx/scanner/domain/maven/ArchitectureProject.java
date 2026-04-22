package com.qrx.scanner.domain.maven;

import lombok.Data;

import java.util.List;

/**
 * 架构项目模型
 *
 * <p>用于承载 Maven / Gradle / 接口 / Service / Mapper / 表等统一结构
 */
@Data
public class ArchitectureProject {

    private String projectName;
    private String groupId;
    private String artifactId;
    private String version;

    /** 当前仅用于 Maven，未来可扩展 */
    private List<Dependency> dependencies;
}