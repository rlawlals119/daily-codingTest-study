package donguk.프로그래머스.동욱문제집.복습.주차1;

import java.util.Arrays;

public class 쿼드압축후개수세기 {
    static class Solution{
        static int zeroCnt;
        static int oneCnt;
        public int[] solution (int[][] arr){
            int[] answer = {};
            int width = arr.length;
            zeroCnt=0;
            oneCnt=0;

            go(0,0,width,arr);
            return new int[] {zeroCnt,oneCnt};
        }

        private int go (int x, int y, int width,int[][] arr){
            if(width == 1){
                if(arr[x][y] == 0){
                    zeroCnt++;
                    return 0;
                }else{
                    oneCnt++;
                    return 1;
                }
            }

            int tmp = go(x,y,width/2,arr)
                    + go(x+width/2,y,width/2,arr)
                    + go(x,y+width/2,width/2,arr)
                    + go(x+width/2 , y+width/2 , width/2 , arr);

            if(tmp == 0)
                zeroCnt = zeroCnt-3;
            else if(tmp == width*width)
                oneCnt = oneCnt -3;

            return tmp;
        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        int[][] arr1={{1,1,0,0},
                {1,0,0,0},
                {1,0,0,1},
                {1,1,1,1}};

        int[][] arr2={{1,1,1,1,1,1,1,1},
                {0,1,1,1,1,1,1,1},
                {0,0,0,0,1,1,1,1},
                {0,1,0,0,1,1,1,1},
                {0,0,0,0,0,0,1,1},
                {0,0,0,0,0,0,0,1},
                {0,0,0,0,1,0,0,1},
                {0,0,0,0,1,1,1,1}};

        System.out.println(Arrays.toString(sol.solution(arr1)));
        System.out.println(Arrays.toString(sol.solution(arr2)));
    }
}
