package donguk.프로그래머스.동욱문제집.복습.주차2;

import java.util.HashSet;

public class 후보키 {
    static class Solution{
        HashSet<HashSet<Integer>> uniqueness;
        HashSet<HashSet<Integer>> minimality;
        HashSet<HashSet<Integer>> candidateKey;
        public int solution(String[][] relation){
            candidateKey = new HashSet<>();

            for(int i=1; i<relation[0].length+1;i++){
                uniqueness = new HashSet<>();
                minimality = new HashSet<>();

                for(String[] r: relation)
                    go(0,0,i,new int[i],r,relation);

                for(HashSet<Integer>uni:uniqueness){
                    boolean flag =false;

                    for(HashSet<Integer>candi : candidateKey){
                        if(uni.containsAll(candi)){
                            flag = true;
                            break;
                        }
                    }

                    if(!flag)
                        minimality.add(uni);
                }

                for(HashSet<Integer> mini: minimality)
                    candidateKey.add(mini);
            }

            return candidateKey.size();
        }

        private void go(int start, int cnt, int n,int[] tmp,String[] r,String[][] relation){
            if(cnt == n){
                HashSet<String> set = new HashSet<>();

                for(int i=0; i<relation.length; i++){
                    String[] row = relation[i];
                    StringBuilder sb = new StringBuilder();

                    for(int t: tmp)
                        sb.append(row[t]).append("/");

                    String key = sb.toString();
                    set.add(key);
                }

                if(set.size() == relation.length){
                    HashSet<Integer> s = new HashSet<>();
                    for (int t : tmp)
                        s.add(t);

                    uniqueness.add(s);
                }
                return;
            }

            for(int i = start ; i <r.length;i++){
                tmp[cnt] = i;
                go(i+1,cnt+1,n,tmp,r,relation);
            }

        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String[][] relation1 = {
                {"100","ryan","music","2"},
                {"200","apeach","math","2"},
                {"300","tube","computer","3"},
                {"400","con","computer","4"},
                {"500","muzi","music","3"},
                {"600","apeach","music","2"}
        };

        System.out.println(sol.solution(relation1));

    }
}
