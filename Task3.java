package Task;

import java.lang.module.FindException;

public class Task3 {
    /** remove character from a string at specific index
     * Write a method to remove all occurrences of a given character from string
     * If the input string is empty, return an empty string
     * If the input = "hello", and the character to remove is "l", the output should be "heo"
     *
     * input: "hello", index: 2 => "hello"
     *"he l lo" in
     *
     * Test cases:
     * input: "hellp". index: 2 => "helo"
     * input: "hello", index: 10 =? "ello"
     */
    public static void main(String[] args) {
        String input = "hello";
       int index = 2;

       String sub1 = input.substring(0,index);
       String sub2 = input.substring(index, input.length());
       System.out.println(sub1);
       System.out.println(sub2);
       String result = sub1 + sub2;
       System.out.println(result);
    }

    public static String solution(String input, int index) {
        if(index > input.length()){}
    }
}
