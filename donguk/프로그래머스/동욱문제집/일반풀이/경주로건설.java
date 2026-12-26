package donguk.프로그래머스.동욱문제집.일반풀이;

public class 경주로건설 {
    static class Solution{
        int[][] board;
        int answer;
        boolean[][] visited;
        int[] dx = new int[]{0, 0, 1, -1};
        int[] dy = new int[]{1, -1, 0, 0};

        public int solution(int[][] boards){
            answer = Integer.MAX_VALUE;
            board = boards;
            visited = new boolean[board.length][board[0].length];

            Point cur = new Point(0, 0);
            Point target = new Point(board.length-1,board[0].length-1);

            go(cur,target,0,-1);

            return answer;
        }

        private void go(Point cur, Point target, int money , int pre){
            if(cur.equals(target)){
                answer = Math.min(answer,money);
                return;
            }

            if(pre == -1){
                for(int k = 0; k<4; k++){
                    int nx = cur.x+dx[k];
                    int ny = cur.y+dy[k];

                    if((0<=nx && nx< board.length) && (0<= ny && ny<board[0].length)){
                        if(!visited[nx][ny] && board[nx][ny] == 0){
                            Point newPoint = new Point(nx,ny);
                            visited[nx][ny] = true;
                            go(newPoint,target,money+100,k);
                            visited[nx][ny] = false;
                        }
                    }
                }
            }else{
                for(int k = 0; k<4; k++){
                    int nx = cur.x+dx[k];
                    int ny = cur.y+dy[k];

                    if((0<=nx && nx< board.length) && (0<= ny && ny<board[0].length)){
                        if(!visited[nx][ny] && board[nx][ny] == 0){
                            if(k == pre){
                                Point newPoint = new Point(nx,ny);
                                visited[nx][ny] = true;
                                go(newPoint,target,money+100,k);
                                visited[nx][ny] = false;
                            }else{
                                Point newPoint = new Point(nx,ny);
                                visited[nx][ny] = true;
                                go(newPoint,target,money+600,k);
                                visited[nx][ny] = false;
                            }
                        }
                    }
                }
            }
        }
    }
    static class Point{
        int x ;
        int y ;

        Point(int x, int y ){
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o){
            if(o == null || getClass() != o.getClass()) return false;
            Point point = (Point) o;
            return x == point.x && y == point.y;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[][] board1 = {{0,0,0},{0,0,0},{0,0,0}};
        int[][] board2 = {{0,0,0,0,0,0,0,1},{0,0,0,0,0,0,0,0},{0,0,0,0,0,1,0,0},{0,0,0,0,1,0,0,0},{0,0,0,1,0,0,0,1},{0,0,1,0,0,0,1,0,},{0,1,0,0,0,1,0,0},{1,0,0,0,0,0,0,0}};
        int[][] board3 = {{0,0,1,0},{0,0,0,0},{0,1,0,1},{1,0,0,0}};
        int[][] board4 = {{0,0,0,0,0,0},{0,1,1,1,1,0},{0,0,1,0,0,0},{1,0,0,1,0,1},{0,1,0,0,0,1},{0,0,0,0,0,0}};

        System.out.println(sol.solution(board1));
        System.out.println(sol.solution(board2));
        System.out.println(sol.solution(board3));
        System.out.println(sol.solution(board4));
    }
}
