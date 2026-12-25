package io.github.muharremkonca.analyzer.parser;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParseResult;
import com.github.javaparser.ParserConfiguration;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.BodyDeclaration;
import com.github.javaparser.ast.body.TypeDeclaration;
import io.github.muharremkonca.analyzer.model.ProjectAnalysis;
import io.github.muharremkonca.analyzer.model.TypeInfo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public final class JavaSourceAnalyzer {

    private final JavaParser parser;

    public JavaSourceAnalyzer() {
        ParserConfiguration configuration = new ParserConfiguration()
                .setLanguageLevel(ParserConfiguration.LanguageLevel.BLEEDING_EDGE);
        this.parser = new JavaParser(configuration);
    }

    public ProjectAnalysis analyze(Path sourceRoot) throws IOException {
        Path root = sourceRoot.toAbsolutePath().normalize();
        if (!Files.isDirectory(root)) {
            throw new IllegalArgumentException("Source root is not a directory: " + root);
        }

        List<Path> javaFiles;
        try (Stream<Path> paths = Files.walk(root)) {
            javaFiles = paths.filter(Files::isRegularFile)
                    .filter(path -> path.toString().endsWith(".java"))
                    .sorted(Comparator.comparing(Path::toString))
                    .toList();
        }

        List<TypeInfo> types = new ArrayList<>();
        for (Path javaFile : javaFiles) {
            ParseResult<CompilationUnit> result = parser.parse(javaFile);
            CompilationUnit unit = result.getResult().orElseThrow(() ->
                    new IOException("Unable to parse " + javaFile + ": " + result.getProblems()));

            String packageName = unit.getPackageDeclaration()
                    .map(declaration -> declaration.getNameAsString())
                    .orElse("");

            List<String> imports = unit.getImports().stream()
                    .map(importDeclaration -> importDeclaration.getNameAsString()
                            + (importDeclaration.isAsterisk() ? ".*" : ""))
                    .sorted()
                    .toList();

            for (TypeDeclaration<?> declaration : unit.getTypes()) {
                types.add(toTypeInfo(declaration, packageName, root, javaFile, imports));
            }
        }

        return new ProjectAnalysis(root.toString(), javaFiles.size(), types.size(), types);
    }

    private TypeInfo toTypeInfo(
            TypeDeclaration<?> declaration,
            String packageName,
            Path root,
            Path javaFile,
            List<String> imports
    ) {
        String kind = switch (declaration.getKind()) {
            case CLASS -> "class";
            case INTERFACE -> "interface";
            case ENUM -> "enum";
            case ANNOTATION_DECLARATION -> "annotation";
            case RECORD -> "record";
        };

        List<String> methods = declaration.getMembers().stream()
                .filter(BodyDeclaration::isMethodDeclaration)
                .map(member -> member.asMethodDeclaration().getDeclarationAsString(false, false, false))
                .sorted()
                .toList();

        int line = declaration.getBegin().map(position -> position.line).orElse(0);
        return new TypeInfo(
                declaration.getNameAsString(),
                kind,
                packageName,
                root.relativize(javaFile).toString().replace('\\', '/'),
                line,
                imports,
                methods
        );
    }
}
