package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

public class 퍼즐조각채우기 {
    static class Solution {
        ArrayList<ArrayList<int[]>> puzzle;
        ArrayList<ArrayList<int[]>> blank;

        public int solution(int[][] gameBoard, int[][] table) {
            int answer = 0;
            int n = table.length;

            puzzle = new ArrayList<>();
            blank = new ArrayList<>();

            // 1. 퍼즐 조각 추출
            findGroup(table, new boolean[n][n], 1, puzzle);

            // 2. 빈칸 추출
            findGroup(gameBoard, new boolean[n][n], 0, blank);

            // 3. 모든 퍼즐과 빈칸 정규화
            for (int i = 0; i < puzzle.size(); i++)
                puzzle.set(i, normalize(puzzle.get(i)));

            for (int i = 0; i < blank.size(); i++)
                blank.set(i, normalize(blank.get(i)));

            // 4. 퍼즐과 빈칸 비교
            boolean[] visited = new boolean[blank.size()];

            for (ArrayList<int[]> puz : puzzle) {

                for (int i = 0; i < blank.size(); i++) {
                    if (visited[i])
                        continue;

                    ArrayList<int[]> bla = blank.get(i);

                    if (puz.size() != bla.size())
                        continue;

                    ArrayList<int[]> rotated = puz;

                    // 5. 4방향 회전
                    for (int j = 0; j < 4; j++) {
                        if (check(rotated, bla)) {
                            answer += puz.size();
                            visited[i] = true;
                            break;
                        }

                        rotated = rotate(rotated);
                    }

                    if (visited[i])
                        break;
                }
            }

            return answer;
        }

        // BFS로 퍼즐과 빈칸 추출
        private void findGroup(int[][] board, boolean[][] visited,
                               int target, ArrayList<ArrayList<int[]>> result) {

            int n = board.length;
            int[] dx = {0, 0, 1, -1};
            int[] dy = {1, -1, 0, 0};

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (board[i][j] != target || visited[i][j])
                        continue;

                    ArrayDeque<int[]> q = new ArrayDeque<>();
                    ArrayList<int[]> group = new ArrayList<>();

                    q.add(new int[]{i, j});
                    group.add(new int[]{i, j});
                    visited[i][j] = true;

                    while (!q.isEmpty()) {
                        int[] current = q.poll();

                        int x = current[0];
                        int y = current[1];

                        for (int k = 0; k < 4; k++) {
                            int nx = x + dx[k];
                            int ny = y + dy[k];

                            if (nx < 0 || nx >= n || ny < 0 || ny >= n)
                                continue;

                            if (visited[nx][ny] || board[nx][ny] != target)
                                continue;

                            visited[nx][ny] = true;
                            q.add(new int[]{nx, ny});
                            group.add(new int[]{nx, ny});
                        }
                    }

                    result.add(group);
                }
            }
        }

        // 좌표 정규화
        private ArrayList<int[]> normalize(ArrayList<int[]> group) {
            ArrayList<int[]> result = new ArrayList<>();

            int minX = Integer.MAX_VALUE;
            int minY = Integer.MAX_VALUE;

            for (int[] pos : group) {
                minX = Math.min(minX, pos[0]);
                minY = Math.min(minY, pos[1]);
            }

            for (int[] pos : group) {
                result.add(new int[]{
                        pos[0] - minX,
                        pos[1] - minY
                });
            }

            return result;
        }

        // 시계 방향 90도 회전
        private ArrayList<int[]> rotate(ArrayList<int[]> group) {
            ArrayList<int[]> result = new ArrayList<>();

            for (int[] pos : group) {
                int x = pos[0];
                int y = pos[1];

                result.add(new int[]{y, -x});
            }

            return normalize(result);
        }

        // 두 그룹의 좌표가 완전히 일치하는지 확인
        private boolean check(ArrayList<int[]> puzzle, ArrayList<int[]> blank) {
            if (puzzle.size() != blank.size())
                return false;

            HashSet<String> set = new HashSet<>();

            for (int[] pos : blank)
                set.add(pos[0] + "," + pos[1]);

            for (int[] pos : puzzle) {
                String key = pos[0] + "," + pos[1];

                if (!set.contains(key))
                    return false;
            }

            return true;
        }
    }
}
