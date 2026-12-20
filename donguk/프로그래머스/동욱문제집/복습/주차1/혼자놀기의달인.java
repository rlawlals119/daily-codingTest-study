package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.ArrayDeque;
import java.util.ArrayList;

public class 혼자놀기의달인 {
    static class Solution{
        int answer;
        public int solution(int[] cards){
            answer = Integer.MIN_VALUE;
            int maxNum = Integer.MIN_VALUE;

            ArrayDeque<Integer> q = new ArrayDeque<>();
            ArrayList<Integer> result = new ArrayList<>();

            for(int x: cards)
                maxNum = Math.max(maxNum,x);


            boolean[] visited = new boolean[maxNum+1];
            visited[0] = true;

            for(int start: cards){
                if(visited[start])
                    continue;

                visited[start] = true;
                int cnt = 1;
                q.add(start);

                while(!q.isEmpty()){
                    int current = q.poll();

                    int next = cards[current-1];

                    if(!visited[next]){
                        visited[next] = true;
                        q.add(next);
                        cnt++;
                    }
                }
                result.add(cnt);
            }

            if(result.size() == 1)
                return 0;

            comb(0,0,result,new int[2]);

            return answer;
        }

        private void comb(int cnt,int start, ArrayList<Integer> result , int[] tmp){
            if(cnt == 2){
              int x = tmp[0] *tmp[1];
              System.out.println(x);
              answer = Math.max(x,answer);
              return;
            }

            for(int i=start;i<result.size();i++){
                tmp[cnt] = result.get(i);
                comb(cnt+1,i+1,result,tmp);
            }

        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[] cards = {8,6,3,7,2,5,1,4};

        System.out.println(sol.solution(cards));
    }
}
