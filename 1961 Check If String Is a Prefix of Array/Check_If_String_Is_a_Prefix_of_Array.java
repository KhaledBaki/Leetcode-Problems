class Solution {
    public boolean isPrefixString(String s, String[] words) {
        String result = "";
        for(String word : words){
            result += word;
            if(result.compareTo(s) == 0){
                return true;
            }
        }
        return false;
    }
}
