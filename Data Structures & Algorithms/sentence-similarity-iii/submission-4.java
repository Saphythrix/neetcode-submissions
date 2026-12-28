class Solution {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {
        String[] word1=sentence1.split(" ");
        String[] word2=sentence2.split(" ");
        int prefix=0;
        int suffix=0;
        int i=0,j=0;
        while(i<word1.length && j<word2.length){
            if(word1[i].equals(word2[j])){
                prefix++;
                i++;
                j++;
                continue;
            }
            break;
        }
        int right1=word1.length-1,right2=word2.length-1;
        while(right1>=i && right2>=j ){
            if(word1[right1].equals(word2[right2])){
                suffix++;
                right1--;
                right2--;
                continue;
            }
            break;
        }
        if(suffix==0 && prefix==0){
            return false;
        }
        if(prefix+suffix==Math.min(word1.length,word2.length)){
            return true;
        }
        return false;
    }
}
