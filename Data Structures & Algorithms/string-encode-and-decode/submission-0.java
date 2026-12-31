class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb=new StringBuilder();
        for(String s:strs){
            sb.append(s.length()).append('#').append(s); 
        }
        return sb.toString();
    }

    public List<String> decode(String str) {

        List<String> ans=new ArrayList<>();
        int i=0,j=0;
        while(j<str.length()){
            char ch=str.charAt(j);
            if(ch=='#'){
                String num=str.substring(i,j);
                int idx=Integer.parseInt(num);
                String word=str.substring(j+1,j+idx+1);
                ans.add(word);
                j=j+idx+1;
                i=j;
                continue;
            }
            j++;
        }
        return ans;
    }
}
