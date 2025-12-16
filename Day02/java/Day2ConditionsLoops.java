package Day02.java;

public class Day2ConditionsLoops {

    public static void main(String[] args) {

        int age = 35;

        if (age >= 18) {
            System.out.println("Eligible to vote");
        } else {
            System.out.println("Not eligible to vote");
        }

        System.out.println("Numbers from 1 to 5:");

        for (int i = 1; i <= 5; i++) {
            System.out.println(i);
        }
    }
}
