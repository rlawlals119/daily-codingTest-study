package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class 전력망둘로나누기 {
    static class Solution{
        Map<Integer,Integer> dic;
        Map<Integer, ArrayList<Integer>> linkedList;
        public int solution(int n, int[][]wires){
            int answer = Integer.MAX_VALUE;
            dic = new HashMap<>();
            linkedList = new HashMap<>();

            for(int i=1; i<n+1; i++){
                dic.putIfAbsent(i,0);
                linkedList.putIfAbsent(i,new ArrayList<>());
            }

            for(int[] w : wires){
                int from = w[0];
                int to = w[1];

                linkedList.get(from).add(to);
                linkedList.get(to).add(from);
            }


            go(-1,2); // 나중에 current 2로 변경

            for(int key:dic.keySet()){

                int tmp = Math.abs(n-dic.get(key)*2);
                answer = Math.min(tmp,answer);
            }

            return answer;
        }

        private int go (int parent , int current){
            ArrayList<Integer> nextNodes = linkedList.get(current);

            if(nextNodes.size() == 1 && nextNodes.get(0) == parent){
                dic.put(current,1);
                return 1;
            }


            int tmp = 0;
            for(int next : nextNodes){
                if(next == parent)
                    continue;

                tmp+= go(current,next);
            }
            tmp++;
            dic.put(current,tmp);
            return tmp;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n1= 9;
        int[][] wires1 ={{1,3},{2,3},{3,4},{4,5},{4,6},{4,7},{7,8},{7,9}};

        int n2= 4;
        int[][] wires2 ={{1,2},{2,3},{3,4}};

        int n3= 7;
        int[][] wires3 ={{1,2},{2,7},{3,7},{3,4},{4,5},{6,7}};

        System.out.println(sol.solution(n1,wires1));
        System.out.println(sol.solution(n2,wires2));
        System.out.println(sol.solution(n3,wires3));
    }
}
