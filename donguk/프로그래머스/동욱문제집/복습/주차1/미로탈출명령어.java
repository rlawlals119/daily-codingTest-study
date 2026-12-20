package donguk.프로그래머스.동욱문제집.복습.주차1;

public class 미로탈출명령어 {
    static class Solution {
        StringBuilder result;
        int[] dx;
        int[] dy;

        public String solution(int n, int m, int x, int y, int r, int c, int k) {
            String answer = "";

            Point current = new Point(x - 1, y - 1);
            Point goal = new Point(r - 1, c - 1);
            result = new StringBuilder();

            dx = new int[]{1, 0, 0, -1};
            dy = new int[]{0, -1, 1, 0};

            int minDist = Math.abs(current.x - goal.x) + Math.abs(current.y - goal.y);

            if (k - minDist < 0 || k - minDist % 2 == 1)
                return "impossible";

            go(0, k, n, m, new StringBuilder(), current, goal);

            if (result.isEmpty())
                return "impossibe";

            return answer.toString();
        }


        private boolean go(int cnt, int target, int n, int m, StringBuilder sb, Point current, Point goal) {
            int remain = target - cnt;
            int dist = Math.abs(current.x - goal.x) + Math.abs(current.y - goal.y);

            if (remain < dist)
                return false;

            if (cnt == target) {
                if (current.equals(target)) {
                    result = sb;
                    return true;
                }
                return false;
            }

            for (int k = 0; k < 4; k++) {
                int nx = current.x + dx[k];
                int ny = current.y + dy[k];

                if ((0 <= nx && nx < n) && (0 <= ny && ny < m)) {
                    if (k == 0) {
                        Point next = new Point(nx, ny);
                        if (go(cnt + 1, target, n, m, sb.append('d'), next, goal))
                            return true;
                        sb.deleteCharAt(sb.length() - 1);
                    } else if (k == 1) {
                        Point next = new Point(nx, ny);
                        if (go(cnt + 1, target, n, m, sb.append('l'), next, goal))
                            return true;
                        sb.deleteCharAt(sb.length() - 1);
                    } else if (k == 2) {
                        Point next = new Point(nx, ny);
                        if (go(cnt + 1, target, n, m, sb.append('r'), next, goal))
                            return true;
                        sb.deleteCharAt(sb.length() - 1);
                    } else {
                        Point next = new Point(nx, ny);
                        if (go(cnt + 1, target, n, m, sb.append('u'), next, goal))
                            return true;
                        sb.deleteCharAt(sb.length() - 1);
                    }
                }

            }
            return false;
        }
    }

    static class Point{
        int x ;
        int y ;

        Point(int x, int y){
            this.x = x;
            this.y =y;
        }

        @Override
        public boolean equals(Object o){
            if(o== null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }

    }

    public static void main(String[] args){
        Solution sol = new Solution();

        System.out.println(sol.solution(3, 4, 2, 3, 3, 1, 5));
        System.out.println(sol.solution(2, 2, 1, 1, 2, 2, 2));
        System.out.println(sol.solution(3, 3, 1, 2, 3, 3, 4));
    }
}
