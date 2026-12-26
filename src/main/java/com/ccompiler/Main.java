package com.ccompiler;

/**
 * <summary> Entry point for the Java C compiler targeting x86-64 assembly.
 * </summary>
 */
public class Main {

    /**
     * <summary> Parses compiler driver flags and executes the requested compilation
     * stage. </summary> <param name="args">Command-line arguments passed by the
     * user or test runner.</param>
     */
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Usage: mycc [--lex|--parse|--codegen|-S] <source-file.c>");
            System.exit(1);
        }

        String stage = "--full";
        String sourceFile = null;

        for (String arg : args) {
            if (arg.startsWith("--") || arg.equals("-S"))
                stage = arg;
            else
                sourceFile = arg;
        }

        if (sourceFile == null) {
            System.err.println("Error: No input .c file specified.");
            System.exit(1);
        }

        System.out.println("Stage: " + stage + " | Source: " + sourceFile);
    }
}
