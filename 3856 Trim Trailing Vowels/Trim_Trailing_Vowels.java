class Solution {
    public String trimTrailingVowels(String s) {
        String vowels = "aeiou";
        int flag = 0;
        for (int i = s.length() - 1; i >= 0; i--){
            if (vowels.indexOf(s.charAt(i)) == -1){
                flag = i + 1;
                break;
            }
        }
        String trim = "";
        for (int i = 0; i < flag; i++){
            trim += s.charAt(i);
        }
        return trim;
    }
}
