# CS 2400 Project 2 — Calc-o-Stack

Read the complete requirements and local-testing instructions in **[PROJECT.md](PROJECT.md)**.

Grading details: **[PROJECT.md#grading-and-feedback](PROJECT.md#grading-and-feedback)**

This README is the **single project-documentation file** your group completes.

## Group and contributions

**Exact Project 2 Classroom 50 group name:** `REPLACE_WITH_EXACT_GROUP_NAME`

The normal group size is two. A third member requires prior instructor approval. Use full names and the same GitHub usernames registered with Classroom 50 (which should be associated with your CPP username).

| Full name | CPP username | GitHub username | Role(s) | Primary contributions |
|---|---|---|---|---|
| Zuberjit Singh Sandhu|zsandhu  |ZuberjitSandhu  | Programmer | Did Calculator.java, added 2 more tests in Calculator.java, did ReadMe, tested everything and executed |
| Jaylen Nicholas Diau | jndiau | Diamond164100 | Programmer | Did CalculatorTest.java, completed evaluatePostfix in Calculator.java, and contributed to README |


### Contribution log

Add dated, specific entries throughout the project. Each member should commit using their own GitHub account. Credit pair or group work to everyone who participated.

- `2026-11-10` — Member: Jaylen: Created and programmed CalculatorTest.java and the evaluatePostfix method in Calculator.java
- `2026-11-10` — Member: Zuber : Created and programmed Calculator.java
- `2026-15-10` — Member: Zuber : Added 2 methods in CalculatorTest.java and tested and executed all code
- `2026-15-10` — Member: Jaylen : Finished up README (Manual Inflix-to-Postfix trace, Manual postfix-evaluation trace, Brief explaination for Stack choices and design notes, & Student-designed testing)

## Manual infix-to-postfix trace

Trace the conversion of:

```text
a+b-c*d/e^(a^b*c/d-e+a)/b
```

Add enough rows to show every meaningful token and stack change.

| Step | Current token | Operator stack (bottom to top) | Postfix output | Action or explanation |
|---:|---|---|---|---|
| 1 | a | Empty | a | Appends a to output |
| 2 | + | + | a | Pushes + onto stack |
| 3 | b | + | ab | Appends b |
| 4 | - | - | ab+ | Pop + because it has equal precedence and also pushes - |
| 5 | c | - | ab+c | Appends c |
| 6 | * | -* | ab+c | Pushes * because it has a higher precedence |
| 7 | d | -* | ab+cd | Appends d |
| 8 | / | -/ | ab+cd* | Pops * because it has equal precedence and pushes / |
| 9 | e | -/ | ab+cd*e | Appends e |
| 10 | ^ | -/^ | ab+cd*e | Pushes ^ because it has higher precedence |
| 11 | ( | -/^( | ab+cd*e | Pushes first parenthesis |
| 12 | a | -/^( | ab+cd*ea | Appends a |
| 13 | ^ | -/^(^ | ab+cd*ea | Pushes ^ onto stacks |
| 14 | b | -/^(^ | ab+cd*eab | Appends b |
| 15 | * | -/^(* | ab+cd*eab^ | Pops ^ and pushes * |
| 16 | c | -/^(* | ab+cd*eab^c | Appends c |
| 17 | / | -/^(/ | ab+cd*eab^c | Pops * and Pushes / |
| 18 | d | -/^(/ | ab+cd*eab^cd | Appends d |
| 19 | - | -/^(- | ab+cd*eab^cd/ | Pops / and pushes - |
| 20 | e | -/^(- | ab+cd*eab^cd/e | Append e |
| 21 | + | -/^(+ | ab+cd*eab^cd/e- | Pop - and push + |
| 22 | a | -/^(+ | ab+cd*eab^cd/e-a | Append a |
| 23 | ) | -/^ | ab+cd*eab^cd/e-a+ | Pop + and discards ( |
| 24 | / | -/ | ab+cd*eab^cd/e-a+^/ | Pop ^ and / then pushes / |
| 25 | b | -/ | ab+cd*eab^cd/e-a+^/b | Append b |
| 26 | End | - | ab+cd*eab^cd/e-a+^/b/ | Pop / onto output |
| 27 | End | Empty | ab+cd*eab^cd/e-a+^/b/- | Pop remaining - onto output |

## Manual postfix-evaluation trace

Trace the evaluation of the following expression using `a=2`, `b=3`, `c=4`, `d=5`, and `e=6`:

```text
ac*a/ed-aa+*ea/-^ba**aa+/e/
```

Add enough rows to show every meaningful token and stack change.

| Step | Current token | Value stack (bottom to top) | Result or action |
|---:|---|---|---|
| 1 | a | 2 | Pushes value of a = 2 |
| 2 | c | 2, 4 | Pushes value of c = 4 |
| 3 | * | 8 | Pops 2 and 4 and calculates 2 times 4 equals 8 |
| 4 | a | 8, 2 | Pushes value of a = 2 |
| 5 | / | 4 | Pops 8 and 2 and calculates 8 / 2 = 4 |
| 6 | e | 4, 6 | Pushes value of e = 6 |
| 7 | d | 4, 6, 5 | Pushes value of d = 5 |
| 8 | - | 4, 1 | Pops 6 and 5. Calculates 6 - 5 = 1 |
| 9 | a | 4, 1, 2 | Pushes a 2 |
| 10 | a | 4, 1, 2, 2 | Pushes a 2 |
| 11 | + | 4, 1, 4 | Pushes 2 twice to calculate 2 + 2 = 4 |
| 12 | * | 4, 4 | Pushes 1 and 4 to calculate 1 times 4 = 4 |
| 13 | e | 4, 4, 6 | Pushes e 6 |
| 14 | a | 4, 4, 6, 2 | Pushes a 2 |
| 15 | / | 4, 4, 3 | Pops 6 and 2 to calculate 6 / 2 = 3 |
| 16 | - | 4, 1 | Pop 4 and 3 to calculate 4 - 3 = 1 |
| 17 | ^ | 4 | Pops 4 and 1 to calculate 4^1 = 4|
| 18 | b | 4, 3 | Push b 3 |
| 19 | a | 4, 3, 2 | Push value of a 2 |
| 20 | * | 4, 6 | Pop 3 and 2 to calculate 3 times 2 = 6 |
| 21 | * | 24 | Pops 4 and 6 to calculate 4 times 6 = 24 |
| 22 | a | 24, 2 | Push a 2 |
| 23 | a | 24, 2, 2 | Push a 2 |
| 24 | + | 24, 4 | Pushes 2 twice to calculate 2 + 2 = 4 |
| 25 | / | 6 | Pop 24 and 4 to calculate 24 / 4 = 6 |
| 26 | e | 6, 6 | Push e 6 |
| 27 | / | 1 | Pop 6 twice to calculate 6 / 6 = 1 |

## Big-O analysis

Analyze the code your group actually submitted. Define `n`, state time and auxiliary space complexity, and justify each answer from the loops and stack operations in your implementation.

| Method | Meaning of `n` | Time complexity | Auxiliary-space complexity | Justification |
|---|---|---:|---:|---|
| `convertToPostfix` | length of the infix string | O(n) | O(n) | Each operator popped once at most.  |
| `evaluatePostfix` | length of the postfix string | O(n + E) | O(n) | Processes each token once using stack, exponentiation loops based on exponent and stack uses O(n) space  |

## Stack choices and design notes

Record which supplied stack implementation each method uses. Either implementation is acceptable for either method, and both methods may use the same implementation.

| Method | Provided stack implementation used |
|---|---|
| `convertToPostfix` | `LinkedStack<Character> StackInterface<Character>` |
| `evaluatePostfix` | `LinkedStack<Integer> StackInterface<Integer>` |

Then briefly explain:

- how your conversion handles precedence and right-associative `^`; and
- any helper methods or other important design choices.

convertToPostfix() uses the operator precedence to determine when an operator should be popped from the stack. shouldPop() ensures that exponentiation is right associative 

evaluatePostFix() uses a stack to store numbers and perform calculations. It pops two values for the operators and performs the calculations with them. Then it pushes the result back onto the stack

`Both methods used LinkedStack, converttoPostFix method uses precedence and shouldPop() helpers to handle operator priority and right associative exponentiation. Parentheses handled by operator stack. evaluatePostfix method uses integer stack to get results. `

## Student-designed testing

Implement at least 5 meaningful `@Test` methods in `src/test/java/CalculatorTest.java`, covering both required methods and cases beyond simple copies of the public examples.

| Test method | Method under test | Behavior or fault it checks |
|---|---|---|
| testSimpleAddition() | convertToPostfix() | Checks that simple addition expressions like (a+b) is correctly converted to (ab+) |
| testOperatorPrecedence() | convertToPostfix() | Checks that multiplication has a higher precedence than addition when converting expressions like (a+b*c) |
| testExponentAssociativity() | convertToPostfix() | Checks that exponentiation is right associative so a^b^c is evaluated as a^(b^c)  |
| testParetheses() | convertToPostfix() | Checks expressions inside the parenthesis are converted first and that the parenthesis are handled correctly |
| testAddition() | evaluatePostfix() | Checks that two operand values are added correctly |
| testSubtraction() | evaluatePostfix() | Checks subtraction using the correct operand order |
| testMultiplication() | evaluatePostfix() | Checks that two values are multiplied correctly |
| testExponentiation() | evaluatePostfix() | Checks that exponentiation correctly calculates the first operand raised to the power of the second one |

## Extra features or notes

Describe any work beyond the required specification and give exact run instructions. Write `None` if your group is not claiming anything extra.

`None`

## AI and external-tools usage report

Complete this section for ChatGPT, GitHub Copilot, other generative-AI tools, Stack Overflow, tutorials, and similar external help. You remain responsible for understanding, testing, and citing everything submitted.

If none were used, put `No AI or external tools used.` in the first Summary field, write `Not applicable` in the other two Summary fields, and replace the Usage log placeholder with `Not applicable — no AI or external tools used.`

### Summary

- **Tools used, or the no-use statement:** 
- **What the tools were used for:**
- **How the group verified the resulting work:**

### Usage log

If you used AI tools, please list them by date:

- **Date:** `YYYY-MM-DD`
  - **Member:**
  - **Tool or source:**
  - **Prompts/queries**

## Before the final push

- [ ] Every member is on the same Project 2 Classroom 50 group and can open this repository.
- [ ] `Calculator.java` implements both required methods using the provided stack abstraction.
- [ ] `CalculatorTest.java` contains at least 5 meaningful tests covering both methods.
- [ ] Both manual trace tables are complete.
- [ ] The stack implementation used by each method is recorded.
- [ ] The Big-O analysis describes the submitted implementation.
- [ ] Group identities, contributions, and AI/external-tool use are reported honestly.
- [ ] Instructor-supplied reference files are restored if local edits could make test results misleading.
- [ ] The complete local readiness check passes.
- [ ] The final commit is pushed to the default branch and visible on GitHub before the deadline.
