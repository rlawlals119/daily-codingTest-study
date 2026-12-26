package donguk.프로그래머스.동욱문제집.복습.주차2;

import java.util.HashSet;

public class 소수찾기 {
    static class Solution{
        HashSet<Integer> dic;
        public int solution(String numbers){
            int answer = 0;
            int max = 10000001;
            dic = new HashSet<>();
            boolean[] isNotPrime = new boolean[max];

            isNotPrime[0] = true;
            isNotPrime[1] = true;

            for(int i= 2; i< (int)(Math.sqrt(max) +1 ); i++ ){
                for(int j = i*i; j<max; j = j+i)
                    isNotPrime[j] = true;
            }

            for(int i=1; i<numbers.length()+1; i++)
                perm(0, i,new StringBuilder(), new boolean[numbers.length()], numbers);


            for(Integer x :dic){
                if(!isNotPrime[x])
                    answer++;
            }

            return answer;
        }

        private void perm(int cnt, int r , StringBuilder sb, boolean[] visited, String numbers){
            if(cnt == r){
                dic.add(Integer.parseInt(sb.toString()));
                return;
            }


            for(int i = 0 ; i<numbers.length(); i++){
                if(visited[i])
                    continue;

                visited[i] = true;
                sb.append(numbers.charAt(i));

                perm(cnt + 1, r, sb, visited, numbers);

                visited[i] = false;
                sb.deleteCharAt(sb.length() - 1);
            }

        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        System.out.println(sol.solution("17"));
        System.out.println(sol.solution("011"));
    }
}
