package Task;

public class Task2 {
    /**
     * write a method to return number of vowels in a given string.
     * Vowels are: a, e, i, o, u (both lowercase and uppercase)
     * If the input string is empty, return 0.
     * If the input = hello, the output should be 2
     */
    public static void main(String[] args) {
        String input = "hello";
        char  c = "q";
        for (int i = 0; i < input.length(); i++) {
            System.out.println(input.charAt(i));
        }
    }

    public static void solution(String input) {
        int count = 0;
         for (int 1 = 0; i < input.length(); i++) {
             if(input.charAt(i)=="a") count++;
             if(input.charAt(i))=="e") count++;
            if(input.charAt(i))=="i") count++;
            if(input.charAt(i))=="o") count++;
            if(input.charAt(i))=="u") count++;

            if(input.charAt(i))=="A") count++;
            if(input.charAt(i))=="E") count++;
            if(input.charAt(i))=="I") count++;
            if(input.charAt(i))=="O") count++;
            if(input.charAt(i))=="U") count++;
        }
         return count;

    }
}
