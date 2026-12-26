package donguk.프로그래머스.동욱문제집.복습.주차3;

import java.util.ArrayList;
import java.util.Arrays;

public class 줄서는방법 {
    static class Solution{
        ArrayList<Integer> numbers;
        public int[] solution(int n , long k){
            int[] answer = {};
            numbers = new ArrayList<>();
            for (int i = 1; i < n + 1; i++)
                numbers.add(i);

            return go(0,new int[n],n,k);
        }

        private int[] go(int cnt, int[] answer, int n , long k ){
            if(n == 2){
                int tmp = (int) (k % 2);
                if(tmp == 0){
                    answer[cnt] = numbers.get(1);
                    answer[cnt+1] = numbers.get(0);
                }else{
                    answer[cnt] = numbers.get(0);
                    answer[cnt+1] = numbers.get(1);
                }
                return answer;
            }

            long modular = factorial(n-1);
            int qou = (int) (k/modular);
            long remain = k%modular;

            if(remain == 0){
                qou -=1;
                remain = modular;
            }


            answer[cnt] = numbers.get(qou);
            numbers.remove(qou);
            go(cnt + 1, answer, n - 1, remain);
            return answer;
        }

        private long factorial(int n){
            if(n<=1)
                return 1;
            return factorial(n-1) * n;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        System.out.println(Arrays.toString(sol.solution(4, 7)));
    }
}
