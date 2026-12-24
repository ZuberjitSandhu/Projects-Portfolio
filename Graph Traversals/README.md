# CS 2400 Project 3 — Graph Traversals and Traversal Trees

Read the assignment requirements and testing instructions in **[PROJECT.md](PROJECT.md)**. This README is your team's submission worksheet: fill it in as you work to record contributions, implementation evidence, test results, and other information used for grading.

## Group and contributions

**Exact Project 3 Classroom 50 group name:** `REPLACE_WITH_EXACT_GROUP_NAME`

The normal group size is two. A third member requires prior instructor approval. Use full names and the same GitHub usernames registered with Classroom 50.

| Full name | CPP username | GitHub username | Role(s) | Primary contributions |
|---|---|---|---|---|
| Jaylen Nicholas Diau | jndiau | Diamond164100 | Programmer | Completed AdjacencyListDirectedGraph.java, ProjectGraphFactory.java, Started README |
| Zuberjit Singh Sandhu | zsandhu | ZuberjitSandhu | Programmer  |Completed GraphTraversalDemo.java and GraphTraversalTest.java, and finished the remaining README  |


### Contribution log

Add dated, specific entries throughout the project. Each member should commit with their own GitHub account. Credit pair or group work to everyone who participated.

- `2026-11-23` — Jaylen: Created a fresh graph in ProjectGraphFactory.java and coded the four methods in AdjacencyListDirectedGraph.java
- `2026-11-24` — Zuber Sandhu: Implemented GraphTraversalDemo.Java to display BFS,DFS and traversal tree sequences, and implemented 8 JUnit tests in GraphTraversalTest.Java, and finished README.
- `2026-11-24` - Jaylen Diau: Fixed some syntax errors in GraphTraversalTest.java, AdjacencyListDirectedGraph.java, ProjectGraphFactory.java, and GraphTraversalDemo.java

## Design overview

Briefly explain how your implementation uses the supplied packages and textbook-adapted abstractions. Describe how the supplied linked-list ADT stores vertices and adjacency lists, how its iterators preserve neighbor order, and how the supplied linked queue/stack support traversal. Include any private helpers you added and where visited state is reset.

`The graph is represented using an adjacency list structure. LinkedInterface and LinkedList ADTs store the graph's vertices while each vertex maintains it's neighboring vertices in insertion order. Linked Queue processes vertices in discovery order which is used by Breath first traversal. Depth first traversal uses Linked Stack to explore unvisited neighbors and backtrack when necessary.

The four traversal methods reset visited marks. Two traversal tree methods create the new graph and add only the edges used to discover each vertex`

## Assignment graph

Confirm how the graph is represented and constructed.

- **Required representation:** adjacency list
- **Storage ADT:** textbook-adapted `ListInterface` / `LinkedList` from `Source_Code.zip` (see `SOURCE_ATTRIBUTION.md`)
- **Factory method:** `ProjectGraphFactory.buildAssignmentGraph()`
- **Origin for required demonstrations:** `A`
- **Vertex and edge insertion order:**  correct

## Breadth-first traversal trace

Trace your queue-based traversal of the assignment graph beginning at A. Show enough rows to demonstrate discovery, marking, queue changes, and BFS traversal-tree edges.

| Step | Current vertex/action | Queue (front to back) | Newly visited vertex | BFS tree edge | Visit order so far |
|---:|---|---|---|---|---|
| 1 | A | B, D, E | B, D, E | A -> B, A -> D, A -> E | A |
| 2 | B | D, E | N/A | N/A | A, B |
| 3 | D | E, G | G | D -> G | A, B, D |
| 4 | E | G, F, H | F, H | E -> F, E -> H | A, B, D, E |
| 5 | G | F, H | N/A | N/A | A, B, D, E, G |
| 6 | F | H, C | C | F -> C | A, B, D, E, G, I |
| 7 | H | C, I | I | H -> I | A, B, D, E, G, F, H |
| 8 | C | I | N/A | N/A | A, B, D, E, G, F, H, C |
| 9 | I | Empty | N/A | N/A | A, B, D, E, G, F, H, C, I |

**Final BFS sequence:** `A, B, D, E, G, F, H, C, I`

## Depth-first traversal trace

Trace your stack-based traversal of the assignment graph beginning at A. Show when the algorithm advances to an unvisited neighbor and when it backtracks.

| Step | Current vertex/action | Stack (bottom to top) | Newly visited vertex | DFS tree edge | Visit order so far |
|---:|---|---|---|---|---|
| 1 | Starts at A | A | A | N/A | A |
| 2 | A goes to B | A, B | B | A->B | A, B |
| 3 | B goes to E | A, B, E | E | B->E | A, B, E |
| 4 | E goes to F | A, B, E, F | F | E->F | A, B, E, F |
| 5 | F goes to C | A, B, E, F, C | C | F->C | A, B, E, F, C |
| 6 | C has no unvisited neighbors | A, B, E, F | N/A | N/A | A, B, E, F, C |
| 7 | F goes to H | A, B, E, F, H | H | F->H | A, B, E, F, C, H |
| 8 | H goes to I | A, B, E, F, H, I | I | H->I | A, B, E, F, C, H, I |
| 9 | I has no unvisited neighbors | A, B, E, F, H | N/A | N/A | A, B, E, F, C, H, I |
| 10 | H has no unvisited neighbors | A, B, E, F | N/A | N/A | A, B, E, F, C, H, I |
| 11 | F has no unvisited neighbors | A, B, E | N/A | N/A | A, B, E, F, C, H, I |
| 12 | E has no unvisited neighbors | A, B | N/A | N/A | A, B, E, F, C, H, I |
| 13 | B has no unvisited neighbors | A | N/A | N/A | A, B, E, F, C, H, I |
| 14 | A goes to D | A, D | D | A->D | A, B, E, F, C, H, I, D |
| 15 | D goes to G | A, D, G | G | D->G | A, B, E, F, C, H, I, D, G |
| 16 | G has no unvisited neighbors | A, D | N/A | N/A | A, B, E, F, C, H, I, D, G |
| 17 | D has no unvisited neighbors | A | N/A | N/A | A, B, E, F, C, H, I, D, G |
| 18 | A has no unvisited neighbors | Empty | N/A | N/A | A, B, E, F, C, H, I, D, G |


**Final DFS sequence:** `A, B, E, F, C, H, I, D, G`

## BFS and DFS traversal trees

List the directed tree edges in the order your algorithm adds them.

### BFS traversal-tree edges

```text
A->B
A->D
A->E
D->G
E->F
E->H
F->C
H->I
```

**BFS of the BFS traversal tree:** `A, B, D, E, G, F, H, C, I`

### DFS traversal-tree edges

```text
A->B
B->E
E->F
F->C
F->H
H->I
A->D
D->G
```

**DFS of the DFS traversal tree:** `A, B, E, F, C, H, I, D, G`

Explain why each traversal tree has one fewer edge than reachable vertices and why its corresponding traversal reproduces the original sequence.

`Both trees contain 8 reachable vertices and 8 edges. A traversal tree has one fewer edge because the starting vertex does not need an incoming discovery edge, and every other vertex is discovered with one edge. 

The BFS traversal tree preserves the order the BFS discovers vertices. When it is performed on this tree, it visits vertices in the same order as the original BFS traversal

The DFS traversal tree preserves the order in which DFS discovers vertices and the parent child relationship created during exploration. When it is performed on the tree, it reproduces the original DFS traversal sequence`

## Big-O analysis

Analyze the code your group actually submitted. Define `V` and `E`, state time and auxiliary-space complexity, and justify each answer from your loops, adjacency representation, and ADT operations.
V - Number of vertices in the graph
E - Number of directed edges in the graph

| Method | Time complexity | Auxiliary-space complexity | Justification |
|---|---:|---:|---|
| `getBreadthFirstTraversal` | O(V+E) | O(V) | visits vertices and examines edges |
| `getDepthFirstTraversal` | O(V+VE)* | O(V) | uses stack and searches for unvisited neighbors |
| `getBreadthFirstTree` | O(V^2+E) | O(V) |performs BFS and uses linear searches to build a tree  |
| `getDepthFirstTree` | O(V^2+VE)* | O(V) |performs DFS with vertex searches  |

## Student-designed testing

Implement at least 8 meaningful `@Test` methods in `GraphTraversalTest.java`. Summarize each test below.

| Test method | Requirement or plausible fault checked |
|---|---|
| breadthFirstHandlesCycle |Verifies BFS order and prevents repeated visits  |
| depthFirstHandlescycle | Verifies DFS order and cycle handling |
| breadthFirstTreeHanldesCovergingPaths | Checks BFS discovery edges, tree size, traversal order |
| depthFirstTreeHandlesConvergingPaths | Checks DFS discovery edges, tree size traversal order |
| TraversalExcludeDisconnectVertex | Ensures both traversals and traversals trees exclude disconnected vertices |
| repeatedTraversalsResetVisitedState | Verifies visited marks are reset between repeated traversals |
| traversalRejectInvalidOrigins | Verifies all 4 traversal methods reject null and nonexistent origins |
| TraversaltreesPreserveOriginalGraph | Ensures traversal trees are separate objects |

Add rows if your group wrote more tests.

## Extra-credit claim

Write `None` if your group is not claiming extra credit.

If claiming the adjacency-matrix option, identify the implementation class, explain how insertion order is preserved, compare its complexity with the adjacency-list implementation, list the added tests, and give exact run instructions.

`None`

## AI and external-tools usage report

Complete this section for ChatGPT, GitHub Copilot, other generative-AI tools, Stack Overflow, tutorials, and similar external help. You remain responsible for understanding, testing, and citing everything submitted.

If none were used, put `No AI or external tools used.` in the first Summary field, write `Not applicable` in the other two Summary fields, and replace the Usage log placeholder with `Not applicable — no AI or external tools used.`

### Summary

- **Tools used, or the no-use statement:**
- **What the tools were used for:**
- **How the group verified the resulting work:**

### Usage log

- **Date:** `YYYY-MM-DD`
  - **Member:**
  - **Tool or source:**
  - **Prompts/queries or material consulted:**
  - **How the result was checked or changed:**

## Before the final push

- [ ] Every member appears in the same Project 3 Classroom 50 group and can open this repository.
- [ ] The factory creates all 9 vertices and 13 directed edges in the required order.
- [ ] BFS uses the supplied queue abstraction.
- [ ] DFS uses the supplied stack abstraction.
- [ ] Graph vertices and adjacency list representations use supplied linked-list ADT and iterators.
- [ ] The BFS and DFS traversal trees are new graphs containing only tree edges; a separate binary-tree ADT is not required.
- [ ] Repeated calls work because visited state is reset.
- [ ] `GraphTraversalTest.java` contains at least 8 meaningful tests covering the published categories.
- [ ] Both trace tables, both tree-edge lists, and the Big-O analysis are complete.
- [ ] The command-line demonstration prints all four required sequences.
- [ ] Group identities, contributions, and AI/external-tool use are reported honestly.
- [ ] Instructor-supplied reference files are restored as local edits could make test results misleading.
- [ ] `scripts/check_submission` passes using Maven.
- [ ] The final commit is pushed to the default branch and visible on GitHub before the deadline.
