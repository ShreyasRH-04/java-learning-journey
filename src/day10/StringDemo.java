package day10;

public class StringDemo {
    public static void main(String[] args) {
        String s = "  Hello Java  ";
        System.out.println(s.length());         // 14 (spaces count)
        System.out.println(s.trim());           // "Hello Java"
        System.out.println(s.toUpperCase());    // "  HELLO JAVA  "
        System.out.println(s.toLowerCase());    // "  hello java  "

        String t = "Hello Java";
        System.out.println(t.charAt(0));             // 'H'
        System.out.println(t.indexOf("Java"));       // 6
        System.out.println(t.indexOf("z"));         // -1 (not found)
        System.out.println(t.substring(6));                 // "Java" (start index)
        System.out.println(t.substring(0,5));                         // "Hello" (end index EXCLUDED)
        System.out.println(t.replace('l', 'x'));      // "Hexxo Java"
        System.out.println(t.contains("lo"));           // true
        System.out.println(t.startsWith("He"));         // true
        System.out.println(t.endsWith("va"));           // true
        System.out.println(t.isEmpty());                // false

        // Comparing
        System.out.println("abc".equals("ABC"));                          // false
        System.out.println("abc".equalsIgnoreCase("ABC"));    // true
        System.out.println("apple".compareTo("banana"));                  // negative (a comes before b)

        // Splitting and joining
        String csv = "red,green,blue";
        String[] colors = csv.split(",");
        System.out.println(colors.length);                      // 3
        System.out.println(String.join("-", colors));  // "red-green-blue"

        // Converting
        char[] chars = t.toCharArray();             // String to char array
        String backTo = String.valueOf(chars);      // char array to String
        int num = Integer.parseInt("123");      // String to int
        String text = String.valueOf(456);      // int to String
    }
}
