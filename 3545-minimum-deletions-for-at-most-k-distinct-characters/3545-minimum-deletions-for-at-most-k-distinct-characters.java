class Solution {
    public int minDeletion(String s, int k) {
        int ch[]=new int[26];
        for(int i=0;i<26;i++){
            ch[i]=0;
        }
        for(int i=0;i<s.length();i++){
            ch[s.charAt(i)-'a']+=1;
        }
        Arrays.sort(ch);
        int ans=0;
        for(int i=0;i<26-k;i++){
            ans+=ch[i];
        }
        return ans;
    }
}