# C Compiler for Windows using Java

A C compiler written in Java 21 targeting x86-64 assembly on Windows, following the architecture and stages in Nora Sandler's *Writing a C Compiler*.

## Build & Run

Build the executable JAR using Maven:

```powershell
mvn clean package
```

Run the compiler driver on a C source file:

```powershell
java -jar target\mycc.jar [--lex|--parse|--codegen|-S] path\(\to\program.\)c
```

## Project Structure

* `src/main/java/com/ccompiler/Main.java` — CLI entry point and GCC driver
* `src/main/java/com/ccompiler/lexer/` — Lexical analyzer (`TokenType`, `Token`, `Lexer`)
* `src/main/java/com/ccompiler/parser/` — C Abstract Syntax Tree and recursive-descent parser
* `src/main/java/com/ccompiler/codegen/` — x86-64 Assembly AST and code generation
* `src/main/java/com/ccompiler/emit/` — AT&T syntax assembly emitter

## Author & Credits

* **Author:** Christina Austin (`@cnaustin`)
* **Book & Compiler Architecture:** Based on [*Writing a C Compiler*](https://nostarch.com) by **Nora Sandler** (No Starch Press)
* **Test Suite:** Validated against Nora Sandler's [`writing-a-c-compiler-tests`](https://github.com)