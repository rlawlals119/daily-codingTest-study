package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class 메뉴리뉴얼 {
    static class Solution{
        HashMap<String,Integer> dic;
        int maxValue;
        ArrayList<String> result;
        public String[] solution(String[] orders, int[] course){
            String[] answer ={};
            result = new ArrayList<>();

            for(int c : course){
                dic = new HashMap<>();
                maxValue = Integer.MIN_VALUE;

                for(String order : orders){
                    char[] orderArray = order.toCharArray();
                    Arrays.sort(orderArray);

                    String newOrder = new String(orderArray);
                    comb(0,0,c,new int[c],newOrder);
                }

                for(String key:dic.keySet()){
                    if(dic.get(key) == maxValue && maxValue>1)
                        result.add(key);
                }

            }

            result.sort(null);

            return result.toArray(new String[0]);
        }

        private void comb(int cnt, int start , int n , int[]tmp, String str){
            if(cnt == n){
                StringBuilder sb = new StringBuilder();
                for(int t : tmp)
                    sb.append(str.charAt(t));

                String key = sb.toString();
                dic.putIfAbsent(key,0);
                dic.put(key,dic.get(key)+1);

                maxValue = Math.max(maxValue,dic.get(key));

                return;
            }

            for(int i=start;i<str.length(); i++){
                tmp[cnt] = i;
                comb(cnt+1,i+1,n,tmp,str);
            }
        }

    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String[] orders1 = {"ABCFG", "AC", "CDE", "ACDE", "BCFG", "ACDEH"};
        int[] course1 = {2,3,4};

        String[] orders2 = {"ABCDE", "AB", "CD", "ADE", "XYZ", "XYZ", "ACD"};
        int[] course2 = {2,3,5};

        String[] orders3 = {"XYZ", "XWY", "WXA"};
        int[] course3 = {2,3,4};

        System.out.println(Arrays.toString(sol.solution(orders1, course1)));
        System.out.println(Arrays.toString(sol.solution(orders2, course2)));
        System.out.println(Arrays.toString(sol.solution(orders3, course3)));
    }

}
