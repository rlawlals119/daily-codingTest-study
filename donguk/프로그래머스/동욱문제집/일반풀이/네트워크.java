package donguk.프로그래머스.동욱문제집.일반풀이;

public class 네트워크 {
    static class Solution{
        boolean[] visited;
        public int solution(int n, int[][] computers){
            int answer = 0;
            visited = new boolean[n];

            for(int i=0; i<computers.length;i++){
                if(visited[i])
                    continue;
                answer++;
                go(i,computers);
            }
            return answer;
        }

        private void go (int start,int[][] computers){
            int[] list = computers[start];

            for(int i=0; i<list.length;i++){
                if(list[i] == 1){
                    if(visited[i])
                        continue;
                    if(i == start)
                        continue;
                    visited[i] = true;
                    go(i,computers);
                }
            }

        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int n1 =3;
        int[][]computers1 = {{1, 1, 0}, {1, 1, 0}, {0, 0, 1}};

        int n2= 3;
        int[][]computers2 = {{1, 1, 0}, {1, 1, 1}, {0, 1, 1}};

        System.out.println(sol.solution(n1,computers1));
        System.out.println(sol.solution(n2,computers2));

    }
}

