package donguk.프로그래머스.동욱문제집.복습.주차3;

import java.util.HashSet;

public class NQueen {
    static class Solution{
        int answer;
        HashSet<Integer> usedY;
        HashSet<Integer> cross1;
        HashSet<Integer> cross2;
        public int solution(int n ){
            answer = 0;

            usedY = new HashSet<>();
            cross1 = new HashSet<>();
            cross2 = new HashSet<>();

            go(0, n);
            return answer;
        }

        private void go(int cnt, int n){
            if(cnt == n){
                answer++;
                return;
            }

            for(int i=0; i<n;i++){
                if(usedY.contains(i)) continue;
                if(cross1.contains(cnt+i)) continue;
                if(cross2.contains(cnt-i)) continue;

                usedY.add(i);
                cross1.add(cnt + i);
                cross2.add(cnt - i);

                go(cnt+1,n);

                usedY.remove(i);
                cross1.remove(cnt+i);
                cross2.remove(cnt-i);
            }
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        System.out.println(sol.solution(4));
    }
}
