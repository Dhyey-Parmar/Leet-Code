class Solution {
    public int secondHighest(String s) {
        int max=Integer.MIN_VALUE;
        int secondMax=Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                if(s.charAt(i)-'0'>max){
                    max=s.charAt(i)-'0';
                }
            }
        }
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                if(s.charAt(i)-'0'>secondMax &&s.charAt(i)-'0'!=max){
                    secondMax=s.charAt(i)-'0';
                }
            }
        }
        if(secondMax==Integer.MIN_VALUE) return -1;
        return secondMax;
    }
}