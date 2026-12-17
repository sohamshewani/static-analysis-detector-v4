package com.example.staticanalysisdetector;

import java.util.List;
import com.example.staticanalysisdetector.utils.AnalysisUtils;
import com.example.staticanalysisdetector.utils.ReportUtils;

public class Analyzer {
    private DeadCodeDetector deadCodeDetector;
    private MemoryLeakDetector memoryLeakDetector;

    public Analyzer() {
        this.deadCodeDetector = new DeadCodeDetector();
        this.memoryLeakDetector = new MemoryLeakDetector();
    }

    public void analyze(CFG cfg) throws Exception {
        // Step 1: Detect dead code
        List<BasicBlock> deadBlocks = deadCodeDetector.detectDeadCode(cfg);
        // Step 2: Detect potential memory leaks
        List<BasicBlock> memoryLeakBlocks = memoryLeakDetector.detectMemoryLeak(cfg);
        
        // Step 3: Generate report
        ReportUtils.generateReport(deadBlocks, memoryLeakBlocks);
    }
}