class Solution {
    public int mostWordsFound(String[] sentences) {
        int max = 0;
        for(String sentence : sentences){
            int spaces = 0;
            for(int i = 0; i < sentence.length(); i++){
                if( sentence.charAt(i) == ' ')
                    spaces += 1;
            }
            if(spaces > max)
                max = spaces;
        }
        return max + 1;
    }
}
