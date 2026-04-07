class Solution {
    public int maxProfit(int[] prices) {
        int num=prices[0];
        int f=0;
        for(int i=1;i<prices.length;i++){
            if(num>prices[i]){
                num=prices[i];
            }
            f=Math.max(f,prices[i]-num);
        }
        return f;
        

        
    }
}