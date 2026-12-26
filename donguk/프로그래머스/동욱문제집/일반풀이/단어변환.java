package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayList;
import java.util.HashMap;

public class 단어변환 {
    static class Solution{
        HashMap<String, ArrayList<String>> dic;
        HashMap<String,Boolean> visited;
        int answer;
        public int solution(String begin, String target, String[] words){
            answer = 0;
            dic = new HashMap<>();
            visited= new HashMap<>();
            boolean stop = true;

            for(String w : words){
                dic.putIfAbsent(w,new ArrayList<>());
                visited.putIfAbsent(w,false);
                if(w.equals(target))
                    stop = false;
            }

            if(stop)
                return 0;

            dic.putIfAbsent(begin, new ArrayList<>());
            visited.putIfAbsent(begin,false);

            for(String w: words){
                if(compare(begin,w)){
                    dic.get(begin).add(w);
                    dic.get(w).add(begin);
                }
            }

            comb(0,0,new int [2],words);

            dfs(0,begin,target);
            return answer ;
        }

        private void dfs(int cnt, String current , String target){
            if(current.equals(target)){
                answer = cnt;
                return;
            }

            ArrayList<String> nextList = dic.get(current);

            for(String next : nextList){
                if(visited.get(next))
                    continue;
                visited.put(next,true);
                dfs(cnt+1,next,target);
                visited.put(next,false);
            }

        }

        private void comb(int cnt, int start,int[] tmp, String[] words){
            if(cnt == 2){
                int firstIdx = tmp[0];
                int secondIdx = tmp[1];

                if(compare(words[firstIdx], words[secondIdx])){
                    String first = words[firstIdx];
                    String second = words[secondIdx];

                    dic.get(first).add(second);
                    dic.get(second).add(first);
                }
                return;
            }

            for( int i = start ; i<words.length; i++){
                tmp[cnt] = i;
                comb(cnt+1,i+1,tmp,words);
            }
        }


        private boolean compare(String first , String second){
            if(first.length() != second.length()) return false;
            int diff = 0;

            for(int i = 0 ; i<first.length(); i++){
                char firstChar = first.charAt(i);
                char secondChar = second.charAt(i);

                if(firstChar != secondChar)
                    diff++;

                if(diff>=2)
                    return false;
            }

            return true;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String begin1 = "hit";
        String target1 = "cog";
        String[] words1 = {"hot","dot","dog","lot","log","cog"};

        String begin2 = "hit";
        String target2 = "cog";
        String[] words2 = {"hot","dot","dog","lot","log"};

        System.out.println(sol.solution(begin1, target1, words1));
        System.out.println(sol.solution(begin2, target2, words2));

    }
}


