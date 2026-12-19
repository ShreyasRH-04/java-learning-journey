package day11;

public class WrapperDemo {
    public static void main(String[] args) {

        // Autoboxing: primitive to object (automatic)
        int x = 10;
        Integer boxed = x;

        // Unboxing: object to primitive (automatic)
        int y = boxed;

        // Parsing: String to number
        int n = Integer.parseInt("123");
        double d = Double.parseDouble("3.14");

        // Number to String
        String s = Integer.toString(456);

        // Constants
        System.out.println(Integer.MIN_VALUE);      // 2147483647
        System.out.println(Integer.MAX_VALUE);      // -2147483648

        // Comparing
        Integer a = 127, b = 127;            // Both a and b refer to the same object.
        Integer c = 128, e = 128;            // creates seperate object
        System.out.println(a == b);          // true  (cached)
        System.out.println(c == e);          // false (different objects)
        System.out.println(c.equals(e));     // true  (use equals!)
        // Java automatically caches Integer objects from -128 to 127.
        //It means Java reuses existing objects instead of creating new ones for these values.

        // Character helpers (very useful for the task below)
        System.out.println(Character.isDigit('7'));         // true
        System.out.println(Character.isLetter('a'));        // true
        System.out.println(Character.isUpperCase('A'));     // true
        System.out.println(Character.toUpperCase('b'));     // 'B'

        // Conversions
        System.out.println(Integer.toBinaryString(10));     // "1010"
    }
}