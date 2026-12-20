package donguk.프로그래머스.동욱문제집.복습.주차1;

public class 일이사나라의숫자 {
    static class Solution{
        public String solution(int n){
            StringBuilder sb = new StringBuilder();
            while(n!=0){
                int remainder = n%3;
                n = n/3;

                if(remainder == 0){
                    n = n-1;
                    remainder = 4;
                }
                sb.append(remainder);
            }
            return sb.reverse().toString();
        }
    }

    public static void main(String[]args){
        Solution sol = new Solution();

        System.out.println(sol.solution(1));
        System.out.println(sol.solution(2));
        System.out.println(sol.solution(3));
        System.out.println(sol.solution(4));
    }

}
