package day11;

public class MathDemo {
    public static void main(String[] args) {
        System.out.println(Math.abs(-7));        // 7
        System.out.println(Math.sqrt(36));      // 6.0
        System.out.println(Math.pow(2, 10));    // 1024.0 (returns double)
        System.out.println(Math.max(2,4));      // 4
        System.out.println(Math.min(2,4));      // 2

        System.out.println(Math.ceil(4.1));    // 5.0 (round up)
        System.out.println(Math.floor(4.9));   // 4.0 (round down)
        System.out.println(Math.round(4.5));   // 5
        System.out.println(Math.round((2.5))); // 3
        System.out.println(Math.round(-2.5)); // -2 (rounds toward positive infinity)

        System.out.println(Math.PI);         // 3.141592653589793
        System.out.println(Math.cbrt(27));   // 3.0 (cube root)
    }
}
