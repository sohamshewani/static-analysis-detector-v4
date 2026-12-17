package com.example.staticanalysisdetector.utils;

import java.util.List;
import com.example.staticanalysisdetector.utils.AnalysisUtils;

public class BytecodeUtils {
    public static List<BasicBlock> parseBytecode(byte[] bytecode) throws Exception {
        // TODO: Implement bytecode parsing logic
        return AnalysisUtils.parseBytecode(bytecode);
    }
}