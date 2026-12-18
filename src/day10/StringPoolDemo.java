package day10;

public class StringPoolDemo {
    public static void main(String[] args) {
        String a = "hello";
        String b = "hello";
        String c = new String("hello");
        String d = c.intern();

        System.out.println(a == b);         // true  (same pooled object)
        System.out.println(a == c);          // false (c is a separate heap object)
        System.out.println(a.equals(c));   // true  (same content)
        System.out.println(a == d);        // true  (intern() returns the pooled one)
    }
}

/*
    ** Rules to remember (very common interview question):

       1. A literal ("hello") goes into the pool and is reused.
       2. new String("hello") always creates a new object.
       3. Always compare Strings with .equals(), never ==.

 */