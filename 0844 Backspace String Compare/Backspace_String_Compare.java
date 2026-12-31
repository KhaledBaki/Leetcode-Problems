import java.util.Stack;
import java.util.LinkedList;
class Solution {
    public boolean backspaceCompare(String s, String t) {
        Stack<Character> firstString = new Stack<>();
        Stack<Character> secondString = new Stack<>();

        for(int i = 0; i < s.length(); i++){
            if(s.charAt(i) == '#'){
                if(firstString.isEmpty()){
                    continue;
                }
                firstString.pop();
                continue;
            }
            firstString.push(s.charAt(i));
        }

        for(int i = 0; i < t.length(); i++){
            if(t.charAt(i) == '#'){
                if(secondString.isEmpty()){
                    continue;
                }
                secondString.pop();
                continue;
            }
            secondString.push(t.charAt(i));
        }

        String a = "";
        while(!firstString.isEmpty()){
            a += String.valueOf(firstString.pop());
        }

        String b = "";
        while(!secondString.isEmpty()){
            b += String.valueOf(secondString.pop());
        }

        return a.equals(b);

    }
}
