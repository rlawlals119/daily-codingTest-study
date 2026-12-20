package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class 양궁대회 {
    static class Solution{
        int[] numbers = new int[] {0,1,2,3,4,5,6,7,8,9,10};
        int maxDiff;
        ArrayList<int[]> result;

        public int[] solution (int n, int[] info){
            int[] answer = new int[11];
            int[] tmp = new int[n];

            maxDiff = Integer.MIN_VALUE;
            result = new ArrayList<>();

            HashMap<Integer,Integer> peachDic = new HashMap<>();

            for(int i=0 ; i<11; i++){
                int key = 10-i;
                int value = info[i];
                peachDic.put(key,value);
            }

            comb(0,0,n , new int[n]);

            for(int[] r : result){
                int peachScore = 0;
                int lionScore = 0;

                HashMap<Integer, Integer> lionDic = new HashMap<>();

                for(int i=0; i<11; i++)
                    lionDic.put(i,0);

                for(int x: r){
                    lionDic.put(x,lionDic.get(x)+1);
                }


                for(int i = 10; i>=0 ; i--){
                    int lionArrow = lionDic.get(i);
                    int peachArrow = peachDic.get(i);

                    if(lionArrow>peachArrow)
                        lionScore +=i;
                    else if(peachArrow > 0)
                        peachScore += i;
                }

                if(lionScore>peachScore){
                    int diff = lionScore - peachScore;

                    if (diff>maxDiff){
                        maxDiff = diff;
                        tmp = r.clone();
                    }else if (diff == maxDiff){
                        int[] current = new int[11];
                        int[] previous = new int[11];

                        for(int x : r)
                            current[x]++;

                        for(int x: tmp)
                            previous[x]++;

                        for(int i=0; i<=10; i++){
                            if(current[i]>previous[i]){
                                tmp = r.clone();
                                break;
                            }else if (current[i]<previous[i])
                                break;
                        }
                    }
                }
            }

            if(maxDiff == Integer.MIN_VALUE)
                return new int[]{-1};

            for(int t : tmp){
                answer[10-t] = answer[10-t]+1;
            }


            return answer;
        }

        private void comb (int start,  int cnt ,int n, int[] tmp ){
            if(cnt == n){
                int[] clone = tmp.clone();
                result.add(clone);
                return;
            }

            for(int i = start; i<11; i++){
                tmp[cnt] = numbers[i];
                comb(i,cnt+1,n,tmp);
            }
        }
    }

    public static void main(String[] args) {
        Solution sol = new Solution();

        int n1 = 5;
        int n2 = 1;
        int n3 = 9;
        int n4 = 10;

        int[] info1 = {2,1,1,1,0,0,0,0,0,0,0};
        int[] info2 = {1,0,0,0,0,0,0,0,0,0,0};
        int[] info3 = {0,0,1,2,0,1,1,1,1,1,1};
        int[] info4 = {0,0,0,0,0,0,0,0,3,4,3};

        System.out.println(Arrays.toString(sol.solution(n1, info1)));
        System.out.println(Arrays.toString(sol.solution(n2, info2)));
        System.out.println(Arrays.toString(sol.solution(n3, info3)));
        System.out.println(Arrays.toString(sol.solution(n4, info4)));

    }
}
