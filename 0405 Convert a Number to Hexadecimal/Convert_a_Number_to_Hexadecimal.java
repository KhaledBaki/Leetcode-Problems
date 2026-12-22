import java.util.HashMap;
import java.util.Stack;
import java.util.LinkedList;
class Solution {
    HashMap<String, String> map = new HashMap();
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

    Stack<String> stack = new Stack<>();
    public String toHex(int num) {
        result = "";
        toBinary(num);
        String binary32 = popStack();
        if(num < 0){
            binary32 = twosComplement(binary32);
        }
        for(int i = 0; i < 32 - 3; i += 4){
            result += map.get(binary32.substring(i, i + 3));
        }
        Char[] resArr = result.toCharArray();
        boolean firstNonZero = false;
        int pointer = 0;
        for(int i = 0; i < resArr.length; i++){
            if(resArr[i] == 0)

        }
        
    }
    private void toBinray(int num){
        for (int i = 0; i < 32; i++){
            int rem = num % 2;
            stack.add(rem);
            num /= 2;
        }
    }
    private String twosComplement(String binaryNumber){
        Char[] chars = binaryNumber.toCharArray();
        boolean firstOne = false;
        for(int i = 31; i >= 0; i--){
            if(!firstOne && chars[i] == 0){
                continue;
            }
            else if (!firstOne){
                firstOne = true;
                continue;
            }
            if(chars[i] == 0){
                chars[i] = 1;
            }
            else{
                chars[i] = 0;
            }
        }
        return new String(chars);
    }

    private String popStack(){
        String result = "";
        while(!stack.isEmpty()){
            result += stack.poll();
        }
        return result;
    }
}
