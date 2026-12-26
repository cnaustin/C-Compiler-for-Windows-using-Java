/*
 * File:        Ast.java
 * Author:      Christina Austin
 * Date:        12/26/2026
 * Version:     1.0.0
 * Description: Defines immutable C Abstract Syntax Tree (AST) node types for
 *              Chapter 1 of Nora Sandler's "Writing a C Compiler".
 *
 * Revision History:
 * 12/26/2026 - 1.0.0 - Initial C AST definitions (Program, Function, Statement,
 *                      Return, Exp, and Constant) for Chapter 1 of Nora Sandler's
 *                      "Writing a C Compiler".
 */
package com.ccompiler.parser;

/**
 * <summary>
 * Container class grouping all C Abstract Syntax Tree (AST) node definitions.
 * </summary>
 */
public final class Ast {

    private Ast() {
    }

    /**
     * <summary>
     * Top-level translation unit containing a single function definition.
     * </summary>
     * <param name="functionDefinition">The parsed C function definition.</param>
     */
    public record Program(Function functionDefinition) {
    }

    /**
     * <summary>
     * Represents a C function definition with a name and single body statement.
     * </summary>
     * <param name="name">The identifier name of the function (e.g., "main").</param>
     * <param name="body">The statement forming the body of the function.</param>
     */
    public record Function(String name, Statement body) {
    }

    /**
     * <summary>
     * Sealed hierarchy representing all valid C statements.
     * </summary>
     */
    public sealed interface Statement permits Return {
    }

    /**
     * <summary>
     * Return statement that evaluates an expression and returns its value.
     * </summary>
     * <param name="expression">The expression whose value is returned.</param>
     */
    public record Return(Exp expression) implements Statement {
    }

    /**
     * <summary>
     * Sealed hierarchy representing all valid C expressions.
     * </summary>
     */
    public sealed interface Exp permits Constant {
    }

    /**
     * <summary>
     * Integer literal constant expression.
     * </summary>
     * <param name="value">The parsed 32-bit integer value.</param>
     */
    public record Constant(int value) implements Exp {
    }
}
