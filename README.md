# N-Queens Problem Solver

## Project Overview
The N-Queens Problem is a classic chess puzzle implemented using Java and the Backtracking algorithm.

The objective is to place N queens on an N × N chessboard so that no two queens attack each other.

## Aim
To solve the N-Queens problem efficiently using Java and recursive backtracking.

## Technologies Used
- Java
- Recursion
- Backtracking
- VS Code

## Features
- Finds all possible valid queen arrangements.
- Checks row, column and diagonal conflicts.
- Uses recursive backtracking.
- Displays all valid solutions.
- Shows the total number of solutions.

## Algorithm
1. Start from the first row.
2. Try placing a queen in each column.
3. Check whether the position is safe.
4. If safe, place the queen and move to the next row.
5. If all queens are placed, store the solution.
6. Otherwise, backtrack and try another position.

## How to Run

Compile:

```bash
javac src/NQueens.java
```

Run:

```bash
java -cp src NQueens
```

Enter the board size when prompted.

## Sample Input
```text
4
```

## Sample Output
```text
Possible Solution1
.Q..
...Q
Q...
..Q.

Possible Solution2
..Q.
Q...
...Q
.Q..

Total solutions: 2
```

## Applications
- Artificial Intelligence
- Constraint Satisfaction Problems
- Recursive Problem Solving
- Search Algorithms

## Project Documentation
See the `docs` folder for the project presentation and code documentation.

## Academic Project
JJ College of Engineering and Technology