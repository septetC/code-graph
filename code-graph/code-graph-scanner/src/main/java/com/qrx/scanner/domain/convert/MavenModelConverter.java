package com.qrx.scanner.domain.convert;

import com.qrx.scanner.domain.maven.ArchitectureProject;
import com.qrx.scanner.domain.maven.Dependency;
import org.apache.maven.model.Model;

import java.util.stream.Collectors;

/**
 * Maven Model 转换器
 */
public class MavenModelConverter {

    public ArchitectureProject convert(Model model) {
        ArchitectureProject project = new ArchitectureProject();
        project.setGroupId(model.getGroupId());
        project.setArtifactId(model.getArtifactId());
        project.setVersion(model.getVersion());

        project.setDependencies(
                model.getDependencies()
                        .stream()
                        .map(this::toDependency)
                        .collect(Collectors.toList())
        );

        return project;
    }

    private Dependency toDependency(org.apache.maven.model.Dependency d) {
        Dependency dep = new Dependency();
        dep.setGroupId(d.getGroupId());
        dep.setArtifactId(d.getArtifactId());
        dep.setVersion(d.getVersion());
        dep.setScope(d.getScope());
        return dep;
    }
}