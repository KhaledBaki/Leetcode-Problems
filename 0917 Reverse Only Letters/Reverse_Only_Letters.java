class Solution {
    public String reverseOnlyLetters(String s) {
        int leftPointer = 0;
        int rightPointer = s.length() - 1;
        char[] ch = s.toCharArray();

        while(leftPointer < rightPointer){
            char a = ch[leftPointer];
            char b = ch[rightPointer];

            if(canSwap(a) && canSwap(b)){
                char temp = a;
                ch[leftPointer] = b;
                ch[rightPointer] = temp;
                leftPointer++;
                rightPointer--;
            }
            if(!canSwap(a)){
                leftPointer++;
            }
            if(!canSwap(b)){
                rightPointer--;
            }
        }
        
        return new String(ch);
    }

    private boolean canSwap(char a){
        
        // range 1: 65 - 90
        // range 2: 97 - 122

        // ASCII Values
        int aValue = (int) a;
        return ((a >= 65 && a <= 90) || (a >= 97 && a <= 122));
    }
}
