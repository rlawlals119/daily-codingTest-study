package donguk.프로그래머스.동욱문제집.복습.주차2;

import java.util.ArrayList;
import java.util.HashMap;

public class 전력망둘로나누기 {
    static class Solution{
        HashMap<Integer,Integer> dic;
        HashMap<Integer, ArrayList<Integer>> linkedList;
        public int solution(int n, int[][]wires){
            int answer = Integer.MAX_VALUE;
            linkedList = new HashMap<>();
            dic = new HashMap<>();

            for(int i=0; i<n; i++){
                dic.putIfAbsent(i+1,0);
                linkedList.putIfAbsent(i + 1, new ArrayList<>());
            }

            for(int[] wire : wires){
                int from = wire[0];
                int to = wire[1];

                linkedList.get(from).add(to);
                linkedList.get(to).add(from);
            }

            go(-1,wires[0][0]);

            for(int key :dic.keySet()){
                int tmp =  Math.abs(n- dic.get(key)*2);
                answer = Math.min(answer,tmp);
            }

            return answer;
        }

        private int go(int parent, int current){
            if(linkedList.get(current).size()== 1 && linkedList.get(current).get(0) == parent){
                dic.put(current,1);
                return 1;
            }

            ArrayList<Integer> nextList = linkedList.get(current);

            int tmp = 0;
            for(int next : nextList){
                if(next == parent)
                    continue;
                tmp += go(current,next);
            }

            tmp++;
            dic.put(current,tmp);

            return tmp;
        }


    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n1 = 9;
        int[][] wires1 = {{1,3},{2,3},{3,4},{4,5},{4,6},{4,7},{7,8},{7,9}};

        int n2 = 4;
        int[][] wires2 = {{1,2},{2,3},{3,4}};

        int n3 = 7;
        int[][] wires3 = {{1,2},{2,7},{3,7},{3,4},{4,5},{6,7}};


        System.out.println(sol.solution(n1, wires1));
        System.out.println(sol.solution(n2, wires2));
        System.out.println(sol.solution(n3, wires3));
    }
}
