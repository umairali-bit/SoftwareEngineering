import java.util.Arrays;

public class Explanation {


    /*
    Rat in a maze:

    m[][] = {{1,1,1,0},
             {1,0,0,1},
             {1,1,0,0},
             {1,1,1,1}}

     Output: DDDRRR, DDRDRR -> should be an ordered pair


     */

    public static void main(String[] args) {

        int mat[][] = {
                {1,1,1,0},
                {1,0,0,1},
                {1,1,0,0},
                {1,1,1,1}
        };

        int n = mat.length; // number of rows = 4
        int m =  mat[0].length;// number of columns = 4

        boolean visited[][] = new boolean[n][m];
//        visited[0][0] = true;

        ratInAMaze(mat, visited, 0, 0, "", n, m);


    }

    static boolean isValid(int i, int j, int mat[][], boolean visited[][], int n, int m) {

        if (i < n && i >= 0 && j < m && j >= 0 && mat[i][j] == 1 && visited[i][j] == false) {
            return true;
        }

        return false;



    }

    // directions: DLRU
    static void ratInAMaze(int mat[][], boolean visited[][], int i, int j, String path, int n, int m) {

        if (i == n - 1 && j == m - 1 ) {

            System.out.println(path);
            return;

        }

        if(isValid(i + 1, j, mat, visited, n, m)) {//D
            visited[i + 1][j] = true;
            ratInAMaze(mat, visited, i + 1, j, path + 'D', n, m);
            visited[i + 1][j] = false;
        }

        if(isValid(i, j - 1, mat, visited, n, m)) {//L
            visited[i][j - 1] = true;
            ratInAMaze(mat, visited, i, j, path + 'L', n, m);
            visited[i][j - 1] = false;
        }

        if (isValid(i, j + 1, mat, visited, n, m)) {//R
            visited[i][j + 1] = true;
            ratInAMaze(mat, visited, i, j + 1, path + 'R', n, m);
            visited[i][j + 1] = false;
        }

        if (isValid(i - 1, j, mat, visited, n, m)) {//U
            visited[i - 1][j] = true;
            ratInAMaze(mat, visited, i - 1, j, path + 'U', n, m);
            visited[i - 1][j] = false;
        }





/*
Rat in a Maze — Time and Space Complexity
- Time Complexity: O(4ⁿᵐ) — Each cell has four possible directions (Down, Left, Right, Up), and the
algorithm explores possible paths through the maze. This is an upper bound.

- Space Complexity: O((n × m)²) — The visited array and recursion stack require O(n × m) space. However, creating new immutable path strings during recursion increases the worst-case space complexity to O((n × m)²).

Note: Using StringBuilder with backtracking reduces space complexity to O(n × m).

Here, n represents the number of rows and m represents the number of columns.
 */







    }
}
