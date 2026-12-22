import java.util.HashMap;
import java.util.Stack;
import java.util.LinkedList;

class Solution {

    // Using a hash map to store the corresponding hex values
    HashMap<String, String> map = new HashMap();
    
    // Stack is used to get the order of the bits MSB to LSB
    Stack<String> stack = new Stack<>();


    public String toHex(int num) {

        // This is an edge case and it is when we have a max integer, we do this to deal with overflow
        if (num == -2147483648){
            return "80000000";
        }

        // another base case
        if (num == 0) {
            return "0";
        }

        // loading up the map
        map.put("0000", "0");
        map.put("0001", "1");
        map.put("0010", "2");
        map.put("0011", "3");
        map.put("0100", "4");
        map.put("0101", "5");
        map.put("0110", "6");
        map.put("0111", "7");
        map.put("1000", "8");
        map.put("1001", "9");
        map.put("1010", "a");
        map.put("1011", "b");
        map.put("1100", "c");
        map.put("1101", "d");
        map.put("1110", "e");
        map.put("1111", "f");

    
        String result = "";

        // check to see if it is negative
        boolean negative = false;
        if(num < 0){
            negative = true;
            num *= -1;
        }

        // get the 32 bit binary equivalent
        toBinary(num);
        String binary32 = popStack();
        
        // if it is negative we can get the twos complement
        if(negative){
            binary32 = twosComplement(binary32);
        }

        // parse the 32 bit number 4 bits at a time
        for(int i = 0; i < 32; i += 4){
            result += map.get(binary32.substring(i, i + 4));
        }

        // trim out the leading zeros
        char[] resArr = result.toCharArray();
        boolean firstNonZero = false;
        int pointer = 0;
        for(int i = 0; i < resArr.length; i++){
            if(resArr[i] != '0'){
                break;
            }
            pointer = i + 1;
        }
        return result.substring(pointer); 
    }

    // this helper method gets the 32 bit representation of a number
    private void toBinary(int num){
        for (int i = 0; i < 32; i++){
            int rem = num % 2;
            stack.add(String.valueOf(rem));
            num /= 2;
        }
    }

    // this helper method gets the twosComplement of a number
    private String twosComplement(String binaryNumber){
        char[] chars = binaryNumber.toCharArray();
        boolean firstOne = false;
        for(int i = 31; i >= 0; i--){
            if(!firstOne && chars[i] == '0'){
                continue;
            }
            else if (!firstOne){
                firstOne = true;
                continue;
            }
            if(chars[i] == '0'){
                chars[i] = '1';
            }
            else{
                chars[i] = '0';
            }
        }
        return new String(chars);
    }

    // this helper method pops the stack used for the MSB to LSB representation of a number
    private String popStack(){
        String result = "";
        while(!stack.isEmpty()){
            result += stack.pop();
        }
        return result;
    }
}
