class Solution {
    public int firstMatchingIndex(String s) {
        for(int i=0; i<s.length(); i++){
            char ch1 = s.charAt(i);
            char ch2 = s.charAt(s.length()-i-1);
            if(ch1==ch2) return i; 
        }
        return -1;
    }
}