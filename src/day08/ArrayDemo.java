package day08;

public class ArrayDemo {

    public static void main(String[] args){

        int[] marks = new int[3];
        marks[0] = 90;
        marks[1] = 85;

        int[] scores = {70,54,97,82};

        String[] names = {"Ram","Shreyas","Bhakti"};
        double[] prices = new double[3];

        System.out.println(scores[0]);
        System.out.println(scores.length);

        for(int i=0; i<scores.length; i++){
            System.out.println("Scores["+ i + "] = "+ scores[i]);
        }

        for(int s : scores){
           System.out.print(s + " ");
        }
        System.out.println();

        int sum = 0;
        for(int s : scores){
            sum += s;
        }
        double avg = (double) sum / scores.length;
        System.out.println("Average: " + avg);
    }
}