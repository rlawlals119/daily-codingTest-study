package donguk.프로그래머스.동욱문제집.복습.주차2;

import java.util.ArrayList;
import java.util.Arrays;

public class 줄서는방법 {
    static class Solution{
        int[] answer;
        int length;
        public int[] solution(int n, long k){
            answer = new int[n];
            length = n;

            ArrayList<Integer> numbers = new ArrayList<>();
            for(int i=1;i<n+1;i++)
                numbers.add(i);
            go(n,k,numbers);
            return answer;
        }

        private void go(int n, long k , ArrayList<Integer> numbers){
            if(n==2 && k== 1){
                answer[length-n] = numbers.get(0);
                answer[length-n+1] = numbers.get(1);
                return;
            }

            numbers.sort((a,b)->a-b);

            int modular = factorial(n-1);
            int qou = (int) (k/modular);
            int remain =(int)(k%modular);

            answer[length-n] = numbers.get(qou);
            numbers.remove(qou);
            go(n-1,remain,numbers);
        }

        private int factorial(int n){
            if(n<=1)
                return 1;
            return n*factorial(n-1);
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        System.out.println(Arrays.toString(sol.solution(3,5)));
    }
}
