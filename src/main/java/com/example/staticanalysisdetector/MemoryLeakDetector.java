package com.example.staticanalysisdetector;

import java.util.List;
import com.example.staticanalysisdetector.utils.AnalysisUtils;

public class MemoryLeakDetector {
    public List<BasicBlock> detectMemoryLeak(CFG cfg) throws Exception {
        // TODO: Implement memory leak detection algorithm
        return AnalysisUtils.detectMemoryLeak(cfg);
    }
}