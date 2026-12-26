/*
 * File:        Main.java
 * Author:      Christina Austin
 * Date:        12/26/2026
 * Version:     1.2.0
 * Description: Entry point and compiler driver for the C Compiler for Windows
 *              using Java, based on Nora Sandler's "Writing a C Compiler".
 *
 * Revision History:
 * 12/26/2026 - 1.0.0 - Initial CLI driver skeleton with file header, XML docs,
 *                      and argument parsing for compiler stage flags.
 * 12/26/2026 - 1.1.0 - Added GCC preprocessing (gcc -E -P) via ProcessBuilder
 *                      and wired Lexer execution for the --lex stage flag.
 * 12/26/2026 - 1.2.0 - Wired recursive-descent Parser execution for the --parse
 *                      stage flag.
 */
package com.ccompiler;

import com.ccompiler.lexer.Lexer;
import com.ccompiler.lexer.Token;
import com.ccompiler.parser.Ast.Program;
import com.ccompiler.parser.Parser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 * <summary>
 * Entry point and compiler driver for the Java C compiler.
 * </summary>
 */
public class Main {

    /**
     * <summary>
     * Parses command-line arguments, runs GCC preprocessing, and executes the
     * requested compilation stage.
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
        String sourceArg = null;

        // Separate the optional stage flag from the input C source file path
        for (String arg : args)
            if (arg.startsWith("--") || arg.equals("-S"))
                stage = arg;
            else
                sourceArg = arg;

        // Abort if no .c source file path was supplied
        if (sourceArg == null) {
            System.err.println("Error: No input .c file specified.");
            System.exit(1);
        }

        Path sourcePath = Path.of(sourceArg);

        // Strip the .c file extension from the end of sourceArg to derive output filenames 
        String baseName = sourceArg.replaceFirst("\\.c$", "");

        // .i is the standard file extension for preprocessed C source code
        Path preprocessedPath = Path.of(baseName + ".i");

        try {
            // Run GCC preprocessor to strip comments and expand directives
            runCommand(List.of("gcc", "-E", "-P", sourcePath.toString(), "-o", preprocessedPath.toString()));
            String sourceText = Files.readString(preprocessedPath);

            // Lexical analysis: convert preprocessed source text into tokens
            Lexer lexer = new Lexer();
            List<Token> tokens = lexer.tokenize(sourceText);

            if (stage.equals("--lex")) {
                for (Token token : tokens)
                    System.out.println(token);
                return;
            }

            // Parsing: build the C Abstract Syntax Tree (AST) from tokens
            Parser parser = new Parser(tokens);
            Program ast = parser.parseProgram();

            if (stage.equals("--parse")) {
                System.out.println(ast);
                return;
            }

            // Placeholder message for subsequent stages not yet implemented
            System.out.println("Parsing succeeded (" + ast + "). Next stage: " + stage);

        } 
        catch (Exception e) {
            System.err.println(e.getMessage());
            System.exit(1);
        } 
        finally {
            // Always remove the temporary .i file even if compilation fails
            try {
                Files.deleteIfExists(preprocessedPath);
            } 
            catch (IOException ignored) {
            }
        }
    }

    /**
     * <summary>
     * Launches an external operating system program (such as gcc), routes its terminal output 
     * directly to the console, waits for it to finish, and throws an error if it fails.
     * </summary>
     * <param name="command">List containing the executable and its arguments.</param>
     * <throws>IOException if the process cannot be started.</throws>
     * <throws>InterruptedException if the current thread is interrupted while waiting.</throws>
     */
    private static void runCommand(List<String> command) throws IOException, InterruptedException {
        ProcessBuilder pb = new ProcessBuilder(command);

        // Connect the child process's standard I/O and error streams to the Java program's console.
        pb.inheritIO();

        // Spawn the OS process (gcc.exe) and return a handle to monitor it.
        Process process = pb.start();

        // Pause the Java compiler until gcc finishes writing *.i (or *.exe).
        int exitCode = process.waitFor();
        
        if (exitCode != 0)
            throw new RuntimeException("Command failed (" + exitCode + "): " + String.join(" ", command));
    }
}
