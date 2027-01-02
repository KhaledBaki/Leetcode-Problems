class Solution {
    public int secondHighest(String s) {
        char[] ch = s.toCharArray();
        int largest = -1;
        int secondLargest = -1;
        for(int i = 0; i < ch.length; i++){
            if(isNumber(ch[i])){
                int term = Character.getNumericValue(ch[i]);
                if (term > largest){
                    int l = largest;
                    largest = term;
                    if (l > secondLargest){
                        secondLargest = l;
                    }
                }
                else if (term < largest && term > secondLargest){
                    secondLargest = term;
                }
            }
        }
        return secondLargest;
    }
    public boolean isNumber(char ch){
        int ascii = (int) ch;
        return ascii <= 57 && ascii >= 48;
    }
}
