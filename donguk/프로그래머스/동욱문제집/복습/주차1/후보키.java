package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.ArrayList;
import java.util.HashSet;

public class 후보키 {
    static class Solution{
        int answer;
        ArrayList<HashSet<Integer>> key;
        ArrayList<HashSet<Integer>> record;
        public int solution(String[][] relation){
            answer = 0;
            key = new ArrayList<>();

            for(int i=1; i<relation[0].length+1;i++){
                record = new ArrayList<>();

                youIll(0,0,i,new int[i],relation);

                for(HashSet<Integer> r: record)
                    choiSo(r);
            }

            return answer;
        }

        private void choiSo(HashSet<Integer> current){

            for(HashSet<Integer> r : key)
                if(current.containsAll(r))
                    return;

            answer++;
            key.add(current);
        }


        private void youIll(int cnt, int start,int n, int[]tmp, String[][] relation){
            if(cnt == n){
                HashSet<String> check = new HashSet<>();

                for(String[] r : relation){
                    StringBuilder sb = new StringBuilder();
                    for(int t : tmp)
                        sb.append(r[t]).append("/");
                    check.add(sb.toString());
                }

                if(check.size() == relation.length){
                    HashSet<Integer> tmpSet = new HashSet<>();
                    for(int t: tmp)
                        tmpSet.add(t);
                    record.add(tmpSet);
                }

                return;
            }

            for(int i=start; i<relation[0].length;i++){
                tmp[cnt] = i;
                youIll(cnt+1,i+1,n,tmp,relation);
            }
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String[][] relation1 = {
                 {"100","ryan","music","2"}
                ,{"200","apeach","math","2"}
                ,{"300","tube","com1er","3"}
                ,{"400","con","computer","4"}
                ,{"500","muzi","music","3"}
                ,{"600","apeach","music","2"}
        };

        System.out.println(sol.solution(relation1));
    }
}
