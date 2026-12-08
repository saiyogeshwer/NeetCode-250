


class Solution {
    public boolean validPalindrome(String s) {
        boolean notdone=true;
        int start=0;
        int end=s.length()-1;
        while(start<end){
            if(s.charAt(start)==s.charAt(end)){
                start++;
                end--;
            }
            else if(notdone){
                notdone=false;
                int temps=start;
                int tempe=end-1;
                boolean valid=true;
                while(temps<tempe){
                    if(s.charAt(temps)!=s.charAt(tempe)){
                        valid=false;
                        break;
                    }
                    temps++;
                    tempe--;
                }
                if(valid) return true;
                start++;
            }
                
            
            else{
                return false;
            }
        }
        return true;
    }
}
