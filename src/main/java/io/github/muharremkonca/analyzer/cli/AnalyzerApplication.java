package io.github.muharremkonca.analyzer.cli;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import io.github.muharremkonca.analyzer.parser.JavaSourceAnalyzer;

import java.nio.file.Path;

public final class AnalyzerApplication {

    private AnalyzerApplication() {
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 1) {
            System.err.println("Usage: java ... AnalyzerApplication <java-source-directory>");
            System.exit(2);
        }

        var analysis = new JavaSourceAnalyzer().analyze(Path.of(args[0]));
        ObjectMapper mapper = new ObjectMapper().enable(SerializationFeature.INDENT_OUTPUT);
        mapper.writeValue(System.out, analysis);
    }
}
