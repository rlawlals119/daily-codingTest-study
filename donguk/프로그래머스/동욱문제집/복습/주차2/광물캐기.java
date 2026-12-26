package donguk.프로그래머스.동욱문제집.복습.주차2;

public class 광물캐기 {
    static class Solution{
        int answer;
        public int solution(int[] picks, String[] minerals){
            answer = Integer.MAX_VALUE;
            go(picks,0,0,minerals);
            return answer;
        }

        private void go (int[] picks,int startIdx, int fatigue,String[]minerals){
            if(picks[0]+picks[1]+picks[2] == 0 || startIdx>=minerals.length){
                answer = Math.min(answer,fatigue);
                return;
            }

            int endIdx = startIdx+5;
            if(endIdx >minerals.length)
                endIdx = minerals.length;

            if(picks[0]>=1){
                int tmp = 0;
                for(int i=startIdx; i<endIdx; i++)
                    tmp++;
                picks[0] -=1;
                go(picks,endIdx,fatigue+tmp,minerals);
                picks[0] +=1;

            }if (picks[1]>=1){
                int tmp = 0;
                for(int i=startIdx; i<endIdx; i++){
                    if(minerals[i].equals("diamond"))
                        tmp+=5;
                    else
                        tmp++;
                }
                picks[1] -=1;
                go(picks,endIdx,fatigue+tmp,minerals);
                picks[1] +=1;
            }if(picks[2]>=1){
                int tmp = 0;
                for(int i=startIdx; i<endIdx; i++){
                    if(minerals[i].equals("diamond"))
                        tmp+=25;
                    else if(minerals[i].equals("iron"))
                        tmp+=5;
                    else
                        tmp++;
                }

                picks[2] -=1;
                go(picks,endIdx,fatigue+tmp,minerals);
                picks[2] +=1;
            }

        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[] picks1 = {1,3,2};
        String[] minerals1 = {"diamond", "diamond", "diamond", "iron", "iron", "diamond", "iron", "stone"};

        int[] picks2 = {0,1,1};
        String[] minerals2 = {"diamond", "diamond", "diamond", "diamond", "diamond", "iron", "iron", "iron", "iron", "iron", "diamond"};

        System.out.println(sol.solution(picks1, minerals1));
        System.out.println(sol.solution(picks2, minerals2));
    }
}
