package day02;

public class TempratureConverter {
    public static void main(String[] args){

        double celcius = 37;

        double f = (celcius * 9.0/5) + 32;
        System.out.printf("Fahrenheit = " + "%.1f", f);

        double c = (f - 32) * 5.0/9;
        System.out.printf("\nCelcius = " + "%.1f", c);
    }
}