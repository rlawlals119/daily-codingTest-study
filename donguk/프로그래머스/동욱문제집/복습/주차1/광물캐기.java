package donguk.프로그래머스.동욱문제집.복습.주차1;

public class 광물캐기 {
    static class Solution{
        int answer;
        public int solution(int[] picks,String[] minerals){
            answer=Integer.MAX_VALUE;
            go(0,picks[0],picks[1],picks[2],minerals,0);
            return answer;
        }

        private void go (int start,int diaCnt, int ironCnt, int stoneCnt, String[] minerals,int fatigue){
            if(start>=minerals.length || diaCnt+ironCnt+stoneCnt == 0 ){
                answer = Math.min(answer,fatigue);
                return;
            }

            int endIdx = start+5;
            if(endIdx>=minerals.length)
                endIdx = minerals.length;

            if(diaCnt>=1){
                int newFatigue = fatigue;
                for(int i= start; i<endIdx; i++)
                    newFatigue+=1;

                go(start+5,diaCnt-1,ironCnt,stoneCnt,minerals,newFatigue);
            }

            if(ironCnt>=1){
                int newFatigue = fatigue;
                for(int i = start; i<endIdx ; i++){
                    if(minerals[i].equals("diamond"))
                        newFatigue+=5;
                    else
                        newFatigue+=1;
                }
                go(start+5,diaCnt,ironCnt-1,stoneCnt,minerals,newFatigue);
            }

            if(stoneCnt>=1){
                int newFatigue = fatigue;
                for(int i = start; i<endIdx ; i++){
                    if(minerals[i].equals("diamond"))
                        newFatigue+=25;
                    else if(minerals[i].equals("iron"))
                        newFatigue+=5;
                    else
                        newFatigue+=1;
                }
                go(start+5,diaCnt,ironCnt,stoneCnt-1,minerals,newFatigue);
            }
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();
        int[] picks1 ={1,3,2};
        String[] minerals1 = {"diamond", "diamond", "diamond", "iron", "iron", "diamond", "iron", "stone"};

        int[] picks2 ={0,1,1};
        String[] minerals2 = {"diamond", "diamond", "diamond", "diamond", "diamond", "iron", "iron", "iron", "iron", "iron", "diamond"};

        System.out.println(sol.solution(picks1, minerals1));
        System.out.println(sol.solution(picks2, minerals2));
    }
}
