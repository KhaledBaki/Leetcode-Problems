class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        char[] s = stones.toCharArray();
        int numJewels = 0;
        for(int i = 0; i < s.length; i++){
            if(jewels.indexOf(s[i]) != -1){
                numJewels++;
            }
        }
        return numJewels;
    }
}
