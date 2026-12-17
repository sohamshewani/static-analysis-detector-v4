package com.example.staticanalysisdetector;

import java.util.List;
import com.example.staticanalysisdetector.utils.ReportUtils;

public class ReportGenerator {
    public static void generateReport(List<BasicBlock> deadBlocks, List<BasicBlock> memoryLeakBlocks) {
        StringBuilder report = new StringBuilder();
        report.append("Dead Code:
");
        for (BasicBlock block : deadBlocks) {
            report.append(block.toString()).append("\n");
        }
        report.append("Memory Leaks:
");
        for (BasicBlock block : memoryLeakBlocks) {
            report.append(block.toString()).append("\n");
        }
        System.out.println(report.toString());
    }
}