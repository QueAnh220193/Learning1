package Task;

public class Task1 {
    /**
     * Problem:
     * write a function that takes a string input and return true if the character is a vowel
     * Example:
     * a => True
     * b => False
     * <p>
     * vowel characters are: a, e, i, o, u *(both uppercase and lowercase).
     * return boolean value
     * Test cases:
     * if input length is not equal 1, return false
     * if input length is equal 1 and character is "a", boolean result = true
     *
     * @return
     */
    public  static boolean solution (String input) {
       if(input.length()!=1) return false;
       if(input.equalsIgnoreCase( "a")) return true;

       if(input.equalsIgnoreCase( "e")) return true;

       if(input.equalsIgnoreCase( "i")) return true;

       if(input.equalsIgnoreCase( "o")) return true;

       if(input.equalsIgnoreCase( "u")) return true;

       return false;
    }

}
