/*
 * File:        CodeGen.java
 * Author:      Christina Austin
 * Date:        12/26/2026
 * Version:     1.0.0
 * Description: Lowers a parsed C Abstract Syntax Tree (AST) into an x86-64
 *              Assembly AST, following Chapter 1 of Nora Sandler's
 *              "Writing a C Compiler".
 *
 * Revision History:
 * 12/26/2026 - 1.0.0 - Initial C-to-Assembly AST lowering for functions and return
 *                      statements for Chapter 1 of Nora Sandler's
 *                      "Writing a C Compiler".
 */
package com.ccompiler.codegen;

import com.ccompiler.codegen.AsmAst.*;
import com.ccompiler.parser.Ast.*;

import java.util.List;

/**
 * <summary>
 * Translates a C Abstract Syntax Tree into an x86-64 Assembly AST.
 * </summary>
 */
public class CodeGen {

    /**
     * <summary>
     * Generates an Assembly AST from a parsed C Program.
     * </summary>
     * <param name="program">The root C Program AST node.</param>
     * <returns>The root AsmProgram AST node.</returns>
     */
    public AsmProgram generate(Program program) {
        Function fn = program.functionDefinition();
        List<Instruction> instructions = generateStatement(fn.body());
        return new AsmProgram(new AsmFunction(fn.name(), instructions));
    }

    /**
     * <summary>
     * Lowers a single C statement into its corresponding x86-64 instruction list.
     * </summary>
     * <param name="stmt">The C statement AST node to lower.</param>
     * <returns>Ordered list of assembly instructions.</returns>
     */
    private List<Instruction> generateStatement(Statement stmt) {
        return switch (stmt) {
            case Return(Constant(int val)) -> List.of(
                new Mov(new Imm(val), new Register()),
                new Ret()
            );
        };
    }
}
