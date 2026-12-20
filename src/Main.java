import java.util.Scanner;
public class Main {
    public static void main(String[] args){
        // THIS IS MY FIRST JAVA PROGRAM

        /*
        This
        is
        a
        multi-line
        comment
         */

        System.out.println("I like lasagna!");
        System.out.println("It's really good.");
        System.out.println("Buy me lasagna.");

        int age = 21;
        int year = 2026;
        int quantity = 1;

        System.out.println(age);
        System.out.println(year);
        System.out.println(quantity);

        System.out.println("This year is " + year);

        double price = 1999.99;
        double gpa = 3.5;
        double temperature = -12.5;

        System.out.println("$" + price);

        char grade = 'A';
        char symbol = '!';
        char currency = '$';

        System.out.println(grade);

        boolean isStudent = true;
        boolean forSale = false;
        boolean isOnline = true;

        System.out.println(isStudent);

        if(isStudent){
            System.out.println("You are a student.");
        } else{
            System.out.println("You are not a student.");
        }

        String name = "Ananya";
        String food = "Lasagna";
        String car = "BMW";
        String color = "pink";

        System.out.println("Hello " + name);
        System.out.println("You are " + age + " years old.");
        System.out.println("Your gpa is: " + gpa);
        System.out.println("Your average letter grade is: " + grade);
        System.out.println("You're favorite food is " + food);

        System.out.println("Your choice is a " + color + " " + year + " " + car + ".");
        System.out.println("The price is " + currency + price);
        if(forSale){
            System.out.println("There is a " + car + " for sale.");
        } else {
            System.out.println("The " + car + " is not for sale.");
        }

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your first name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter your age: ");
        int age1 = scanner.nextInt();

        System.out.print("What is your gpa: ");
        double grades = scanner.nextDouble();

        System.out.print("Are you a student? (true/fales): ");
        boolean student = scanner.nextBoolean();

        System.out.println("Hello " + firstName + ".");
        System.out.println("You are " + age1 + " years old.");
        System.out.println("Your gpa is " + grades + ".");
        if(student) {
            System.out.println("You are enrolled as a student.");
        } else {
            System.out.println("You are not enrolled as a student.");
        }

        System.out.print("Enter your age: ");
        int newAge = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter your favorite color: ");
        String favColor = scanner.nextLine();
        System.out.println("You are " + newAge + " years old.");
        System.out.println("You like the color " + favColor);


        // Calculate the area of a rectangle
        double width = 0;
        double height = 0;
        double area = 0;
        System.out.print("Enter the width: ");
        width = scanner.nextDouble();
        System.out.println("Enter the height: ");
        height = scanner.nextDouble();
        area = width * height;
        System.out.println("The area is: " + area + "cm^2");
        scanner.close();

        /* When you are using the scanner to take an int/double value before a string,
         always use scanner.nextLine() to prevent it from taking the int/double statement
         as the answer for the string.
         You can only use one scanner in a program.
         */



    }
}
