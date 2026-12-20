package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.ArrayList;
import java.util.Arrays;

public class 줄서는방법 {
    static class Solution{
        ArrayList<Integer> result;
        public int[] solution(int n, long k){
            result = new ArrayList<>();
            go(1,n,k);

            int[] answer = result.stream()
                    .mapToInt(x->x)
                    .toArray();
            return answer;
        }

        private void go(int i, int n, long k ){
            if(i == n){
                int newK = (int)k;
                result.add(newK+1);
                return;
            }

            int modular = factorial(n-i);
            if(modular == 1){
                result.add(1);
                go(i+1,n,k);
            }else{
                int quo = (int) k/modular;
                result.add(quo + 1);
                k = k%modular;
                go(i+1,n,k);
            }

        }

        private int factorial (int n){
            if(n<=1)
                return 1;
            return n*factorial(n-1);
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        System.out.println(Arrays.toString(sol.solution(3, 5)));
    }
}
