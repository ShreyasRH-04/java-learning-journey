package day10;

import java.util.Arrays;

public class StringPrograms {

    static boolean isPalindrome(String s) {
        StringBuilder sb = new StringBuilder(s);
        sb.reverse();

        return s.equalsIgnoreCase(sb.toString());
    }

//    Two Pointer Approach
//    static boolean isPalindrome(String s) {
//        s = s.toLowerCase();
//        int left = 0, right = s.length()-1;
//        while(left < right) {
//            if(s.charAt(left) == s.charAt(right)){
//                left++;
//                right--;
//            } else {
//                return false;
//            }
//        }
//        return true;
//     }
    static boolean isAnagram(String a, String b) {
        a = a.toLowerCase();
        b = b.toLowerCase();
        char[] s1 = a.toCharArray();
        char[] s2 = b.toCharArray();
        if(s1.length != s2.length){
            return false;
        }

        Arrays.sort(s1);
        Arrays.sort(s2);

        return Arrays.equals(s1,s2);
    }
    // Two strings are anagrams if they have the same letters in any order (listen, silent).

    static int countVowels(String s) {
        s = s.toLowerCase();
        int count = 0;

        for (int i=0; i<s.length(); i++) {
            if(s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' ||
                    s.charAt(i) == 'o' || s.charAt(i) == 'u'){
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args){
        System.out.println(isPalindrome("Level"));

        System.out.println(isAnagram("listen", "silent"));

        System.out.println(countVowels("hello"));
    }
}