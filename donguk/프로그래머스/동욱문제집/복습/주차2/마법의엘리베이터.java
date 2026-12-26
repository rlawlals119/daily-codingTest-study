package donguk.프로그래머스.동욱문제집.복습.주차2;

public class 마법의엘리베이터 {
    static class Solution{
        int answer;
        public int solution(int storey){
            answer=Integer.MAX_VALUE;
            String s = String.valueOf(storey);
            go(0,0,s,0);
            return answer;
        }

        private void go (int cnt, int step , String storey,int up ){
            if(cnt == storey.length()){
                if(up == 1)
                    step++;
                answer = Math.min(answer, step);
                return;
            }
            int cur = storey.charAt(storey.length()-cnt-1) -'0' + up;
            go(cnt+1,step+cur,storey,0);
            go(cnt+1,step+(10-cur),storey,1);
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        System.out.println(sol.solution(16));
        System.out.println(sol.solution(2554));
    }
}
