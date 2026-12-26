package donguk.프로그래머스.동욱문제집.일반풀이;

public class 사라지는발판 {
    static class Solution{
        boolean[][] visited;
        int[] dx;
        int[] dy;
        int n;
        int m ;
        public int solution(int[][] board, int[] aloc , int[] bloc){
            int answer = -1;

            n = board.length;
            m = board[0].length;

            visited = new boolean[n][m];
            dx = new int []{0, 0, 1, -1};
            dy = new int []{1, -1, 0, 0};

            return answer;
        }

//        1: A승리 0:B승리
    }

    static class Point{
        int x;
        int y;

        Point(int x, int y){
            this.x = x;
            this.y = y;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[][] board1 = {{1, 1, 1}, {1, 1, 1}, {1, 1, 1}};
        int[] aloc1 = {1,0};
        int[] block1 = {1,2};

        int[][] board2 = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        int[] aloc2 = {1,0};
        int[] block2 = {1,2};

        int[][] board3 = {{1, 1, 1, 1, 1}};
        int[] aloc3 = {0,0};
        int[] block3 = {0,4};

        int[][] board4 = {{1}};
        int[] aloc4 = {0,0};
        int[] block4 = {0,0};

        System.out.println(sol.solution(board1, aloc1, block1));
        System.out.println(sol.solution(board2, aloc2, block2));
        System.out.println(sol.solution(board3, aloc3, block3));
        System.out.println(sol.solution(board4, aloc4, block4));
    }
}
