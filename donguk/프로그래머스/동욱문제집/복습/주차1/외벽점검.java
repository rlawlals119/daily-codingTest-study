package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.ArrayList;
import java.util.Arrays;

public class 외벽점검 {
    static class Solution{
        ArrayList<int[]> result;
        public int solution(int n, int[] w, int[] dist){
            int answer = Integer.MAX_VALUE;
            int total = w.length;

            result = new ArrayList<>();
            int[] weak = new int[total*2];

            for(int i= 0; i<w.length;i++){
                weak[i] = w[i];
                weak[i+total] = w[i]+n;
            }

            perm(0,new int[dist.length],dist,new boolean[dist.length]);

            for(int[] r : result){
                for(int i=0; i<w.length;i++){
                    int distIdx = 0;
                    int peopleNum = 1;

                    int startPoint = weak[i];
                    int endPoint = startPoint+r[distIdx];

                    for(int j=i; j<i+total;j++){
                        if(endPoint < weak[j]){
                            distIdx++;
                            peopleNum++;
                            if(distIdx>= r.length) break;
                            endPoint = weak[j]+r[distIdx];
                        }
                    }

                    if(distIdx < r.length)
                        answer= Math.min(answer,peopleNum);
                }
            }

            if(answer == Integer.MAX_VALUE)
                return -1;

            return answer;
        }

        private void perm(int cnt, int[]tmp,int[]dist,boolean[]visited){
            if(cnt == dist.length){
                int[] clone = tmp.clone();
                result.add(clone);
                return;
            }

            for(int i=0; i<dist.length; i++){
                if(visited[i])
                    continue;
                visited[i] = true;
                tmp[cnt] = dist[i];
                perm(cnt+1,tmp,dist,visited);
                visited[i] = false;
            }
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n1 =12;
        int[] weak1 ={1,5,6,10};
        int[] dist1 = {1,2,3,4};

        int n2 = 12;
        int[] weak2 = {1, 3, 4, 9, 10};
        int[] dist2 = {3, 5, 7};

        System.out.println(sol.solution(n1, weak1, dist1));
//        System.out.println(sol.solution(n2, weak2, dist2));
    }
}
