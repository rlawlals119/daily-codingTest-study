package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayList;

public class 외벽점검 {
    static class Solution{
        ArrayList<int[]> result;
        public int solution(int n, int[]weak,int[]dist){
            int answer = Integer.MAX_VALUE;
            result = new ArrayList<>();
            int weakCount = weak.length;
            int[] extended = new int[weakCount*2];

            for(int i=0;i<weakCount;i++){
                extended[i] = weak[i];
                extended[i+weakCount] = weak[i]+n;
            }

            perm(0,new boolean[dist.length],new int[dist.length],dist);

            for(int[] friends : result){
                for(int startIdx = 0; startIdx< weakCount;startIdx++){
                    int friendIdx = 0;
                    int friendCnt = 1;
                    int endPoint = extended[startIdx] + friends[friendIdx];

                    for(int i= startIdx; i<startIdx+weakCount; i++){
                        if(extended[i] > endPoint){
                            friendIdx++;
                            friendCnt++;
                            if(friendIdx>= friends.length) break;
                            endPoint = extended[i] + friends[friendIdx];
                        }
                    }

                    if(friendIdx < friends.length)
                        answer = Math.min(answer,friendCnt);
                }

            }

            if(answer==Integer.MAX_VALUE)
                return -1;

            return answer;
        }


        private void perm(int cnt, boolean[] visited,int[] tmp,int[] dist){
            if(cnt == dist.length){
                int[] clone = tmp.clone();
                result.add(clone);
                return;
            }

            for(int i=0;i<dist.length;i++){
                if(visited[i])
                    continue;

                visited[i] = true;
                tmp[cnt] = dist[i];
                perm(cnt+1,visited,tmp,dist);
                visited[i] = false;
            }
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n1 =12;
        int[] weak1 = new int[]{1,5,6,10};
        int[] dist1 = new int[] {1,2,3,4};

        int n2 =12;
        int[] weak2 = new int[]{1,3,4,9,10};
        int[] dist2 = new int[] {3,5,7};

//        System.out.println(sol.solution(n1,weak1,dist1));
        System.out.println(sol.solution(n2,weak2,dist2));
    }
}

