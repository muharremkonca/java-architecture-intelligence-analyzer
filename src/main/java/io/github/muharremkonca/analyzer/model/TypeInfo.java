package io.github.muharremkonca.analyzer.model;

import java.util.List;

public record TypeInfo(
        String name,
        String kind,
        String packageName,
        String filePath,
        int line,
        List<String> imports,
        List<String> methods
) {
    public TypeInfo {
        imports = List.copyOf(imports);
        methods = List.copyOf(methods);
    }
}
