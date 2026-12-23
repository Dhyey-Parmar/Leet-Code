class Solution {
    public long appealSum(String s) {
            int lastseen[]=new int[26];
            for(int k=0;k<26;k++){
                lastseen[k]=-1;
            }
        long count=0;
        int prev=-1;
        for(int i=0;i<s.length();i++){
            prev=lastseen[s.charAt(i)-'a'];
            count+=(long)(i-prev)*(s.length()-i);
            lastseen[s.charAt(i)-'a']=i;
        }
        return count;
    }
}