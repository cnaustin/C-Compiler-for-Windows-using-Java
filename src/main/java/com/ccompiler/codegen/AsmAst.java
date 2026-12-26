/*
 * File:        AsmAst.java
 * Author:      Christina Austin
 * Date:        12/26/2026
 * Version:     1.0.0
 * Description: Defines immutable x86-64 Assembly Abstract Syntax Tree node types
 *              for Chapter 1 of Nora Sandler's "Writing a C Compiler".
 *
 * Revision History:
 * 12/26/2026 - 1.0.0 - Initial Assembly AST definitions (AsmProgram, AsmFunction,
 *                      Instruction, Mov, Ret, Operand, Imm, and Register) for
 *                      Chapter 1 of Nora Sandler's "Writing a C Compiler".
 */
package com.ccompiler.codegen;

import java.util.List;

/**
 * <summary>
 * Container class grouping all x86-64 Assembly AST node definitions.
 * </summary>
 */
public final class AsmAst {

    private AsmAst() {
    }

    /**
     * <summary>
     * Top-level assembly program containing a single compiled function.
     * </summary>
     * <param name="functionDefinition">The compiled assembly function.</param>
     */
    public record AsmProgram(AsmFunction functionDefinition) {
    }

    /**
     * <summary>
     * Represents an x86-64 assembly function label and its instruction sequence.
     * </summary>
     * <param name="name">The exported symbol name of the function (e.g., "main").</param>
     * <param name="instructions">Ordered list of x86-64 assembly instructions.</param>
     */
    public record AsmFunction(String name, List<Instruction> instructions) {
    }

    /**
     * <summary>
     * Sealed hierarchy representing all supported x86-64 instructions.
     * </summary>
     */
    public sealed interface Instruction permits Mov, Ret {
    }

    /**
     * <summary>
     * Move instruction copying a value from a source operand to a destination operand.
     * </summary>
     * <param name="src">The source operand.</param>
     * <param name="dst">The destination operand.</param>
     */
    public record Mov(Operand src, Operand dst) implements Instruction {
    }

    /**
     * <summary>
     * Return instruction transferring control back to the caller.
     * </summary>
     */
    public record Ret() implements Instruction {
    }

    /**
     * <summary>
     * Sealed hierarchy representing x86-64 instruction operands.
     * </summary>
     */
    public sealed interface Operand permits Imm, Register {
    }

    /**
     * <summary>
     * Immediate integer constant operand.
     * </summary>
     * <param name="value">The 32-bit integer literal value.</param>
     */
    public record Imm(int value) implements Operand {
    }

    /**
     * <summary>
     * Hardware return register operand (%eax).
     * </summary>
     */
    public record Register() implements Operand {
    }
}
