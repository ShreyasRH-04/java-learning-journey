package day10;

public class BonusQuestions {

    static String reverseString(String s) {
        StringBuilder result = new StringBuilder();

        for(int i = s.length()-1; i >= 0; i--) {
            result.append(s.charAt(i));
        }

        return result.toString();
    }

    static int countWords(String s) {
        s = s.trim();

        if(s.isEmpty()){
            return 0;
        }

        String[] words = s.split("\\s+");
        return words.length;
    }
    /* Why \\s+?
        1.  \\s → matches whitespace.
        2.  + → matches one or more consecutive whitespace characters.
    */

    static char firstNonRepeating(String s) {
        int count;
        for(int i=0; i<s.length(); i++){
            count = 0;
            for(int j=0; j<s.length(); j++) {
                if(s.charAt(i) == s.charAt(j)) {
                    count++;
                }
            }
            if(count == 1){
                return s.charAt(i);
            }
        }
        return '\0';
    }

    public static void main(String[] args) {

        System.out.println(reverseString("hello"));

        System.out.println(countWords(" Java is easy to learn"));

        System.out.println(firstNonRepeating("aabb"));
    }
}
