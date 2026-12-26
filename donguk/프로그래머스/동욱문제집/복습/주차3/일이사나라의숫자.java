package donguk.프로그래머스.동욱문제집.복습.주차3;

public class 일이사나라의숫자 {
    static class Solution{
        String answer;
        public String solution(int n){
            answer = "";
            go(n,new StringBuilder());
            return answer;
        }

        private void go ( int qou, StringBuilder sb){

            if(qou == 0){
                answer = sb.reverse().toString();
                return;
            }

            int remain = qou%3;
            qou = qou/3;

            if(remain == 0){
                qou = qou-1;
                remain = 4;
            }

            sb.append(remain);
            go(qou,sb);
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        System.out.println(sol.solution(1));
        System.out.println(sol.solution(2));
        System.out.println(sol.solution(3));
        System.out.println(sol.solution(4));
        System.out.println(sol.solution(5));
        System.out.println(sol.solution(6));
        System.out.println(sol.solution(7));
        System.out.println(sol.solution(8));
        System.out.println(sol.solution(9));
        System.out.println(sol.solution(10));

    }
}
