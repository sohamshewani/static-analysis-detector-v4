package com.example.staticanalysisdetector.config;

public class Config {
    private String javaBytecodePath;
    private String reportPath;

    public String getJavaBytecodePath() {
        return javaBytecodePath;
    }

    public void setJavaBytecodePath(String path) {
        this.javaBytecodePath = path;
    }

    public String getReportPath() {
        return reportPath;
    }

    public void setReportPath(String path) {
        this.reportPath = path;
    }
}