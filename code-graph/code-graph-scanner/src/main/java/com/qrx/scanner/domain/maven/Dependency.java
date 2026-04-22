package com.qrx.scanner.domain.maven;

import lombok.Data;

/**
 * 依赖模型
 */
@Data
public class Dependency {

    private String groupId;
    private String artifactId;
    private String version;
    private String scope;
}