package donguk.프로그래머스.동욱문제집.복습.주차2;

import java.util.Arrays;

public class 양궁대회 {
    static class Solution{
        int maxDiff;
        int[] answer;
        public int[] solution(int n, int[] info){
            answer = new int[11];
            maxDiff = Integer.MIN_VALUE;

            go(n, 0, info, new int[11]);

            if(maxDiff == Integer.MIN_VALUE)
                return new int[]{-1};

            return answer;
        }

        private void go(int n ,int cnt, int[]info, int[] tmp){
            if(n==0 || cnt == 11){

                if(n>0)
                    tmp[10] +=n;

                int lionTotal=0;
                int peachTotal=0;

                for(int i=0; i<11; i++){
                    int score = 10-i;

                    int peachArrow = info[i];
                    int lionArrow = tmp[i];

                    if(lionArrow>peachArrow)
                        lionTotal += score;
                    else if(peachArrow>0)
                        peachTotal += score;
                }

                if(lionTotal>peachTotal){
                    int diff = lionTotal - peachTotal;

                    if(maxDiff<diff){
                        maxDiff = diff;
                        answer = tmp.clone();
                    }else if(maxDiff == diff){
                        for(int i=10; i>=0; i--){
                            int a = answer[i];
                            int t = tmp[i];
                            if(a<t){
                                answer = tmp.clone();
                                break;
                            }else if(a>t)
                                break;
                        }
                    }
                }

                if(n>0)
                    tmp[10] -=n;

                return;
            }


            int peachArrow = info[cnt];
            if(n>peachArrow){
                tmp[cnt] = peachArrow+1;
                go(n-(peachArrow+1), cnt+1,info,tmp);
            }
                tmp[cnt] = 0;
                go(n,cnt+1,info,tmp);

        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n1 = 5;
        int[] info1 = {2,1,1,1,0,0,0,0,0,0,0};

        int n2 = 1;
        int[] info2 = {1,0,0,0,0,0,0,0,0,0,0};

        int n3 = 9;
        int[] info3 = {0,0,1,2,0,1,1,1,1,1,1};

        int n4 = 10;
        int[] info4 = {0,0,0,0,0,0,0,0,3,4,3};

        System.out.println(Arrays.toString(sol.solution(n1,info1)));
//        System.out.println(Arrays.toString(sol.solution(n2,info2)));
//        System.out.println(Arrays.toString(sol.solution(n3,info3)));
//        System.out.println(Arrays.toString(sol.solution(n4,info4)));
    }
}
