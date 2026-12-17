package com.example.staticanalysisdetector;

import java.util.List;
import com.example.staticanalysisdetector.utils.BytecodeUtils;
import com.example.staticanalysisdetector.utils.AnalysisUtils;

public class CFGBuilder {
    public static CFG buildCFG(byte[] bytecode) throws Exception {
        // Step 1: Parse the bytecode and extract basic blocks
        List<BasicBlock> basicBlocks = BytecodeUtils.parseBytecode(bytecode);
        
        // Step 2: Construct the control-flow graph
        CFG cfg = new CFG();
        for (BasicBlock bb : basicBlocks) {
            cfg.addVertex(bb);
            // Connect the blocks based on the control flow
            for (int successor : bb.getSuccessors()) {
                cfg.addEdge(bb, basicBlocks.get(successor));
            }
        }
        return cfg;
    }
}