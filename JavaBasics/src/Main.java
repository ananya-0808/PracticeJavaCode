import java.util.Scanner;
import java.util.Random;

public class Main {
    public static void main(String[] args){
        // Arithmetic Operators
        int x = 10;
        int y = 2;
        int z;

        z = x + y;
        System.out.println(z);

        z = x - y;
        System.out.println(z);

        z = x * y;
        System.out.println(z);

        z = x / y;
        System.out.println(z);

        z = x % y;
        System.out.println(z);

        x += y;
        System.out.println(x);

        x -= y;
        System.out.println(x);

        x *= y;
        System.out.println(x);

        x /= y;
        System.out.println(x);

        x %= y;
        System.out.println(x);

        // Increment and Decrement Operators
        x = 1;
        x++;
        System.out.println(x);

        x--;
        System.out.println(x);

        // Order of Operations [PEMDAS]

        double result = 3 + 4 * (7 - 5) / 2.0;
        System.out.println(result);

        // Shopping Cart Program

        Scanner scanner = new Scanner(System.in);

        String item;
        double price;
        int quantity;
        char currency = '$';
        double total;

        System.out.print("What item would you like to buy? ");
        item = scanner.nextLine();

        System.out.print("What is the price for each? ");
        price = scanner.nextDouble();

        System.out.print("How many would you like? ");
        quantity = scanner.nextInt();

        total = price * quantity;
        System.out.println("\nYou have bought " + quantity + " " + item + "/s");
        System.out.println("Your total is " + currency + total);

        // if statements = performs a block of code if a condition is true

        int age;
        String name;
        boolean isStudent;

        System.out.println("Enter your name: ");
        name = scanner.nextLine();

        System.out.print("Enter your age: ");
        age = scanner.nextInt();

        System.out.print("Are you a student (true/false): ");
        isStudent = scanner.nextBoolean();

        // group 1
        if(name.isEmpty()){
            System.out.println("You didn't enter your name.");
        }
        else{
            System.out.println("Hello " + name + ".");
        }

        //group 2
        if(age > 65){
            System.out.println("You are a senior.");
        }
        else if(age >= 18){
            System.out.println("You are an adult.");
        }
        else if(age < 0){
            System.out.println("You haven't been born yet.");
        }
        else if(age == 0){
            System.out.println("You are a baby");
        }
        else{
            System.out.println("You are a child.");
        }

        //group 3
        if(isStudent){
            System.out.println("You are a student.");
        }
        else{
            System.out.println("You are not a student.");
        }

        // Random objects

        Random random = new Random();

        int number1;
        int number2;
        int number3;

        number1 = random.nextInt(1, 101);
        number2 = random.nextInt(1, 101);
        number3 = random.nextInt(1, 101);

        System.out.println(number1);
        System.out.println(number2);
        System.out.println(number3);

        double number;
        number = random.nextDouble();
        System.out.println(number);

        boolean isHeads;
        isHeads = random.nextBoolean();
        System.out.println(isHeads);
        if(isHeads){
            System.out.println("Heads");
        }
        else{
            System.out.println("Tails");
        }

        // Constants

        System.out.println(Math.PI);
        System.out.println(Math.E);

        double result1;
        result1 = Math.pow(2, 5);
        result1 = Math.abs(-5);
        result1 = Math.sqrt(9);
        result = Math.round(3.14);
        result1 = Math.ceil(3.14);
        result1 = Math.floor(3.99);
        result1 = Math.max(10, 20);
        result1 = Math.min(10,20);

        // Hypotenuse

        double a;
        double b;
        double c;

        System.out.print("Enter the length of side A: ");
        a = scanner.nextDouble();

        System.out.print("Enter the length of side B: ");
        b = scanner.nextDouble();

        c = Math.sqrt(Math.pow(a, 2) + Math.pow(b, 2));
        System.out.println("The hypotenuse (side c) is: " + c + "cm");

        // circumference, area and volume of a sphere

        double radius;
        double circumference;
        double area;
        double volume;

        System.out.print("Enter the radius: ");
        radius = scanner.nextDouble();

        circumference = 2 * Math.PI + radius;
        area = Math.PI * Math.pow(radius, 2);
        volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);

        System.out.println("The circumference is: " + circumference + "cm");
        System.out.println("The area is: " + area + "cm^2");
        System.out.println("The volume is: " + volume + "cm^3");

        // printf()

        String name1 = "Spongebob";
        char firstLetter = 'S';
        int age2 = 30;
        double height = 60.5;
        boolean isEmployed = true;

        System.out.printf("Hello %s\n", name1);
        System.out.printf("Your name starts with a %c\n", firstLetter);
        System.out.printf("You are %d years old\n", age2);
        System.out.printf("You are %f inches tall\n", height);
        System.out.printf("Employed: %b\n", isEmployed);

        System.out.printf("%s is %d years old", name1, age2);

        double price1 = 9.99;
        double price2 = 1000.15;
        double price3 = -54.01;

        System.out.printf("%.1f\n", price1);
        System.out.printf("%.2f\n", price2);
        System.out.printf("%.3f\n", price3);

        System.out.printf("%+f\n", price1);
        System.out.printf("%+f\n", price2);
        System.out.printf("%+f\n", price3);

        System.out.printf("%,f\n", price1);
        System.out.printf("%,f\n", price2);
        System.out.printf("%,f\n", price3);

        System.out.printf("%(f\n", price1);
        System.out.printf("%(f\n", price2);
        System.out.printf("%(f\n", price3);

        System.out.printf("% f\n", price1);
        System.out.printf("% f\n", price2);
        System.out.printf("% f\n", price3);

        int id1 = 1;
        int id2 = 23;
        int id3 = 456;
        int id4 = 7890;

        System.out.printf("%04d\n", id1);
        System.out.printf("%04d\n", id2);
        System.out.printf("%04d\n", id3);
        System.out.printf("%04d\n", id4);

        System.out.printf("%4d\n", id1);
        System.out.printf("%4d\n", id2);
        System.out.printf("%4d\n", id3);
        System.out.printf("%4d\n", id4);

        System.out.printf("%-4d\n", id1);
        System.out.printf("%-4d\n", id2);
        System.out.printf("%-4d\n", id3);
        System.out.printf("%-4d\n", id4);


        scanner.close();
    }
}
