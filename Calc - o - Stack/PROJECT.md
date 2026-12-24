# CS 2400 — Project 2: Calc-o-Stack

Before submitting, return to [README.md](README.md) and complete every required section. `README.md` is the only project-documentation file your group submits.

## Assignment and group setup

This is a Classroom 50 group project. Each group receives one shared private GitHub repository and normally receives one shared project score.

- The normal group size is **2**. A group of **3** requires prior instructor approval.
- Project 1 groups are intended to be copied into this assignment by the instructor. The copy creates a new Project 2 GitHub Team and repository with the same members; it does not reuse the Project 1 repository.
- Every member must open the Project 2 Classroom 50 link in Canvas while signed in to the GitHub account registered for this course.
- Confirm that Classroom 50 shows the expected copied group and that every member can open the same Project 2 repository before beginning work.
- If your group is missing or wrong, stop and contact the instructor. Do not create a replacement repository or move the work to a personal repository.

Put the exact Project 2 Classroom 50 group display name and every member's identity in `README.md`. Classroom 50/GitHub Team membership is the official group record; commits or names in the README do not add someone to the group.

## Purpose

Use a stack to:

1. convert an infix expression to postfix notation; and
2. evaluate a postfix expression.

This project uses integer arithmetic. Expressions use single lowercase-letter operands so the focus remains on the stack algorithms.

### Required textbook reading

Chapter 5 of Frank M. Carrano and Timothy M. Henry, *Data Structures and Abstractions with Java*, 5th edition (ISBN 978-0-13-483169-5), presents algebraic-expression problems that can be solved with stacks. Before designing or coding either method, **read and study pages 164–170** to learn:

- the process of using a stack in “A Problem Solved: Transforming an Infix Expression to a Postfix Expression” on pages 164–168; and
- the process of using a stack in “A Problem Solved: Evaluating Postfix Expressions” on pages 168–170.

These sections present the algorithms that you are expected to understand and adapt to the exact project requirements below. This document does not reproduce their steps. In particular, follow this project's explicit requirement that `^` is right-associative.

## What to edit

| Path | What your group should do |
|---|---|
| `src/main/java/Calculator.java` | Implement the two required methods. You may add private helpers. |
| `src/test/java/CalculatorTest.java` | Write at least 5 meaningful JUnit tests covering both methods. |
| `README.md` | Complete the group record, contribution log, manual traces, stack choices, Big-O analysis, test summary, and AI/external-tools report. |

You may add your own helper classes under `src/main/java/`, your own tests under `src/test/java/`, and your own test data under `src/test/resources/`.

### Instructor-supplied reference files

The following are supplied for the assignment and local testing:

- `PROJECT.md`
- `pom.xml` and the Maven Wrapper files
- `scripts/**`
- `src/main/java/StackInterface.java`
- `src/main/java/LinkedStack.java`
- `src/main/java/ResizableArrayStack.java`
- `src/test/java/PublicCalculatorTest.java`
- `src/test/java/ExpressionCaseFile.java`
- `src/test/resources/public_cases.json`

Grading uses instructor-controlled copies of these files. Changing your local copies can make your local results differ from official grading, so restore the starter versions before relying on local test results. Passing modified local tests does not mean the submission will pass the instructor tests.

## Required API

Implement this API in `Calculator.java`:

```java
public class Calculator {
    public static String convertToPostfix(String infix)
    public static String evaluatePostfix(String postfix)
}
```

Use the provided `StackInterface` and a provided stack implementation for the stack work in each algorithm:

- For `convertToPostfix`, use either `LinkedStack` or `ResizableArrayStack`.
- For `evaluatePostfix`, independently use either `LinkedStack` or `ResizableArrayStack`.
- You may use the same implementation for both methods or a different implementation for each method.

The two implementations provide the same stack operations through `StackInterface`. This project evaluates how you use stacks for conversion and evaluation, not which supplied representation you choose. You do not need to justify the choices, but record in `README.md` which implementation each method uses. The quality review considers whether the implementation reasonably follows the purpose of the assignment.

### `convertToPostfix(String infix)`

Implement the textbook's `convertToPostfix` algorithm from Segment 5.16 (pages 164–168), adapted to the exact requirements below, to convert a valid infix expression to postfix notation.

- Support operators `+`, `-`, `*`, `/`, and `^`.
- Support parentheses.
- Treat `^` as exponentiation with higher precedence than `*` and `/`.
- Treat `^` as **right-associative**. (See below for an example.)
- Treat `*` and `/` as left-associative.
- Treat `+` and `-` as left-associative.
- Support single lowercase-letter operands `a` through `z`.
- Ignore whitespace in the input.
- Return a `String`. The result may include or omit whitespace; official tests normalize whitespace before comparison.
- You may assume **graded expressions are valid**. Additional malformed-input validation is optional.

`^` is **right-associative**: For example, `a^b^c` means `a^(b^c)`, so its postfix form is `abc^^`, not `ab^c^`.

A common infix-to-postfix algorithm pops while the incoming operator has lower **or equal** precedence. That is correct for the left-associative operators here, but not for two consecutive `^` operators. When an incoming `^` meets a `^` on the operator stack, do not pop solely because their precedence is equal.

### `evaluatePostfix(String postfix)`

Implement the textbook's `evaluatePostfix` algorithm from Segment 5.18 (pages 168–170), adapted to the exact requirements below, to evaluate a valid postfix expression and return the final integer as a `String`.

- Support the same five operators.
- Map operands as follows: `a = 2`, `b = 3`, `c = 4`, `d = 5`, and `e = 6`.
- Ignore whitespace in the input.
- Use Java integer arithmetic, including integer division.
- Use integer exponentiation.
- You may assume **graded expressions are valid**. Additional malformed-input validation is optional.

## Manual algorithm traces

Complete both trace tables in `README.md`.

1. Trace the conversion of `a+b-c*d/e^(a^b*c/d-e+a)/b` from infix to postfix. Model the trace after Figure 5-9 on page 168: show the current token, operator stack, and output after each meaningful step.
2. Trace the evaluation of `ac*a/ed-aa+*ea/-^ba**aa+/e/` using `a=2`, `b=3`, `c=4`, `d=5`, and `e=6`. Model the trace after Figure 5-11 on page 169: show the current token, value stack, and result or action after each meaningful step.

The completed tables should demonstrate the algorithm, not merely state the final answers.

## Student-designed tests

Write at least **5 meaningful `@Test` methods** in `src/test/java/CalculatorTest.java`.

- Cover both required methods.
- Test behavior beyond merely copying the supplied public cases.
- Use assertions that would fail for a plausible incorrect implementation.
- Summarize the purpose of each test in `README.md`.

Test count alone does not establish full credit; grading reviews whether the tests are meaningful.

## Run the public tests locally

Install a **JDK version 17 or newer**. A JRE alone is not sufficient. The grading environment compiles for Java 17, and `pom.xml` sets `maven.compiler.release` to `17`; therefore, your source must use only language features and standard-library APIs available in Java 17, even if you develop with a newer JDK.

Recommended download: [Eclipse Temurin 17 JDK](https://adoptium.net/temurin/releases/?version=17&package=jdk). Select your operating system and processor architecture, keep **Package Type: JDK**, and use the installer offered for your system. Temurin is a free OpenJDK distribution.

Common package-manager alternatives:

- macOS with Homebrew: `brew install --cask temurin@17`
- Ubuntu or WSL: `sudo apt update && sudo apt install openjdk-17-jdk`

Open a new terminal after installation and verify that both commands report version 17 or newer:

```text
java -version
javac -version
```

The repository includes `mvnw` and `mvnw.cmd`, so a separate Maven installation is not required. The first run needs internet access so the wrapper can download Maven and the test dependencies.

Run the complete readiness check from the repository root:

macOS, Linux, WSL, or Git Bash:

```bash
bash scripts/check_submission.sh
```

Windows PowerShell:

```powershell
powershell -ExecutionPolicy Bypass -File scripts\check_submission.ps1
```

Windows Command Prompt:

```bat
scripts\check_submission.cmd
```

The readiness check counts the `@Test` methods in `CalculatorTest.java`, compiles the project, and runs all instructor-provided public tests.

To run only the public suite:

```bash
bash scripts/run_public_tests.sh
```

```powershell
powershell -ExecutionPolicy Bypass -File scripts\run_public_tests.ps1
```

```bat
scripts\run_public_tests.cmd
```

You may pass a public method name such as `convertExponentRightAssoc` to any of those commands to run one public step.

Recommended: run the tests locally before each meaningful commit.

## Grading and feedback

The base project is worth **100 points**:

| Component | How it is scored | Points |
|---|---|---:|
| Public functional tests | The 14 visible test steps and published test data | 60 |
| Private functional tests | Additional directed and deterministic randomized cases under the same requirements | 20 |
| Quality score | Rubric below | 20 |
| **Base total** |  | **100** |

### Public functional tests (60 points)

| Category | Points |
|---|---:|
| Infix-to-postfix conversion | 37 |
| Postfix evaluation | 23 |
| **Public total** | **60** |

The public cases are in `src/test/resources/public_cases.json`. Grading reruns the public tests (as well as private tests) from instructor-controlled copies.

### Private functional tests (20 points)

| Category | Points |
|---|---:|
| Additional conversion cases | 6 |
| Additional evaluation cases | 6 |
| Randomized conversion cases | 4 |
| Randomized evaluation cases | 4 |
| **Private total** | **20** |

Private tests use the same requirements and interfaces as public tests.

### Quality score (20 points)

| Quality factor | Full-credit evidence | Points |
|---|---|---:|
| Code quality and design | Clear stack-based algorithms, focused helpers, readable names, and no needless duplication or unrelated changes | 4 |
| Documentation and analysis | Complete manual traces, correct and justified Big-O analysis, complete README, and honest AI/external-tool disclosure | 5 |
| Student-designed testing | At least 5 meaningful tests covering both methods and useful cases beyond the public examples | 3 |
| Team contribution and attribution | Every member has meaningful, identifiable work; the contribution record agrees with repository evidence; joint work is credited | 4 |
| Development process | Meaningful commits show understandable stages of design, implementation, testing, revision, and documentation | 4 |
| **Quality total** |  | **20** |

For the **development-process** factor:

- **4 points:** Several meaningful checkpoints, useful messages, and a credible progression from design through testing and revision.
- **3 points:** Generally incremental work, with some overly large, deadline-clustered, or weakly described changes.
- **2 points:** Limited development evidence; most substantive work appears in one or two large changes.
- **1 point:** Minimal or opaque history, or meaningful work is poorly attributable among members.
- **0 points:** All or nearly all substantive work appears in one final bulk commit, or there is no credible development history. Trivial, empty, or artificial commits do not earn process credit.

Commit count alone does not determine the score. If teammates work through pair or group programming, document it in `README.md` and use co-authored commits or clear contribution notes when practical.

## Authorship, AI use, and individual accountability

Normally, all members receive the same group score. The instructor may adjust an individual student's score when evidence establishes substantially different participation, misrepresented contributions, or an academic-integrity violation.

Any member may be asked to complete a brief individual code review. The review may ask the student to:

- identify and explain their contributions;
- trace either stack algorithm;
- explain precedence, associativity, or Big-O cost;
- diagnose a failing case; or
- make a small, closely related code change.

A single late or bulk commit is not, by itself, proof of unauthorized AI use. However, an opaque history—including all substantive work in one final commit—may receive **0/4** for development process and may trigger an individual review.

AI and other external tools may be used only as allowed by the course syllabus and must be disclosed in `README.md`. Disclosure does not make otherwise prohibited use permissible. Every student must be able to explain and modify all work submitted under their name.

If a required review and the other available evidence establish unauthorized assistance or misrepresented authorship, the responsible student's project grade may be reduced up to and including zero, consistent with the syllabus and [CPP Academic Integrity policy](https://www.cpp.edu/student-affairs/topics/policies.shtml).

## Submit

1. Run the complete local readiness check.
2. Complete and proofread every required section of `README.md`.
3. Commit all intended work and push it to the shared repository's default branch before the Canvas deadline.
4. Open the repository on GitHub and confirm that the final commit appears there.

Any group member may make the final push. No Classroom 50 CLI submission command is required for this assignment, and no separate Canvas file upload is required.

## Troubleshooting

- `java` or `javac` not found: install a JDK, not only a JRE.
- `error: release version 17 not supported`: the active JDK is older than 17.
- Maven wrapper cannot download: confirm internet access and retry from the repository root.
- Permission denied for a Bash script: invoke it with `bash` as shown above.
- Your Project 2 group is missing or wrong: contact the instructor before accepting or coding; do not create a personal replacement repository.