class Solution {
    public int bestClosingTime(String customers) {
        int n=customers.length();
        int penalty=0;
        int idx=0;
        for(int i=0;i<n;i++){
            char ch=customers.charAt(i);
            if(ch=='Y'){
                penalty++;
            }
        }
        int minPenalty=penalty;
        int j=0;
        while(j<n){
            
            char ch=customers.charAt(j);
            if(ch=='Y'){
                penalty--;
            }else{
                penalty++;
            }
            if(penalty<minPenalty){
                minPenalty=penalty;
                idx=j+1;
            }
            j++;
        }
        return idx;
    }
}