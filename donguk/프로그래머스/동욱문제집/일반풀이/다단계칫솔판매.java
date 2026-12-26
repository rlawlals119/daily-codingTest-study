package donguk.프로그래머스.동욱문제집.일반풀이;

import java.util.Arrays;
import java.util.HashMap;

public class 다단계칫솔판매 {
    static class Solution{
        HashMap<String,String> linkedList;
        HashMap<String,Integer> dic;
        public int[] solution(String[] enroll, String[] referral,String[] seller, int[] amount){
            int[] answer = new int[enroll.length];
            linkedList = new HashMap<>();
            dic = new HashMap<>();

//            10*4
            for(int i = 0 ; i<enroll.length; i++){
                linkedList.put(enroll[i],referral[i]);
                dic.put(enroll[i],0);
            }


//            10 * 5 * 4;
//            내 생각엔 그 횟수로 해야할듯 1 미만 되는 횟수
            for(int i=0; i<seller.length; i++){
                int money = amount[i] * 100 ;
                int n = -1;

                while(money!=0){
                    money /= 10;
                    n++;
                }

                go(0, n, seller[i], amount[i] * 100);
            }

            for(int i = 0 ; i<enroll.length; i++){
                answer[i] = dic.get(enroll[i]);
            }

            return answer;
        }

        private void go (int cnt , int n , String current, int money){
            if(current.equals("-"))
                return;

            if(cnt == n ){
                dic.put(current,dic.get(current)+money);
                return;
            }


            int nineMoney = 0;
            int tenPercentMoney = (int) (money * 0.1);

            if(tenPercentMoney < 1){
                nineMoney = money;
            }else{
                nineMoney = money - tenPercentMoney;
            }

            dic.put(current,dic.get(current)+nineMoney);

            go(cnt+1,n,linkedList.get(current),tenPercentMoney);

        }
    }

    public static void main(String[] args){
        Solution sol = new Solution();

        String[] enroll1 = {"john", "mary", "edward", "sam", "emily", "jaimie", "tod", "young"};
        String[] referral1 = {"-", "-", "mary", "edward", "mary", "mary", "jaimie", "edward"};
        String[] seller1 = {"young", "john", "tod", "emily", "mary"};
        int[] amount1 = {12, 4, 2, 5, 10};

        String[] enroll2 = {"john", "mary", "edward", "sam", "emily", "jaimie", "tod", "young"};
        String[] referral2 = {"-", "-", "mary", "edward", "mary", "mary", "jaimie", "edward"};
        String[] seller2 = {"sam", "emily", "jaimie", "edward"};
        int[] amount2 = {2, 3, 5, 4};


        System.out.println(Arrays.toString(sol.solution(enroll1, referral1, seller1, amount1)));
        System.out.println(Arrays.toString(sol.solution(enroll2, referral2, seller2, amount2)));
    }

}
