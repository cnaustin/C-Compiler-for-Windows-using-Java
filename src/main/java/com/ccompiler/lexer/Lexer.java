/*
 * File:        Lexer.java
 * Author:      Christina Austin
 * Date:        12/26/2026
 * Version:     1.0.0
 * Description: Lexical analyzer (scanner) that converts preprocessed C source text
 *              into an ordered list of Token records, following Chapter 1 of
 *              Nora Sandler's "Writing a C Compiler".
 *
 * Lexical Rule Examples (RULES):
 *   - IDENTIFIER (^[a-zA-Z_]\w*\b):
 *       Matches:  "main", "_count", "var1" (promoted to INT/VOID/RETURN if keyword)
 *       Rejects:  "1abc" (cannot start with a digit)
 *   - CONSTANT (^[0-9]+\b):
 *       Matches:  "0", "2", "42"
 *       Rejects:  "123abc" (\b prevents splitting into CONSTANT "123" + IDENTIFIER "abc")
 *   - Punctuation (^\\(, ^\\), ^\\{, ^\\}, ^;):
 *       Matches:  "(", ")", "{", "}", ";"
 *       Rejects:  "@", "$", "#" (throws RuntimeException on unrecognized characters)
 *
 * Revision History:
 * 12/26/2026 - 1.0.0 - Initial regex-based lexer supporting keywords, identifiers,
 *                      integer constants, and punctuation for Chapter 1 of
 *                      Nora Sandler's "Writing a C Compiler".
 */
package com.ccompiler.lexer;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * <summary>
 * Converts preprocessed C source text into a sequence of lexical tokens.
 * </summary>
 */
public class Lexer {

    /**
     * <summary>
     * Pairs a token category with its anchored regular expression pattern.
     * </summary>
     * <param name="type">The token category produced when the pattern matches.</param>
     * <param name="pattern">Anchored regex pattern matching the start of remaining input.</param>
     */
    private record Rule(TokenType type, Pattern pattern) {
    }

    // Ordered lexical rules using word boundaries (\b) so invalid tokens like "123abc" fail cleanly
    private static final List<Rule> RULES = List.of(
        new Rule(TokenType.IDENTIFIER, Pattern.compile("^[a-zA-Z_]\\w*\\b")),
        new Rule(TokenType.CONSTANT, Pattern.compile("^[0-9]+\\b")),
        new Rule(TokenType.OPEN_PAREN, Pattern.compile("^\\(")),
        new Rule(TokenType.CLOSE_PAREN, Pattern.compile("^\\)")),
        new Rule(TokenType.OPEN_BRACE, Pattern.compile("^\\{")),
        new Rule(TokenType.CLOSE_BRACE, Pattern.compile("^\\}")),
        new Rule(TokenType.SEMICOLON, Pattern.compile("^;"))
    );

    /**
     * <summary>
     * Scans the entire preprocessed C source string and returns all tokens.
     * </summary>
     * <param name="input">Preprocessed C source code.</param>
     * <returns>Ordered list of scanned tokens.</returns>
     */
    public List<Token> tokenize(String input) {
        List<Token> tokens = new ArrayList<>();
        int pos = 0;

        while (pos < input.length()) {
            // Skip any whitespace characters between tokens
            if (Character.isWhitespace(input.charAt(pos))) {
                pos++;
                continue;
            }

            String remaining = input.substring(pos);
            Token matchedToken = null;

            // Test each lexical rule against the current position in the input
            for (Rule rule : RULES) {
                Matcher matcher = rule.pattern().matcher(remaining);
                if (matcher.find()) {
                    String lexeme = matcher.group();
                    TokenType type = resolveKeyword(rule.type(), lexeme);
                    matchedToken = new Token(type, lexeme);
                    pos += lexeme.length();
                    break;
                }
            }

            // Abort compilation if no valid token matches the current character sequence
            if (matchedToken == null)
                throw new RuntimeException("Lexical error near: " + remaining.substring(0, Math.min(20, remaining.length())));

            tokens.add(matchedToken);
        }

        return tokens;
    }

    /**
     * <summary>
     * Distinguishes reserved C keywords (int, void, return) from general identifiers.
     * </summary>
     * <param name="defaultType">The matched rule token type.</param>
     * <param name="lexeme">The matched text.</param>
     * <returns>The specific keyword token type or the original token type.</returns>
     */
    private TokenType resolveKeyword(TokenType defaultType, String lexeme) {
        if (defaultType != TokenType.IDENTIFIER)
            return defaultType;

        return switch (lexeme) {
            case "int" -> TokenType.INT;
            case "void" -> TokenType.VOID;
            case "return" -> TokenType.RETURN;
            default -> TokenType.IDENTIFIER;
        };
    }
}
