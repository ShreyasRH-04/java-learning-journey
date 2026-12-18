package day10;

public class StringBuilderDemo {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Java");

        sb.append(" Developer");                       // "Java Developer"
        sb.insert(0, "Aspiring ");           // "Aspiring Java Developer"
        sb.replace(0, 8, "Junior");     // "Junior Java Developer"
        sb.delete(0, 7);                              // "Java Developer"
        sb.reverse();                                // "repoleveD avaJ"
        sb.reverse();                               // back to "Java Developer"

        System.out.println(sb);               // prints the content
        System.out.println(sb.length());     // 14
        String result = sb.toString();      // convert back to String

        // Why it matters: building a string in a loop
        StringBuilder numbers = new StringBuilder();
        for (int i=1; i<=5; i++) {
           numbers.append(i).append(" ");      // method chaining
        }
        System.out.println(numbers.toString().trim());
    }
}
