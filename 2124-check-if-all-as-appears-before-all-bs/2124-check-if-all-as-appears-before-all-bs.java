class Solution {
    public boolean checkString(String s) {
        if(s.indexOf('b')==-1||s.indexOf('a')==-1) return true;
        
        if(s.indexOf('b')<s.lastIndexOf('a')){
            return false;
        }
        return true;
    }
}