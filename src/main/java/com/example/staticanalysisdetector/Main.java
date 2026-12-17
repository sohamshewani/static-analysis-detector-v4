package com.example.staticanalysisdetector;

import com.example.staticanalysisdetector.Analyzer;
import com.example.staticanalysisdetector.config.Config;

public class Main {
    public static void main(String[] args) {
        Analyzer analyzer = new Analyzer();
        Config config = Config.getInstance();
        String sourceCodePath = "path/to/sourcecode.java";
        analyzer.analyze(sourceCodePath, config);
    }
}