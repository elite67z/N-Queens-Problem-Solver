import java.util.ArrayList;
import java.util.List;
import java.util.*;

public class NQueens {
    private int size;
    private List<List<String>> solutions;

    public NQueens(int n) {
        size = n;
        solutions = new ArrayList<>();
    }

    public void solve() {
        int[] queens = new int[size];
        placeQueens(queens, 0);
        printSolutions();
        System.out.println("Total solutions: " + solutions.size());
    }

    private void placeQueens(int[] queens, int row) {
        if (row == size) {
            solutions.add(formatSolution(queens));
            return;
        }

        for (int col = 0; col < size; col++) {
            if (isSafe(queens, row, col)) {
                queens[row] = col;
                placeQueens(queens, row + 1);
            }
        }
    }

    private boolean isSafe(int[] queens, int row, int col) {
        for (int i = 0; i < row; i++) {
            int placedCol = queens[i];
            if (placedCol == col || Math.abs(placedCol - col) == Math.abs(i - row)) {
                return false;
            }
        }
        return true;
    }

    private List<String> formatSolution(int[] queens) {
        List<String> solution = new ArrayList<>();
        for (int row = 0; row < size; row++) {
            StringBuilder sb = new StringBuilder();
            for (int col = 0; col < size; col++) {
                sb.append(col == queens[row] ? "Q" : ".");
            }
            solution.add(sb.toString());
        }
        return solution;
    }

    private void printSolutions() {
        int count = 1;
        for (List<String> solution : solutions) {
            System.out.println("Possible Solution" + count++);
            for (String row : solution) {
                System.out.println(row);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int n = s.nextInt();
        NQueens nq = new NQueens(n);
        nq.solve();
    }
}
