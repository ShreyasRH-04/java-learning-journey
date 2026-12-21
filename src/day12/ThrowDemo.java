package day12;

public class ThrowDemo {

    // 'throw' inside a method; IllegalArgumentException is unchecked, so 'throws' is optional

    static void age(int age) {
        if(age < 0 || age > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120, got " + age);
        }
        System.out.println("Age set to " + age);
    }

    // Checked exception: 'throws' is REQUIRED in the signature

    static void checkFile(String name) throws Exception {
        if (name.isEmpty()) {
            throw new Exception("File name is empty");
        }
        System.out.println("Checking " + name);
    }

    public static void main(String[] args) {
        try {
            age(25);
            age(-5);    // throws
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            checkFile("");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}



// throw: you create and throw an exception yourself, inside a method.

// throws: you declare in the signature that the method might pass an exception to its caller.

/*	                    throw	                                    throws
1. Where	    Inside the method body	                    In the method signature
2. What         follows	An exception object (new ...)	    Exception class names
3. Purpose	    Actually raise the exception	            Warn callers it might happen

 */