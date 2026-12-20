package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.HashSet;

public class 소수찾기 {
    static class Solution{
        HashSet<Integer> numberSet;
        public int solution(String numbers){
            int answer = 0;
            int maxNum = Integer.MIN_VALUE;
            numberSet = new HashSet<>();
            for(int i=1;i<numbers.length()+1; i++){
                perm(0,i,numbers,new StringBuilder(),new boolean[numbers.length()]);
            }

            for(int x: numberSet){
                maxNum = Math.max(maxNum,x);
            }

            boolean[] isNotPrime = new boolean[maxNum+1];
            isNotPrime[0] = true;
            isNotPrime[1] = true;

            for(int i=2; i< (int) (Math.sqrt(maxNum)+1); i++){
                for(int j = i*i; j<maxNum+1; j = j+i)
                    isNotPrime[j] = true;
            }

            for(int x: numberSet){
                if(!isNotPrime[x])
                    answer++;
            }

            return answer;
        }

        private void perm(int cnt, int r , String numbers, StringBuilder sb,boolean[] visited){
            if(cnt == r){
                int number = Integer.parseInt(sb.toString());
                numberSet.add(number);
                return;
            }

            for(int i=0;i<numbers.length(); i++){
                if(visited[i])
                    continue;
                visited[i] = true;
                sb.append(numbers.charAt(i));
                perm(cnt+1,r,numbers,sb,visited);
                visited[i] = false;
                sb.deleteCharAt(sb.length()-1);
            }
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String numbers1 = "17";
        String numbers2= "011";

        System.out.println(sol.solution(numbers1));
        System.out.println(sol.solution(numbers2));
    }
}
