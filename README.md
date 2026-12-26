# C Compiler for Windows using Java

A C compiler written in Java 21 targeting x86-64 assembly on Windows, following the architecture and stages in Nora Sandler's *Writing a C Compiler*.

## Build & Run

Build the executable JAR using Maven:

```powershell
mvn clean package
```

Run the compiler driver on a C source file:

```powershell
java -jar target\mycc.jar [--lex|--parse|--tacky|--codegen|-S] path\(\to\program.\)c
```

## Project Structure

* `src/main/java/com/ccompiler/Main.java` — CLI entry point and GCC driver
* `src/main/java/com/ccompiler/lexer/` — Lexical analyzer (`TokenType`, `Token`, `Lexer`)
* `src/main/java/com/ccompiler/parser/` — C Abstract Syntax Tree and recursive-descent parser
* `src/main/java/com/ccompiler/tacky/` — Three-Address Code (TACKY) Intermediate Representation
* `src/main/java/com/ccompiler/codegen/` — x86-64 Assembly AST, pseudo-register replacement, and instruction fixup
* `src/main/java/com/ccompiler/emit/` — AT&T syntax assembly emitter

## Development Roadmap & Progress

### Chapter 1: A Minimal Compiler (`int main(void) { return 2; }`)
* [x] **Project & CLI Driver Setup:** Maven build configuration (`pom.xml`) and command-line flag parsing (`--lex`, `--parse`, `--codegen`, `-S`).
* [x] **Preprocessor Integration:** Invoke `gcc -E -P` via `ProcessBuilder` to strip comments and directives into a temporary `.i` file.
* [x] **Lexer (`com.ccompiler.lexer`):** Scan preprocessed C source text into `Token` records (`TokenType` + lexeme) using anchored regex rules with word boundaries (`\b`), rejecting invalid tokens.
* [x] **Parser (`com.ccompiler.parser`):** Recursive-descent parser building a C Abstract Syntax Tree (`Program` → `Function` → `Return` → `Constant`).
* [x] **Code Generation (`com.ccompiler.codegen`):** Lower the C AST into an x86-64 Assembly AST (`Mov`, `Ret`, `Imm`, `Register`).
* [x] **Code Emission & Linking (`com.ccompiler.emit`):** Emit AT&T syntax assembly (`.s`) and invoke `gcc` to produce a Windows executable (`.exe`).

### Chapter 2: Unary Operators (`~`, `-`) & TACKY IR (`return ~(-2);`)
* [ ] **Lexer Updates (`com.ccompiler.lexer`):** Recognize bitwise complement (`~`), negation (`-`), and decrement (`--` to reject invalid syntax cleanly).
* [ ] **Parser Updates (`com.ccompiler.parser`):** Support parenthesized expressions and nested unary expressions (`Unary(UnaryOperator, Exp)`).
* [ ] **TACKY IR (`com.ccompiler.tacky`):** Lower nested C AST expressions into flat Three-Address Code instructions using temporary variables (`--tacky`).
* [ ] **Assembly Generation & Stack Allocation (`com.ccompiler.codegen`):** Lower TACKY to Assembly AST with `Pseudo` registers, replace pseudo-registers with `-4(%rbp)` stack offsets, fix invalid memory-to-memory `movl` instructions, and emit `AllocateStack`.
* [ ] **Code Emission Updates (`com.ccompiler.emit`):** Emit function prologue/epilogue (`pushq %rbp`, `movq %rsp, %rbp`, `subq`, `movq %rbp, %rsp`, `popq %rbp`), `negl`, `notl`, and stack operands.

## Author & Credits

* **Author:** Christina Austin (`@cnaustin`)
* **Book & Compiler Architecture:** Based on [*Writing a C Compiler*](https://nostarch.com) by **Nora Sandler** (No Starch Press)
* **Test Suite:** Designed for validation against Nora Sandler's [`writing-a-c-compiler-tests`](https://github.com)