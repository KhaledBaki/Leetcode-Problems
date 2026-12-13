class Solution {
    public String replaceDigits(String s) {

        // converting s into a char array
        char[] word = s.toCharArray();

        // loop through the letters and increment by 2
        for(int i = 0; i < word.length - 1; i += 2){

            // shift
            word[i + 1] = shift(word[i], (int)word[i + 1] - '0');
        }

        // convert the char array back into a string
        return new String(word);
    }

    // helper shift method
    private char shift(char letter, int shiftBy){
        
        // get the ascii value of the letter
        int numberValue = letter;

        // add the shift to it
        numberValue += shiftBy;

        // returns the char associated with the char value
        return (char)numberValue;
    }
}
