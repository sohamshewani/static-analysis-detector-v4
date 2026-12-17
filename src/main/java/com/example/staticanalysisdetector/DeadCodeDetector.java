package com.example.staticanalysisdetector;

import java.util.List;
import com.example.staticanalysisdetector.utils.AnalysisUtils;

public class DeadCodeDetector {
    public List<BasicBlock> detectDeadCode(CFG cfg) throws Exception {
        // TODO: Implement dead code detection algorithm
        return AnalysisUtils.detectDeadCode(cfg);
    }
}