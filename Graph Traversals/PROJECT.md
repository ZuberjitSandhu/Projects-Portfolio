# CS 2400 — Project 3: Graph Traversals and Traversal Trees

This document is the student assignment specification: it defines the required implementation, tests, and submission steps. Use [README.md](README.md) as your team's work log and grading-evidence worksheet, and complete it before submitting.

## Assignment and team setup

This is a group project. The normal team size is **2**; a third member requires prior instructor approval. Your team receives one shared GitHub repository and normally one shared project score.

Use the Project 3 Classroom 50 assignment link in Canvas. Even if you keep the same teammates and group name from an earlier project, confirm that every member appears in the **Project 3** group and can open this repository before anyone begins work. Do not create a second group because a join request is still pending.

Record the exact Classroom 50 group name and every member's identity in `README.md`.

## Purpose

This project develops practical understanding of:

1. a directed graph and its required adjacency-list representation, built on the supplied textbook-adapted linked-list ADT;
2. iterative breadth-first traversal using a queue;
3. iterative depth-first traversal using a stack;
4. breadth-first and depth-first traversal trees;
5. generic Java interfaces, packages, custom iterators, and non-trivial project organization; and
6. automated testing and evidence-based analysis of an implementation.

The supplied list, queue, and stack ADTs and their linked implementations are adapted from the textbook's accompanying `Source_Code.zip` and organized into this project's packages; see `SOURCE_ATTRIBUTION.md`. The graph uses these structures for its vertex list, adjacency lists, and traversal frontiers instead of Java collection implementations. Read the graph chapters and supplied interfaces before coding. In particular, study the graph ADT, vertex representation, breadth-first traversal, and iterative depth-first traversal. Do not use an algorithm that you cannot trace and explain.

## The required graph

The graph is **directed and unweighted**.

```text
V = {A, B, C, D, E, F, G, H, I}

E = {
  (A,B), (A,D), (A,E), (B,E), (D,G),
  (E,F), (E,H), (G,H), (F,C), (F,H),
  (H,I), (C,B), (I,F)
}
```

![the image of the Graph given above by G = (V, E)](graph.png)

An ordered pair `(X,Y)` means the directed edge `X -> Y`. Add the vertices in alphabetical order and add the edges in exactly the order printed above. That insertion order defines the deterministic neighbor order used by the tests.

All required traversals begin at vertex **A** when demonstrated on this graph.

## Project organization

```text
src/main/java/edu/cpp/cs2400/project3/
├── adt/     textbook-adapted list, queue, and stack abstractions and implementations
├── graph/   graph interfaces, vertex support, and list-backed adjacency-list graph
└── app/     assignment-graph factory and command-line demonstration

src/test/java/edu/cpp/cs2400/project3/
├── adt/LinkedListTest.java                   supplied list tests
├── graph/AdjacencyListDirectedGraphTest.java supplied graph-storage tests
├── PublicGraphTraversalTest.java             supplied visible tests
└── GraphTraversalTest.java                   tests written by your team
```

The Maven and Gradle files describe the same conventional Java source tree. Provided local and private grader scripts use Maven; Gradle is included for teams that prefer it during development.

## Required student work

The `...` in the paths below abbreviates `edu/cpp/cs2400/project3`.

| Path | Required work |
|---|---|
| `src/main/java/.../graph/AdjacencyListDirectedGraph.java` | Implement the four traversal and traversal-tree methods. You may add focused private helpers. |
| `src/main/java/.../app/ProjectGraphFactory.java` | Add vertices and all directed edges in the published order (see above). |
| `src/main/java/.../app/GraphTraversalDemo.java` | Print the BFS, DFS, BFS traversal-tree, and DFS traversal-tree sequences from A. |
| `src/test/java/.../GraphTraversalTest.java` | Write at least 8 meaningful JUnit tests. |
| `README.md` | Complete the group record, traces, tree edges, complexity analysis, testing record, contribution log, and AI/external-tools report. |

The textbook-adapted `ListInterface` and `LinkedList` store the graph's vertices and each vertex's outgoing edges. The supplied linked queue and linked stack are the traversal frontiers. Their iterators preserve insertion order; the Java `Iterator` interface is used as an iteration protocol, not as a collection implementation. In your graph implementation, use these ADTs instead of Java collection implementations such as `java.util.ArrayList`, `java.util.LinkedList`, `java.util.HashMap`, or `java.util.LinkedHashMap`; Java collection helpers may still be useful in tests. The BFS and DFS traversal trees are graphs, so a separate binary-tree ADT is not required.

You may add helper classes under the existing package tree. Do not rename packages, public classes, or required methods.

## Instructor-supplied reference files

The following are supplied for the assignment and local testing:

- `PROJECT.md` and `SOURCE_ATTRIBUTION.md`;
- `pom.xml`, `build.gradle`, `settings.gradle`, and Maven Wrapper files;
- `scripts/**`;
- the interfaces and completed support classes in `adt/` and `graph/`, including the linked-list, queue, and stack ADTs and their iterators;
- `Vertex.java` and `VertexInterface.java`; and
- `LinkedListTest.java`, `AdjacencyListDirectedGraphTest.java`, and `PublicGraphTraversalTest.java`.

Do not modify these reference files. The instructor's grader uses the original versions, so local changes can make your results differ from grading. Passing locally modified tests does **not** guarantee that your submission will pass the instructor tests. If you changed a reference file, restore it before relying on local results.

The build does not automatically detect changes to reference files. Check that you restored them before submission.

## Required behavior

### Task 1 — breadth-first traversal

Implement:

```java
QueueInterface<T> getBreadthFirstTraversal(T origin)
```

Requirements:

- The algorithm must be iterative.
- Use the supplied `QueueInterface` and `LinkedQueue` as the traversal frontier.
- Visit the origin first.
- Mark a vertex when it is discovered/enqueued, not when it is later removed.
- Consider each vertex's outgoing neighbors in edge-insertion order.
- Visit each reachable vertex exactly once, including in graphs with cycles or converging edges.
- Return a new queue containing labels in visit order.
- Do not modify the graph's vertices or edges.

### Task 2 — depth-first traversal

Implement:

```java
QueueInterface<T> getDepthFirstTraversal(T origin)
```

Requirements:

- The algorithm must be iterative; a recursive solution does not satisfy Task 2.
- Use the supplied `StackInterface` and `LinkedStack` as the traversal frontier.
- Follow the textbook-style iterative process: examine the vertex on top, advance to its first unvisited neighbor, and backtrack only when the top has no unvisited neighbor.
- Consider outgoing neighbors in edge-insertion order.
- Visit each reachable vertex exactly once.
- Return a new queue containing labels in visit order.
- Do not modify the graph's vertices or edges.

Pushing every neighbor onto a stack in forward order generally produces a different sequence. Your algorithm must satisfy the ordering rule above.

### Task 3 — traversal trees

Implement:

```java
GraphInterface<T> getBreadthFirstTree(T origin)
GraphInterface<T> getDepthFirstTree(T origin)
```

Each method must return a **new** directed traversal tree containing:

- the origin and every vertex reachable from it;
- exactly one tree edge for each reachable vertex other than the origin, chosen when that vertex is first discovered; and
- no other edge from the original graph.

The original graph must remain unchanged.

When the BFS traversal tree is traversed breadth-first from the same origin, its sequence must match the original graph's breadth-first sequence. The corresponding statement must hold for depth-first traversal of the DFS traversal tree.

### Task 4 — graph construction and demonstration

`ProjectGraphFactory.buildAssignmentGraph()` must return a fresh copy of the published graph on every call.

`GraphTraversalDemo.main` must clearly print:

1. the assignment graph's breadth-first sequence from A;
2. its iterative depth-first sequence from A;
3. a breadth-first traversal of the BFS traversal tree; and
4. a depth-first traversal of the DFS traversal tree.

The corresponding graph and tree sequences should visibly match.

### General requirements

- Preserve the generic type parameter; grading uses labels other than `String`.
- Before each traversal or tree operation, reset the visited state so repeated calls are independent.
- If `origin` is null or not present, throw `IllegalArgumentException` with a meaningful non-empty message.
- Only vertices reachable from the chosen origin appear in the result sequence or tree.
- Do not use recursion for required DFS.
- Do not replace the supplied queue or stack frontier with a Java collection class.
- In your graph implementation, do not use Java collection implementations to store graph vertices, edges, or traversal frontiers; use the supplied textbook-adapted ADTs. Java interfaces such as `Iterator` and standard exceptions/utilities are allowed.
- Do not hard-code the required traversal sequences.

## Student-designed tests

Write at least **8 meaningful `@Test` methods** in `GraphTraversalTest.java`.

Collectively, your tests must cover:

- BFS and DFS;
- both traversal-tree methods;
- at least one graph other than the assignment graph;
- a cycle or converging paths;
- a disconnected vertex or component;
- repeated traversals on the same graph; and
- at least one invalid origin.

Use assertions that would fail for plausible defects. Test count alone does not establish full credit, and merely duplicating the supplied public tests is not meaningful student testing.

## Run locally

Install a **JDK version 17 or newer**. A JRE alone is not sufficient. Official grading compiles for Java 17, so use only Java 17 language features and standard-library APIs.

Recommended download: [Eclipse Temurin 17 JDK](https://adoptium.net/temurin/releases/?version=17&package=jdk). Temurin is a free OpenJDK distribution. Verify both commands:

```text
java -version
javac -version
```

### Maven — official path

The Maven Wrapper downloads Maven on first use.

macOS, Linux, WSL, or Git Bash:

```bash
bash scripts/run_public_tests.sh
bash scripts/check_submission.sh
bash scripts/run_demo.sh
```

Windows PowerShell:

```powershell
powershell -ExecutionPolicy Bypass -File scripts\run_public_tests.ps1
powershell -ExecutionPolicy Bypass -File scripts\check_submission.ps1
powershell -ExecutionPolicy Bypass -File scripts\run_demo.ps1
```

Windows Command Prompt:

```bat
scripts\run_public_tests.cmd
scripts\check_submission.cmd
scripts\run_demo.cmd
```

You can run one public method while debugging, for example:

```bash
bash scripts/run_public_tests.sh breadthFirstOrderForAssignmentGraph
```

### Gradle — optional development path

If Gradle 8 or newer is installed:

```bash
gradle test
gradle run
```

Gradle is an alternative development interface, not a second implementation to maintain. Your Java source must pass the Maven-based readiness check before submission.

## Grading and feedback

The base project is worth **100 points**, with up to **20 additional extra-credit points**.

| Component | Points |
|---|---:|
| Public functional tests | 60 |
| Private functional tests | 20 |
| Quality score | 20 |
| **Base total** | **100** |
| Optional extra credit | **up to +20** |

### Public functional tests — 60 points

| Category | Points |
|---|---:|
| Required graph construction and directed-edge behavior | 8 |
| Breadth-first traversal | 16 |
| Depth-first traversal | 16 |
| BFS traversal tree | 10 |
| DFS traversal tree | 10 |
| **Public total** | **60** |

### Private functional tests — 20 points

Private tests use the same published interfaces and requirements. They emphasize:

| Category | Points |
|---|---:|
| Null and absent origins | 4 |
| Generic non-String labels | 4 |
| Cycles and converging paths | 4 |
| Disconnected graphs and reachability | 4 |
| Repeated calls, state reset, and fresh result objects | 4 |
| **Private total** | **20** |

### Quality score — 20 points

| Quality factor | Full-credit evidence | Points |
|---|---|---:|
| Code quality and design | Clear queue/stack-based algorithms, focused helpers, generics preserved, readable names, and no needless duplication or unrelated changes | 5 |
| Documentation and analysis | Complete traces, correct traversal-tree record, justified Big-O analysis, complete README, and honest AI/external-tool disclosure | 4 |
| Student-designed testing | At least 8 meaningful tests that satisfy the published coverage requirements and diagnose plausible faults | 3 |
| Team contribution and attribution | Every member has meaningful, identifiable work; the contribution record agrees with repository evidence; joint work is credited | 4 |
| Development process | Meaningful commits show understandable stages of design, implementation, testing, revision, and documentation | 4 |
| **Quality total** |  | **20** |

For the **development-process** factor:

- **4 points:** Several meaningful checkpoints, useful messages, and a credible progression from design through testing and revision.
- **3 points:** Generally incremental work, with some overly large, deadline-clustered, or weakly described changes.
- **2 points:** Limited development evidence; most substantive work appears in one or two large changes.
- **1 point:** Minimal or opaque history, or meaningful work is poorly attributable among members.
- **0 points:** All or nearly all substantive work appears in one final bulk commit, or there is no credible development history. Trivial, empty, or artificial commits do not earn process credit.

Commit count alone does not determine this score. Pair or group programming should be documented in `README.md`, with co-authored commits or clear contribution notes when practical.

## Optional extra credit — up to 20 points

The full extra-credit task is to add a second graph representation:

```text
edu.cpp.cs2400.project3.graph.matrix.AdjacencyMatrixDirectedGraph<T>
```

It must implement `GraphInterface<T>` and satisfy the **same** behavior as the required adjacency-list implementation, including:

- basic directed-graph operations;
- insertion-ordered, iterative BFS and DFS;
- both traversal-tree methods;
- generics and origin validation;
- integration into the demo or a clearly documented alternate demo; and
- meaningful tests that run from a fresh clone.

| Extra-credit evidence | Points |
|---|---:|
| Correct adjacency-matrix representation and basic graph operations | up to 7 |
| Correct BFS, iterative DFS, and both traversal trees | up to 8 |
| Integration, tests, documentation, and complexity comparison | up to 5 |
| **Maximum** | **20** |

Partial credit is possible for a coherent partial implementation. Extra tests alone do not earn extra credit because testing is already a base requirement. Other substantial, graph-related enhancements may be considered as substitutes within the same 20-point cap; obtain instructor approval before relying on them. Extra credit cannot raise the project above 120 points.

## Authorship, AI use, and individual accountability

Normally, all members receive the same group score. The instructor may adjust an individual student's score when evidence establishes substantially different participation, misrepresented contributions, or an academic-integrity violation.

Any member may be asked to complete a brief individual code review. The review may ask the student to:

- identify and explain their contributions;
- trace BFS or iterative DFS;
- explain why marking occurs at discovery time;
- identify the discovery edge for a vertex;
- explain time and space complexity;
- diagnose a failing graph; or
- make a small, closely related change.

A single late or bulk commit is not, by itself, proof of unauthorized AI use. However, an opaque history—including all substantive work in one final commit—may receive **0/4** for development process and may trigger an individual review.

AI and other external tools may be used only as allowed by the course syllabus and must be disclosed in `README.md`. Disclosure does not make otherwise prohibited use permissible. Every student must be able to explain and modify all work submitted under their name.

If a required review and the other available evidence establish unauthorized assistance or misrepresented authorship, the responsible student's project grade may be reduced up to and including zero, consistent with the syllabus and [CPP Academic Integrity policy](https://www.cpp.edu/student-affairs/topics/policies.shtml).

## Submit

1. Run the complete Maven-based readiness check.
2. Run and inspect the command-line demonstration.
3. Complete and proofread every required section of `README.md`.
4. Commit all intended work and push it to the shared repository's default branch before the Canvas deadline.
5. Open the repository on GitHub and confirm that the final commit appears there.

Any group member may make the final push.

## Troubleshooting

- `java` or `javac` not found: install a JDK, not only a JRE.
- `error: release version 17 not supported`: the active JDK is older than 17.
- Maven Wrapper cannot download: confirm internet access and retry from the repository root.
- Permission denied for a Bash script: invoke it with `bash` as shown above.
- Your Project 3 group is missing or wrong: contact the instructor before accepting or coding; do not create a personal replacement repository.
- A traversal never terminates: check when vertices are marked and whether visited state is reset.
- DFS order is reversed at a branch: review the required top-of-stack/first-unvisited-neighbor process rather than pushing all neighbors in forward order.