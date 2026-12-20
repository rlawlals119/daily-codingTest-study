package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

public class 여행경로 {
    static class Solution{
        ArrayList<String> result;
        HashMap<String, ArrayList<Integer>> dic;
        public String[] solution(String[][] tickets){
            String[] answer = {};
            dic = new HashMap<>();
            result = new ArrayList<>();

            for(int i=0; i<tickets.length; i++){
                String[] ticket = tickets[i];
                dic.putIfAbsent(ticket[0],new ArrayList<>());
                dic.get(ticket[0]).add(i);
            }

            ArrayList<String> record = new ArrayList<>();
            record.add("ICN");
            go(0,"ICN",record,tickets,new HashSet<>());


            return result.toArray(new String[0]);
        }

        private void go(int cnt,String current , ArrayList<String>record, String[][]tickets, HashSet<Integer> visited){
            if(cnt == tickets.length){
                if(result.isEmpty()){
                    result = new ArrayList<>(record);
                    return;
                }

                for(int i=0; i<record.size(); i++){
                    int cmp = record.get(i).compareTo(result.get(i));
                    if(cmp == 0) continue;
                    if(cmp < 0) result = new ArrayList<>(record);
                    break;
                }
                return;
            }

            ArrayList<Integer> nextArray = dic.get(current);
            if(nextArray.isEmpty())
                return;

            for(int next:nextArray){
                if(visited.contains(next))
                    continue;

                visited.add(next);
                record.add(tickets[next][1]);

                go(cnt+1,tickets[next][1],record,tickets,visited);

                visited.remove(next);
                record.remove(record.size()-1);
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
