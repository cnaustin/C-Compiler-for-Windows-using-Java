/*
 * File:        Main.java
 * Author:      Christina Austin
 * Date:        12/26/2026
 * Version:     1.0.0
 * Description: Entry point and CLI driver skeleton for the C Compiler for
 *              Windows using Java, based on Nora Sandler's "Writing a C Compiler".
 *
 * Revision History:
 * 12/26/2026 - 1.0.0 - Initial CLI driver skeleton with file header, XML docs,
 *                      and argument parsing for compiler stage flags.
 */
package com.ccompiler;

/**
 * <summary>
 * Entry point for the Java C compiler targeting x86-64 assembly.
 * </summary>
 */
public class Main {

    /**
     * <summary>
     * Parses compiler driver flags and prints the requested compilation stage and source file.
     * </summary>
     * <param name="args">Command-line arguments specifying optional stage flags and the input .c file.</param>
     */
    public static void main(String[] args) {
        // Ensure at least one argument (the source file) was provided
        if (args.length == 0) {
            System.err.println("Usage: mycc [--lex|--parse|--codegen|-S] <source-file.c>");
            System.exit(1);
        }

        String stage = "--full";
        String sourceFile = null;

        // Separate the optional stage flag from the input C source file path
        for (String arg : args)
            if (arg.startsWith("--") || arg.equals("-S"))
                stage = arg;
            else
                sourceFile = arg;

        // Abort if no .c source file path was supplied
        if (sourceFile == null) {
            System.err.println("Error: No input .c file specified.");
            System.exit(1);
        }

        // Report the parsed stage and target source file
        System.out.println("Stage: " + stage + " | Source: " + sourceFile);
    }
}
