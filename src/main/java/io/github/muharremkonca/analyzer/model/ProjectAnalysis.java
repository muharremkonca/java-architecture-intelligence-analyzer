package io.github.muharremkonca.analyzer.model;

import java.util.List;

public record ProjectAnalysis(
        String sourceRoot,
        int sourceFileCount,
        int parsedTypeCount,
        List<TypeInfo> types
) {
    public ProjectAnalysis {
        types = List.copyOf(types);
    }
}
