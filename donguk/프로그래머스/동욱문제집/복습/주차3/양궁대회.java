package donguk.프로그래머스.동욱문제집.복습.주차3;

import java.util.ArrayList;
import java.util.Arrays;

public class 양궁대회 {
    static class Solution{
        int[] info;
        ArrayList<Integer> result;
        int maxDiff;
        public int[] solution(int n, int[] inf){
            int[] answer;
            maxDiff = Integer.MIN_VALUE;
            info = inf;
            result = new ArrayList<>();
            go(0, n, new ArrayList<>());
            if(maxDiff==Integer.MIN_VALUE)
                return new int[] {-1};
            answer = result.stream()
                    .mapToInt(x->x)
                    .toArray();
            return answer;
        }

        private void go (int cnt , int n, ArrayList<Integer> record){
            if(cnt==info.length){
                int lionScore = 0;
                int peachScore = 0;
                ArrayList<Integer>tmp = new ArrayList<>(record);

//                화살이 남은 경우 -> 0에다 다 몰아준다
                if(n!=0){
                    tmp.set(tmp.size()-1,tmp.get(tmp.size()-1)+n);
                }

                for(int i=0; i<info.length;i++){
                    int lionArrow = tmp.get(i);
                    int peachArrow = info[i];

                    if(lionArrow>peachArrow)
                        lionScore+=info.length-i-1;
                    else if(peachArrow!=0)
                        peachScore +=info.length-i-1;
                }

                if(lionScore>peachScore){
                    int diff = lionScore-peachScore;
                    if(result.isEmpty() || diff>maxDiff){
                        result = tmp;
                        maxDiff = diff;
                        return;
                    }

                    if(diff == maxDiff){
                        for(int i=info.length-1; i>=0; i--){
                            int t = tmp.get(i);
                            int r = result.get(i);

                            if(t>r){
                                result = tmp;
                                break;
                            }else if(t<r){
                                break;
                            }
                        }
                    }
                }
                return;
            }

//            지는 경우
            record.add(0);
            go(cnt + 1, n, record);
            record.remove(record.size()-1);

//            이기는 경우
            if(n>info[cnt]){
                record.add(info[cnt]+1);
                go(cnt+1,n-info[cnt]-1,record);
                record.remove(record.size()-1);
            }

        }
    }
    public static void main(String[] args){
        Solution sol = new Solution();

        int n1= 5;
        int[] info1 = {2,1,1,1,0,0,0,0,0,0,0};

        int n2 = 1;
        int[] info2 = {1,0,0,0,0,0,0,0,0,0,0};

        int n3 = 9;
        int[] info3 = {0,0,1,2,0,1,1,1,1,1,1};

        int n4 = 10;
        int[] info4 = {0,0,0,0,0,0,0,0,3,4,3};

        System.out.println(Arrays.toString(sol.solution(n1, info1)));
        System.out.println(Arrays.toString(sol.solution(n2, info2)));
        System.out.println(Arrays.toString(sol.solution(n3, info3)));
        System.out.println(Arrays.toString(sol.solution(n4, info4)));

    }
}
