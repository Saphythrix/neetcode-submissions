class Solution {
    public int[] finalPrices(int[] prices) {
        ArrayList<Integer> res=new ArrayList<>();
        for(int i=0;i<prices.length;i++){
            boolean flag=false;
            for(int j=i+1;j<prices.length;j++){
                if(prices[j]<=prices[i]){
                    int disc=prices[i]-prices[j];
                    res.add(disc);
                    flag=true;
                    break;
                }
            }
            if(!flag){
                res.add(prices[i]);
            }
        }
        int ans[]=new int[res.size()];
        for(int i=0;i<res.size();i++){
            ans[i]=res.get(i);
        }
        return ans;
    }
}
