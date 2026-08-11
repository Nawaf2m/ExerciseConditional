import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        //1.Write a program that checks the role of the user.
        System.out.print("Enter your role: ");
        String role = in.nextLine();

        if (role.equals("admin")){
            System.out.println("welcome admin");
        }
        else if (role.equals("superuser")){
            System.out.println("welcome superuser");
        }
        else if (role.equals("user")){
            System.out.println("welcome user");
        }

        System.out.println();
        //2.Take three numbers from the user and print the greatest number.
        System.out.print("Input the 1st number: ");
        int num1 = in.nextInt();

        System.out.print("Input the 2nd number: ");
        int num2 = in.nextInt();

        System.out.print("Input the 1st number: ");
        int num3 = in.nextInt();

        int greatest = num1;
        if (num2 > greatest){
            greatest = num2;
        }
        if (num3 > greatest){
            greatest = num3;
        }
        System.out.println("greatest: " + greatest);

        System.out.println();
        //3.Write a Java program that generates an integer between 1 and 7
        //and displays the name of the weekday.
        int number = (int)(1 + (Math.random() * 7));

        System.out.println("number: " + number);
        if (number == 1){
            System.out.println("Sunday");
        } else if (number == 2) {
            System.out.println("Monday");
        }
        else if (number == 3) {
            System.out.println("Tuesday");
        }
        else if (number == 4) {
            System.out.println("Wednesday");
        }
        else if (number == 5) {
            System.out.println("Thursday");
        }
        else if (number == 6) {
            System.out.println("Friday");
        }
        else if (number == 7) {
            System.out.println("Saturday");
        }

        System.out.println();
        //Write a program that takes a numeric score as input and prints
        //the corresponding letter grade
        System.out.print("Enter your numeric score: ");
        int score = in.nextInt();

        System.out.println("Numeric Score: " + score);

        if (score >= 90){
            System.out.println("Letter Grade: A");
        }
        else if (score >= 80){
            System.out.println("Letter Grade: B");
        }
        else if (score >= 70){
            System.out.println("Letter Grade: C");
        }
        else if (score >= 60){
            System.out.println("Letter Grade: D");
        }
        else {
            System.out.println("Letter Grade: F");
        }

        System.out.println();
        //5. Write a Java program that takes a person's age as input and
        //categorizes them into one of three age categories: "Child,"
        //"Teenager," or "Adult" using an if statement.
        System.out.print("Enter your age: ");
        int age = in.nextInt();

        if (age < 13){
            System.out.println("You are a Child");
        }
        else if (age <= 19){
            System.out.println("You are a Teenager");
        }
        else {
            System.out.println("You are an Adult");
        }
    }
}