package donguk.프로그래머스.동욱문제집.복습.주차1;

public class 마법의엘리베이터 {
    static int answer;
    static class Solution{
        public int solution(int storey){
            answer = Integer.MAX_VALUE;
            int tmp = storey;
            int cnt = 0;

            while(tmp!=0){
                tmp = tmp/10;
                cnt++;
            }

            go(1,storey,0,cnt);
            return answer;
        }

        private void go(int cnt, int storey,int step,int n){
            if(cnt == n){
                int modular = (int)(Math.pow(10,cnt));
                int tmp = storey/modular;
                step +=tmp;
                answer = Math.min(step+tmp,answer);
                return;
            }

            int modular = (int) (Math.pow(10,cnt));
            int target = storey%modular%10;
            int base = 10*(cnt-1);

            int num1 = storey + (10-target)*base;
            int num2 = storey - (target)*base;

            go(cnt+1,num1,step+(10-target),n);
            go(cnt+1,num2,step+target,n);
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        System.out.println(sol.solution(16));
        System.out.println(sol.solution(2554));
    }
}
