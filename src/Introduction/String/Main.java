package Introduction.String;

import java.util.Locale;

public class Main {
    public static void main(String[] args) {
        /**
         * String are used to store the text
         * charAt(int) => Return the character at the index => char
         */
        String s = "q";
        String s1 = "Q";
        Character ch = s.charAt(0);
        int pt = s.codePointAt(0);
        int pt2  = s.compareToIgnoreCase(s1);
        String s3 = s.concat(s1);
        boolean q = s.contains("q");
        char[] s4 = {'a', 'b', 'c'};
        String s5 = String.copyValueOf(s4);
        int val = s5.hashCode();
        System.out.println(val);
        System.out.println(s3 + " = " + " " + s +" + " + s1);
        System.out.println(q);
    }
}
