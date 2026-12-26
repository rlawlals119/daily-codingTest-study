package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.ArrayList;
import java.util.HashSet;

public class 불량사용자 {
    static class Solution{
        int answer;
        HashSet<ArrayList<String>> result;
        public int solution(String[] userId, String[] bannedId){
            answer = 0;
            result = new HashSet<>();

            go(0, new ArrayList<>(),new boolean[userId.length],userId, bannedId);

            answer = result.size();
            return answer;
        }

        private void go(int cnt, ArrayList<String> tmp, boolean[] visited, String[] userId, String[] bannedId) {

            if (cnt == bannedId.length) {
                ArrayList<String> clone =(ArrayList<String>)tmp.clone();
                clone.sort((a,b)->a.compareTo(b));
                result.add(clone);
                return;
            }

            String currentBannedId = bannedId[cnt];

            for (int i = 0; i < userId.length; i++) {
                if (visited[i])
                    continue;

                if (currentBannedId.length() != userId[i].length())
                    continue;

                boolean flag = false;
                for (int j = 0; j < currentBannedId.length(); j++) {
                    char bannedCh = currentBannedId.charAt(j);
                    char userIdCh = userId[i].charAt(j);

                    if (bannedCh == '*')
                        continue;

                    if (bannedCh != userIdCh) {
                        flag = true;
                        break;
                    }
                }

                if (!flag) {
                    visited[i] = true;
                    tmp.add(userId[i]);

                    go(cnt + 1, tmp, visited, userId, bannedId);

                    visited[i] = false;
                    tmp.remove(tmp.size()-1);
                }
            }

        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String[] userId1 = {"frodo", "fradi", "crodo", "abc123", "frodoc"};
        String[] bannedId1 = {"fr*d*", "abc1**"};

        String[] userId2 = {"frodo", "fradi", "crodo", "abc123", "frodoc"};
        String[] bannedId2 = {"*rodo", "*rodo", "******"};

        String[] userId3 = {"frodo", "fradi", "crodo", "abc123", "frodoc"};
        String[] bannedId3 = {"fr*d*", "*rodo", "******", "******"};

        System.out.println(sol.solution(userId1, bannedId1));
        System.out.println(sol.solution(userId2, bannedId2));
        System.out.println(sol.solution(userId3, bannedId3));
    }
}
