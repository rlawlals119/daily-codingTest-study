package donguk.프로그래머스.동욱문제집.일반풀이;


import java.util.ArrayList;

import java.util.HashMap;

public class 모두0으로만들기 {
    static class Solution{
        HashMap<Integer, ArrayList<Integer>> linkedList;
        long answer;
        public long solution(int[] a , int[][] edges){
            answer = 0;
            linkedList = new HashMap<>();

            for(int[] edge : edges){
                int from = edge[0];
                int to = edge[1];

                linkedList.putIfAbsent(from,new ArrayList<>());
                linkedList.putIfAbsent(to, new ArrayList<>());

                linkedList.get(from).add(to);
                linkedList.get(to).add(from);
            }

            long x = go(-1, 0, a);

            return x == 0 ? answer: -1;
        }

        private long go(int parent, int current, int[] a) {
            if (linkedList.get(current).size() == 1 && linkedList.get(current).get(0) == parent) {
                answer += Math.abs((long) a[current]);
                return a[current];
            }

            ArrayList<Integer> nextList = linkedList.get(current);
            long tmp = a[current];

            for (int next : nextList) {
                if (next == parent)
                    continue;
                tmp += go(current, next, a);
            }

            answer += Math.abs(tmp);

            return tmp;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[] a1 = {-5,0,2,1,2};
        int[][] edges1 = {{0,1},{3,4},{2,3},{0,3}};

        int[] a2 = {0,1,0};
        int[][] edges2 = {{0,1},{1,2}};


        System.out.println(sol.solution(a1, edges1));
        System.out.println(sol.solution(a2, edges2));
    }
}
