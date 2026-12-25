package io.github.muharremkonca.analyzer.parser;

import io.github.muharremkonca.analyzer.model.ProjectAnalysis;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

class JavaSourceAnalyzerTest {

    @TempDir
    Path tempDir;

    @Test
    void discoversJavaFilesAndExtractsTopLevelTypes() throws IOException {
        Path packageDir = Files.createDirectories(tempDir.resolve("sample"));
        Files.writeString(packageDir.resolve("Order.java"), """
                package sample;

                import java.util.List;

                public class Order {
                    public String id() { return "1"; }
                }

                record OrderLine(String sku, int quantity) {}
                """);

        Files.writeString(packageDir.resolve("Status.java"), """
                package sample;

                public enum Status { NEW, COMPLETE }
                """);

        ProjectAnalysis result = new JavaSourceAnalyzer().analyze(tempDir);

        assertEquals(2, result.sourceFileCount());
        assertEquals(3, result.parsedTypeCount());
        assertTrue(result.types().stream().anyMatch(type ->
                type.name().equals("Order") && type.kind().equals("class")));
        assertTrue(result.types().stream().anyMatch(type ->
                type.name().equals("OrderLine") && type.kind().equals("record")));
        assertTrue(result.types().stream().anyMatch(type ->
                type.name().equals("Status") && type.kind().equals("enum")));

        var order = result.types().stream()
                .filter(type -> type.name().equals("Order"))
                .findFirst()
                .orElseThrow();
        assertEquals("sample", order.packageName());
        assertEquals("sample/Order.java", order.filePath());
        assertTrue(order.imports().contains("java.util.List"));
        assertEquals(1, order.methods().size());
    }

    @Test
    void returnsEmptyAnalysisForDirectoryWithoutJavaFiles() throws IOException {
        ProjectAnalysis result = new JavaSourceAnalyzer().analyze(tempDir);

        assertEquals(0, result.sourceFileCount());
        assertEquals(0, result.parsedTypeCount());
        assertTrue(result.types().isEmpty());
    }

    @Test
    void rejectsNonDirectorySourceRoot() {
        Path missing = tempDir.resolve("missing");

        assertThrows(IllegalArgumentException.class,
                () -> new JavaSourceAnalyzer().analyze(missing));
    }
}
