package day12;

public class ExceptionsEx {
    public static void main(String[] args){
        try {
            int[] arr = new int[3];
            arr[5] = 11;

            String s = null;
            s.length();
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Bad index: " + e.getMessage());
        } catch (NullPointerException e) {
            System.out.println("Null value.");
        } catch (Exception e) {              // catch-all LAST
            System.out.println("Something else went wrong: " + e);
        }

        // Multi-catch (Java 7+): same handling for several types
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Invalid number or math error.");
        }
    }
}
