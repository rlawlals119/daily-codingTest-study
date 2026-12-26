package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

public class 퍼즐조각채우기 {
    static class Solution{
        public int solution(int[][] gameBoard,int[][] table){
            int answer = 0;

            ArrayList<ArrayList<int[]>> puzzleList = findPuzzle(table);
            ArrayList<ArrayList<int[]>> blankList = findBlank(gameBoard);
            boolean[] visited = new boolean[blankList.size()];

            puzzleList = normalize(puzzleList);
            blankList = normalize(blankList);

            for(ArrayList<int[]> puzzle : puzzleList){

                for(int i = 0 ; i<blankList.size(); i++){
                    if(visited[i])
                        continue;

                    if(puzzle.size() != blankList.get(i).size())
                        continue;

                    if(check(puzzle,blankList.get(i))){
                        visited[i] = true;
                        answer += puzzle.size();
                        break;
                    }
                }

            }

            return answer;
        }

        private boolean check(ArrayList<int[]> puzzleGroup, ArrayList<int[]> blankGroup){
            boolean result = true;

            if(puzzleGroup.size() != blankGroup.size())
                return false;

            for(int i = 0 ; i<4 ; i++){
                result = true;
                for(int j = 0; j<puzzleGroup.size(); j++ ){
                    int[] puzzlePoint = puzzleGroup.get(j);
                    int[] blankPoint = blankGroup.get(j);

                    if(!Arrays.equals(puzzlePoint,blankPoint)){
                        result = false;
                        break;
                    }
                }

                if(result)
                    break;
                else
                    puzzleGroup = rotate(puzzleGroup);
            }
            return result;
        }

        private ArrayList<int[]> rotate(ArrayList<int[]> group){
            ArrayList<int[]> result = new ArrayList<>();

            for(int[] point : group){
                int x = point[0];
                int y = point[1];

                result.add(new int[]{y, -x});
            }

            return normalizeGroup(result);
        }

        private ArrayList<int[]> normalizeGroup(ArrayList<int[]> group) {
            int minX = Integer.MAX_VALUE;
            int minY = Integer.MAX_VALUE;

            ArrayList<int[]> result = new ArrayList<>();

            for (int[] point : group) {
                minX = Math.min(minX, point[0]);
                minY = Math.min(minY, point[1]);
            }

            for (int[] point : group) {
                result.add(new int[]{
                        point[0] - minX,
                        point[1] - minY
                });
            }

            result.sort((a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);
            return result;
        }

        private ArrayList<ArrayList<int[]>> normalize(ArrayList<ArrayList<int[]>> groupList){
            ArrayList<ArrayList<int[]>> result = new ArrayList<>();
            for(ArrayList<int[]> group : groupList){
                result.add(normalizeGroup(group));
            }
            return result;
        }

        private ArrayList<ArrayList<int[]>> findPuzzle(int[][] table) {
            int n = table.length;
            int[] dx = {0, 0, 1, -1};
            int[] dy = {1, -1, 0, 0};

            ArrayList<ArrayList<int[]>> result = new ArrayList<>();
            boolean[][] visited = new boolean[n][n];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (visited[i][j])
                        continue;
                    if (table[i][j] == 0)
                        continue;

                    ArrayList<int[]> puzzleGroup = new ArrayList<>();
                    ArrayDeque<int[]> q = new ArrayDeque<>();

                    visited[i][j] = true;
                    q.add(new int[]{i, j});
                    puzzleGroup.add(new int[]{i, j});

                    while (!q.isEmpty()) {
                        int[] current = q.pop();
                        int x = current[0];
                        int y = current[1];

                        for (int k = 0; k < 4; k++) {
                            int nx = x + dx[k];
                            int ny = y + dy[k];

                            if ((0 <= nx && nx < n) && (0 <= ny && ny < n)) {
                                if (table[nx][ny] == 1 && !visited[nx][ny]) {
                                    puzzleGroup.add(new int[]{nx, ny});
                                    visited[nx][ny] = true;
                                    q.add(new int[]{nx, ny});
                                }
                            }
                        }
                    }

                    result.add(puzzleGroup);
                }
            }
            return result;
        }

        private ArrayList<ArrayList<int[]>> findBlank(int[][] gameBoard){
            int n = gameBoard.length;
            int[] dx = {0, 0, 1, -1};
            int[] dy = {1, -1, 0, 0};

            ArrayList<ArrayList<int[]>> result = new ArrayList<>();
            boolean[][] visited = new boolean[n][n];

            for(int i= 0; i<n; i++){
                for(int j= 0 ; j<n; j++){
                    if(visited[i][j])
                        continue;
                    if(gameBoard[i][j] == 1)
                        continue;

                    ArrayList<int[]> blankGroup = new ArrayList<>();
                    ArrayDeque<int[]> q = new ArrayDeque<>();

                    visited[i][j] = true;
                    q.add(new int[]{i, j});
                    blankGroup.add(new int[]{i, j});

                    while(!q.isEmpty()){
                        int[] current = q.pop();
                        int x = current[0];
                        int y = current[1];

                        for(int k = 0 ; k <4 ; k++){
                            int nx = x + dx[k];
                            int ny = y + dy[k];

                            if ((0 <= nx && nx < n) && (0 <= ny && ny < n)) {
                                if(gameBoard[nx][ny] == 0 && !visited[nx][ny]){
                                    blankGroup.add(new int[]{nx,ny});
                                    visited[nx][ny] = true;
                                    q.add(new int[]{nx, ny});
                                }
                            }
                        }
                    }

                    result.add(blankGroup);
                }
            }

            return result;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[][] gameBoard1 = {{1,1,0,0,1,0},{0,0,1,0,1,0},{0,1,1,0,0,1},{1,1,0,1,1,1},{1,0,0,0,1,0},{0,1,1,1,0,0}};
        int[][] table1 = {{1,0,0,1,1,0},{1,0,1,0,1,0},{0,1,1,0,1,1},{0,0,1,0,0,0},{1,1,0,1,1,0},{0,1,0,0,0,0}};

        int[][] gameBoard2 = {{0,0,0},{1,1,0},{1,1,1}};
        int[][] table2 = {{1,1,1},{1,0,0},{0,0,0}};

        System.out.println(sol.solution(gameBoard1, table1));
//        System.out.println(sol.solution(gameBoard2, table2));
    }
}
