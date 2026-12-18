class Solution {
    public int strStr(String haystack, String needle) {
        if(haystack.contains(needle)){
            for(int i=0; i<needle.length(); i++){
                return haystack.indexOf(needle);
            }          
        }
        return -1;
    }
}