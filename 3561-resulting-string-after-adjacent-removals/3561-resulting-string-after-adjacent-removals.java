class Solution {
    public String resultingString(String s) {
        StringBuilder currString =new StringBuilder(s);
        int i=0;
        while(i < currString.length() - 1){
            if(Math.abs(currString.charAt(i) - currString.charAt(i + 1)) == 1
            ||
            Math.abs(currString.charAt(i) - currString.charAt(i + 1)) == 25){
                currString=currString.delete(i,i+2);
                if (i > 0) {
                i--;
                }
            }else{
                i++;
            }
        }
        return currString.toString();    
    }
}