package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class 여행경로 {
    static class Solution {
        HashMap<String, ArrayList<Integer>> linkedList;
        ArrayList<String> result;
        public String[] solution(String[][] tickets){
            String[] answer;

            result = new ArrayList<>();
            linkedList = new HashMap<>();
            boolean[] visited = new boolean[tickets.length];

            for(int i = 0; i<tickets.length; i++){
                String[] ticket = tickets[i];
                String from = ticket[0];
                linkedList.putIfAbsent(from, new ArrayList<>());
                linkedList.get(from).add(i);
            }

            ArrayList<String> tmp = new ArrayList<>();
            tmp.add("ICN");
            go(0,"ICN",tmp,visited,tickets);

            answer = result.toArray(String[]::new);
            return answer;
        }

        private void go (int cnt,String current, ArrayList<String> tmp,boolean[]visited, String[][] tickets){
            if(cnt == tickets.length){
                if(result.isEmpty())
                    result = new ArrayList<>(tmp);
                else{
                    for(int i = 0 ; i<tmp.size(); i++){
                        int cmp = result.get(i).compareTo(tmp.get(i));
                        if(cmp<0) break;
                        if(cmp>0){
                            result = new ArrayList<>(tmp);
                            break;
                        }

                    }
                }
                return;
            }

            ArrayList<Integer> nextList = linkedList.get(current);
            if (nextList == null)
                return;

            for(int next :nextList){
                if(visited[next])
                    continue;

                visited[next] = true;
                tmp.add(tickets[next][1]);

                go(cnt+1, tickets[next][1], tmp, visited, tickets);

                visited[next] = false;
                tmp.remove(tmp.size() - 1);

            }

        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String[][] tickets1 = {{"ICN", "JFK"}, {"HND", "IAD"}, {"JFK", "HND"}};
        String[][] tickets2 = {{"ICN", "SFO"}, {"ICN", "ATL"}, {"SFO", "ATL"}, {"ATL", "ICN"}, {"ATL","SFO"}};

        System.out.println(Arrays.toString(sol.solution(tickets1)));
        System.out.println(Arrays.toString(sol.solution(tickets2)));
    }
}
