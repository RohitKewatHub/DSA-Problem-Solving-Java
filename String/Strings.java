// import java.util.*;

public class Strings {

    // isPallindrom
    public static boolean isPallindrom(String str) {
        int n = str.length();
        for (int i = 0; i < n / 2; i++) {
            if (str.charAt(i) != str.charAt(n - 1 - i)) {
                return false;
            }

        }
        return true;

    }

    // Shortest path
    public static float getShortestpath(String path) {
        int x = 0, y = 0;
        for (int i = 0; i < path.length(); i++) {
            char dir = path.charAt(i);
            // West
            if (dir == 'W') {
                x--;
                
            }
            // East
            else if (dir == 'E') {
                x++;
            }
            // North
            else if (dir == 'N') {
                y++;
            }
            // South
            else {
                y--;
            }
        }

        int X2 = x * x;
        int Y2 = y * y;

        return (float) Math.sqrt(X2 + Y2);
    }

    // substring
    public static String substring(String str, int si, int ei) {
        String substr = "";
        for (int i = si; i < ei; i++) {
            substr += str.charAt(i);
        }
        return substr;
    }

    // to Upper case
    public static String toUppercase(String str) {
        StringBuilder sb = new StringBuilder("");

        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == ' ' && i < str.length() - 1) {
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else {
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }

    // compress
    public static String compress(String str) {
        // By String dataType (try by Stringbuilder ) 
        // String newstr = new String("");
        StringBuilder newstr = new StringBuilder("");
        for (int i = 0; i < str.length(); i++) {
            Integer count = 1;

        while (i < str.length() - 1 && str.charAt(i) == str.charAt(i + 1)) { 
                count++;
                i++;
            }
            // newstr += str.charAt(i);
            newstr.append(str.charAt(i));

            if (count > 1) {
                newstr.append(count.toString());
            }
        }
        return newstr.toString(); // 
    }

    // Que 1 (count vawels in given word )
    public static void countvowels(String str) {
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                count++;
            }

        }
        System.out.println("number of vowels  " + count);

    }

    public static void main(String[] args) {
        // StringBuilder sb = new StringBuilder ("") ;
        // for (char ch='a' ; ch<='z' ; ch++) {
        // sb.append(ch) ;
        // } // O(26) therefor, TC is O(n)
        // System.out.println(sb.length());

        String str = "i love you baby";
        // countvowels(str);
        // System.out.println(countLowercase(str));
       
        System.out.println(toUppercase(str));
    }
}