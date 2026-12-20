package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.Objects;

public class 미로탈출명령어 {
    static class Solution {
        StringBuilder result;
        int[] dx = {};
        int[] dy = {};

        public String solution(int n, int m, int x, int y, int r, int c, int k) {

            dx = new int[]{1,0,0,-1};   // d, l, r, u
            dy = new int[]{0,-1,1,0};

            Point startPoint = new Point(x-1,y-1);
            Point targetPoint = new Point(r-1,c-1);
            result = new StringBuilder();

            int minDist = Math.abs(startPoint.x - targetPoint.x) + Math.abs(startPoint.y - targetPoint.y);

            if (k < minDist)
                return "impossible";
            if ((k - minDist) % 2 == 1)
                return "impossible";

            int cnt = 0;

            go(cnt,k,n,m,new StringBuilder(), startPoint, targetPoint);
            if(result.isEmpty())
                return "impossible";
            return result.toString();
        }

        private boolean go (int cnt, int target, int n, int m , StringBuilder sb, Point current, Point targetPoint){
            int remain = target - cnt;
            int dist = Math.abs(current.x - targetPoint.x) + Math.abs(current.y - targetPoint.y);
            if(dist > remain)                                                  // 남은 이동으로 못 감 → 더 볼 필요 없음
                return false;

            if(cnt == target){
                if(current.equals(targetPoint)){
                    result = sb;
                    return true;
                }
                return false;
            }
            if(cnt>target)
                return false;

            for(int k=0; k<4; k++){
                int nx = current.x+dx[k];
                int ny = current.y+dy[k];

                if( (0<= nx && nx<n) && (0<= ny && ny <m) ){
                    if(k ==0){
                        Point next = new Point(nx,ny);
                        if(go(cnt+1,target,n,m,sb.append('d'),next,targetPoint))
                            return true;
                        sb.deleteCharAt(sb.length()-1);
                    }else if(k==1){
                        Point next = new Point(nx,ny);
                        if(go(cnt+1,target,n,m,sb.append('l'),next,targetPoint))
                            return true;
                        sb.deleteCharAt(sb.length()-1);
                    }else if(k==2){
                        Point next = new Point(nx,ny);
                        if(go(cnt+1,target,n,m,sb.append('r'),next,targetPoint))
                            return true;
                        sb.deleteCharAt(sb.length()-1);
                    }else{
                        Point next = new Point(nx,ny);
                        if (go(cnt+1,target,n,m,sb.append('u'),next,targetPoint))
                            return true;
                        sb.deleteCharAt(sb.length()-1);
                    }
                }
            }
            return false;
        }

        static class Point{
            int x;
            int y;

            Point (int x, int y){
                this.x = x;
                this.y = y;
            }

            @Override
            public boolean equals(Object o){
                if(o == null || getClass() != o.getClass()) return false;
                Point point = (Point) o;
                return point.x == x && point.y == y;
            }

            @Override
            public int hashCode() {
                return Objects.hash(x, y);
            }
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        System.out.println(sol.solution(3,4,2,3,3,1,5));  // dllrl
        System.out.println(sol.solution(2,2,1,1,2,2,2));  // dr
        System.out.println(sol.solution(3,3,1,2,3,3,4));  // impossible
    }
}