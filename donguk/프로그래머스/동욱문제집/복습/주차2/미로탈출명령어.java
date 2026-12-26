package donguk.프로그래머스.동욱문제집.복습.주차2;

public class 미로탈출명령어 {
    static class Solution{
        int[] dx = new int[]{1,0,0,-1};
        int[] dy = new int[] {0,-1,1,0};
        String answer;
        public String solution(int n, int m, int x, int y, int r, int c, int k){
            answer = "";

            Point current = new Point(x-1,y-1);
            Point target = new Point(r - 1, c - 1);

            int minDist = Math.abs(current.x - target.x) + Math.abs(current.y - target.y);

            if(k<minDist)
                return "impossible";

            if((k-minDist)%2 == 1)
                return "impossible";

            if(!go(0, n, m, new StringBuilder(), current, target, k))
                return "impossible";

            return answer;
        }

        private boolean go(int cnt,int n, int m , StringBuilder sb, Point current, Point target , int k){
            int remain = k-cnt;
            int distance = Math.abs(current.x - target.x) + Math.abs(current.y - target.y);

            if(remain<distance || (remain-distance)%2 == 1)
                return false;


            if(cnt == k){
                if(current.equals(target)){
                    answer = sb.toString();
                    return true;
                }

                return false;
            }


            for(int t = 0; t<4; t++){
                int nx = current.x + dx[t];
                int ny = current.y + dy[t];

                if((0<=nx && nx < n) && (0<= ny && ny< m)){
                    switch(t){
                        case 0:{
                            sb.append("d");
                            break;
                        }
                        case 1 :{
                            sb.append("l");
                            break;
                        }
                        case 2: {
                            sb.append("r");
                            break;
                        }
                        case 3: {
                            sb.append("u");
                            break;
                        }
                        default:
                            break;
                    }

                    Point newPoint = new Point(nx,ny);

                    if(go(cnt + 1, n, m, sb, newPoint, target, k))
                        return true;
                    sb.deleteCharAt(sb.length() - 1);
                }
            }
            return false;
        }
    }
    static class Point{
        int x;
        int y;
        Point(int x, int y){
            this.x = x;
            this.y = y;
        }

        @Override
        public boolean equals(Object o ){
            if(o == null || getClass() != o.getClass()) return false;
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
