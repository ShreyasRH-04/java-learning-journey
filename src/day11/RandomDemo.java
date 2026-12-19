package day11;

import java.util.Random;
public class RandomDemo {
    public static void main(String[] args) {
        Random rand = new Random();

        System.out.println(rand.nextInt(10));           // 0 to 9
        System.out.println(rand.nextInt(100) + 1);      // 1 to 100
        System.out.println(rand.nextInt(5, 11));  // 5 to 10 (end excluded)
        System.out.println(rand.nextDouble());    // 0.0 up to 1.0
        System.out.println(rand.nextBoolean());  // true or false

        // Random range formula: rand.nextInt(max - min + 1) + min
        int dice = rand.nextInt(6) + 1;
        System.out.println("Dice: " + dice);

        // Same seed gives the same sequence (useful for testing)
        Random seeded = new Random(42);
        System.out.println(seeded.nextInt(100));
        System.out.println(seeded.nextInt(100));
    }
}
