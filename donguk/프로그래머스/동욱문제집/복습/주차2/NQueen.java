package donguk.프로그래머스.동욱문제집.복습.주차2;

import java.util.HashSet;

public class NQueen {
    static class Solution{
        HashSet<Integer> usedY;
        HashSet<Integer> upCross;
        HashSet<Integer> downCross;
        int answer;
        public int solution(int n){
            answer = 0;

            usedY = new HashSet<>();
            upCross = new HashSet<>();
            downCross = new HashSet<>();

            go(0,n);
            return answer;
        }

        private void go (int cnt, int n){
            if(cnt == n){
                answer++;
                return;
            }

            for(int y=0; y<n ; y++){
                int cross1 = cnt + y;
                int cross2 = cnt - y;

                if(usedY.contains(y))
                    continue;
                if(upCross.contains(cross1))
                    continue;
                if(downCross.contains(cross2))
                    continue;

                usedY.add(y);
                upCross.add(cross1);
                downCross.add(cross2);

                go(cnt+1,n);

                usedY.remove(y);
                upCross.remove(cross1);
                downCross.remove(cross2);

            }
        }

    }

    public static void main(String[] args){
        Solution sol = new Solution();

        System.out.println(sol.solution(4));
    }
}
