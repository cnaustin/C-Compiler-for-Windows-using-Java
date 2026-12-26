/*
 * File:        CodeEmitter.java
 * Author:      Christina Austin
 * Date:        12/26/2026
 * Version:     1.0.0
 * Description: Formats an x86-64 Assembly AST into AT&T syntax assembly source
 *              text (.s), following Chapter 1 of Nora Sandler's
 *              "Writing a C Compiler".
 *
 * Revision History:
 * 12/26/2026 - 1.0.0 - Initial AT&T assembly emitter supporting .globl, movl, ret,
 *                      and OS-aware stack section directives for Chapter 1 of
 *                      Nora Sandler's "Writing a C Compiler".
 */
package com.ccompiler.emit;

import com.ccompiler.codegen.AsmAst.*;

/**
 * <summary>
 * Emits AT&amp;T syntax x86-64 assembly text from an Assembly AST.
 * </summary>
 */
public class CodeEmitter {

    /**
     * <summary>
     * Formats an Assembly AST into a complete .s assembly source string.
     * </summary>
     * <param name="program">The root Assembly AST node to emit.</param>
     * <returns>Formatted AT&amp;T assembly source text.</returns>
     */
    public String emit(AsmProgram program) {
        AsmFunction fn = program.functionDefinition();
        StringBuilder sb = new StringBuilder();

        // Export the function symbol so the linker can resolve main
        sb.append("    .globl ").append(fn.name()).append("\n");
        sb.append(fn.name()).append(":\n");

        // Emit each instruction indented by four spaces
        for (Instruction inst : fn.instructions())
            sb.append(emitInstruction(inst)).append("\n");

        // Emit the non-executable stack note on ELF/Linux systems only
        if (!isWindows())
            sb.append("    .section .note.GNU-stack,\"\",@progbits\n");

        return sb.toString();
    }

    /**
     * <summary>
     * Formats a single x86-64 instruction into AT&amp;T assembly syntax.
     * </summary>
     * <param name="inst">The instruction node to format.</param>
     * <returns>The formatted instruction line.</returns>
     */
    private String emitInstruction(Instruction inst) {
        return switch (inst) {
            case Mov(Operand src, Operand dst) ->
                "    movl " + emitOperand(src) + ", " + emitOperand(dst);
            case Ret() ->
                "    ret";
        };
    }

    /**
     * <summary>
     * Formats a single x86-64 operand into AT&amp;T assembly syntax.
     * </summary>
     * <param name="op">The operand node to format.</param>
     * <returns>The formatted operand string (e.g., "$2" or "%eax").</returns>
     */
    private String emitOperand(Operand op) {
        return switch (op) {
            case Imm(int value) -> "$" + value;
            case Register() -> "%eax";
        };
    }

    /**
     * <summary>
     * Determines whether the compiler is currently running on Windows.
     * </summary>
     * <returns>True if the host operating system is Windows; otherwise, false.</returns>
     */
    private boolean isWindows() {
        return System.getProperty("os.name", "").toLowerCase().contains("win");
    }
}
