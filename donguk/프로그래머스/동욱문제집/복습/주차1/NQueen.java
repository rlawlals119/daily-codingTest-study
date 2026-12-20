package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.HashSet;

public class NQueen {
    static class Solution{
        HashSet<Integer> usedY;
        HashSet<Integer> cross1;
        HashSet<Integer> cross2;
        int answer;
        public int solution(int n){

            answer = 0;
            usedY = new HashSet<>();
            cross1 = new HashSet<>();
            cross2 = new HashSet<>();

            go(0,n);
            return answer;
        }

        public void go (int x, int n) {
            if (x == n) {
                answer++;
                return;
            }

            for(int y= 0; y<n; y++){
                int cr1 = x-y;
                int cr2 = x+y;

                if(usedY.contains(y) || cross1.contains(cr1) || cross2.contains(cr2))
                    continue;

                usedY.add(y);
                cross1.add(cr1);
                cross2.add(cr2);

                go(x+1, n);

                usedY.remove(y);
                cross1.remove(cr1);
                cross2.remove(cr2);
            }
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n = 4;

        System.out.println(sol.solution(n));
    }
}
