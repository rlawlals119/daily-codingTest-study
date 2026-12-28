package donguk.프로그래머스.동욱문제집.복습.주차2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class 메뉴리뉴얼 {
    static class Solution{
        HashMap<String,Integer> dic;
        int maxLength;
        public String[] solution(String[] orders, int[]course){
            String[] answer = {};
            ArrayList<String> result = new ArrayList<>();

            for(int c: course){
                dic = new HashMap<>();
                maxLength = Integer.MIN_VALUE;

                for(String order:orders){
                    char[] tmp = order.toCharArray();
                    Arrays.sort(tmp);
                    String newOrder = new String(tmp);

                    comb(0, 0, c, newOrder, new StringBuilder());
                }

                for(String key :dic.keySet()){
                    if(dic.get(key)== maxLength)
                        result.add(key);
                }
            }

            result.sort((a,b)->a.compareTo(b));
            answer = result.toArray(new String[0]);

            return answer;
        }

        public void comb(int cnt,int start, int n, String order,StringBuilder sb){
            if(cnt == n){
                String key = sb.toString();
                dic.putIfAbsent(key, 0);
                dic.put(key, dic.get(key) + 1);

                maxLength = Math.max(maxLength, dic.get(key));
                return;
            }

            for(int i=start; i<order.length();i++){
                sb.append(order.charAt(i));
                comb(cnt+1,i+1,n,order,sb);
                sb.deleteCharAt(sb.length()-1);
            }
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String[] orders1 = {"ABCFG", "AC", "CDE", "ACDE", "BCFG", "ACDEH"};
        int[] course1 = {2, 3, 4};

        String[] orders2 = {"ABCDE", "AB", "CD", "ADE", "XYZ", "XYZ", "ACD"};
        int[] course2 = {2, 3, 5};

        String[] orders3 = {"XYZ", "XWY", "WXA"};
        int[] course3 = {2, 3, 4};

        System.out.println(Arrays.toString(sol.solution(orders1, course1)));
//        System.out.println(Arrays.toString(sol.solution(orders2, course2)));
//        System.out.println(Arrays.toString(sol.solution(orders3, course3)));
    }
}
