/*
 * File:        TokenType.java
 * Author:      Christina Austin
 * Date:        12/26/2026
 * Version:     1.0.0
 * Description: Enumerates all valid lexical token categories for Chapter 1 of
 *              Nora Sandler's "Writing a C Compiler".
 *
 * Revision History:
 * 12/26/2026 - 1.0.0 - Initial token types for Chapter 1 of Nora Sandler's
 *                      "Writing a C Compiler" (identifiers, integer constants,
 *                      keywords, parentheses, braces, and semicolons).
 */
package com.ccompiler.lexer;

/**
 * <summary>
 * Enumerates all valid lexical token categories recognized by the lexer.
 * </summary>
 */
public enum TokenType {
    IDENTIFIER,
    CONSTANT,
    INT,
    VOID,
    RETURN,
    OPEN_PAREN,
    CLOSE_PAREN,
    OPEN_BRACE,
    CLOSE_BRACE,
    SEMICOLON
}
