import java.sql.SQLOutput;

public class Palindrome {
    public static void main(String[] args){
        for (int i = 0; i<args.length; i++) {
            String s = args[i];
            if (isPalendrome(s)){
                System.out.println(s + " - palendrome");
            }
            else {
                System.out.println(s + " - not palendrome");
            }
        }
    }


    public static String reverseString(String s) {
        String reverse  = "";
        for (int i = s.length() - 1; i>= 0; i--){
            reverse += s.charAt(i);
        }
        return reverse;
    }

    public static boolean isPalendrome(String s){
        String reverse = reverseString(s);
        return s.equals(reverse);
    }
}
