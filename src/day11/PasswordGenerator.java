package day11;

import java.security.SecureRandom;
import java.util.Scanner;

public class PasswordGenerator {

    static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
    static final String DIGITS = "0123456789";
    static final String SYMBOLS = "!@#$%^&*";
    static final String ALL = UPPER + LOWER + DIGITS + SYMBOLS;

    // Helper: one random character from a pool
    static char randomChar(String pool, SecureRandom rand) {
        return pool.charAt(rand.nextInt(pool.length()));
    }

    // Helper: build the password
    static String generate(int length, SecureRandom rand) {
        StringBuilder sb = new StringBuilder();

        sb.append(randomChar(UPPER, rand));
        sb.append(randomChar(LOWER, rand));
        sb.append(randomChar(DIGITS, rand));
        sb.append(randomChar(SYMBOLS, rand));
        while(sb.length() < length){
            sb.append(randomChar(ALL, rand));
        }

        char[] chars = sb.toString().toCharArray();

        for (int i=chars.length-1; i>0; i--) {
            int j = rand.nextInt(i+1);

            char temp = chars[i];
            chars[i] = chars[j];
            chars[j] = temp;
        }

        return String.valueOf(chars);
    }

    static void verifyPassword(String password) {
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSymbol = false;

        for(int i=0; i<password.length(); i++){
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)){
                hasUpper = true;
            } else if (Character.isLowerCase(ch)){
                hasLower = true;
            } else if (Character.isDigit(ch)) {
                hasDigit = true;
            } else if (!Character.isLetterOrDigit(ch)) {
                hasSymbol = true;
            }
        }
        System.out.println("Uppercase : " + hasUpper);
        System.out.println("Lowercase : " + hasLower);
        System.out.println("Digit     : " + hasDigit);
        System.out.println("Symbol    : " + hasSymbol);
    }

    static String getStrength(int length) {
        if(length >= 8 && length <= 11){
            return "Weak";
        } else if (length >= 12 &&  length <= 15 ){
            return "Medium";
        }
        return "Strong";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SecureRandom rand = new SecureRandom();

        char ch = 'y';
        while(Character.toLowerCase(ch) == 'y') {

            System.out.print("Enter password length (min 8): ");
            int length = sc.nextInt();

            if (length < 8) {
                System.out.println("Length must be at least 8");
            } else {
                System.out.println("Strength: " + getStrength(length));
                String password = generate(length, rand);
                System.out.println("Your password: " + password);
                verifyPassword(password);
            }
            System.out.print("Generate another? (y/n): ");
            ch = sc.next().charAt(0);
        }

        sc.close();
    }
}
