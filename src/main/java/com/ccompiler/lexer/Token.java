/*
 * File:        Token.java
 * Author:      Christina Austin
 * Date:        12/26/2026
 * Version:     1.0.0
 * Description: Immutable record representing a single lexical token and its matched
 *              text for Chapter 1 of Nora Sandler's "Writing a C Compiler".
 *
 * Revision History:
 * 12/26/2026 - 1.0.0 - Initial Token record holding TokenType and lexeme string for
 *                      Chapter 1 of Nora Sandler's "Writing a C Compiler".
 */
package com.ccompiler.lexer;

/**
 * <summary>
 * Represents a single lexical token scanned from C source code.
 * </summary>
 * <param name="type">The lexical category of the token.</param>
 * <param name="lexeme">The exact substring matched in the source file.</param>
 */
public record Token(TokenType type, String lexeme) {
}
