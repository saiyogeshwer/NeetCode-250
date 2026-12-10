
class Solution {
    public String mergeAlternately(String word1, String word2) {
        StringBuilder s=new StringBuilder();
        int n=0;
        for(int i=0;i<Math.min(word1.length(),word2.length());i++){
            s.append(word1.charAt(i));
            n++;
            s.append(word2.charAt(i));
            
        }        
        if(word1.length()>word2.length()){
            
            s.append(word1.substring(word2.length(),word1.length()));
        }
        else{
            s.append(word2.substring(word1.length(),word2.length()));
        }
        return s.toString();
    }
}
