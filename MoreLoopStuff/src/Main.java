import java.util.Scanner;
public class Main {
    static int x = 3;
    public static void main(String[] args){
        for(int i = 0; i < 10; i++){
            if(i == 5){
                break;
            }
            System.out.print(i + " ");
        }

        for(int i = 0; i < 10; i++){
            if(i == 5){
                continue;
            }
            System.out.print(i + " ");
        }

        for(int j = 1; j <= 3; j++){
            for(int i = 1; i <= 9; i++){
                System.out.print(i + " ");
            }
            System.out.println();
        }
        Scanner scanner = new Scanner(System.in);

        int rows;
        int columns;
        char symbol;

        System.out.print("Enter the number of rows: ");
        rows = scanner.nextInt();

        System.out.print("Enter the number of columns: ");
        columns = scanner.nextInt();

        System.out.print("Enter the symbol to use: ");
        symbol = scanner.next().charAt(0);

        for(int j = 0; j < rows; j++){
            for(int i = 0; i < columns; i++){
                System.out.print(symbol);
            }
            System.out.println();
        }

        String name = "Bro";
        int age = 25;

        happyBirthday(name, age);
        happyBirthday(name, age);

        double result = square(3);
        System.out.println(result);

        double result1 = cube(3);
        System.out.println(result1);

        String fullName = getFullName("Spongebob", "Squarepants");
        System.out.println(fullName);

        int age1 = 21;
        if(ageCheck(age1)){
            System.out.println("You may sign up!");
        } else {
            System.out.println("You must be 18+ to sign up.");
        }

        System.out.println(add(1, 2));
        System.out.println(add(1, 2, 3));
        System.out.println(add(1, 2, 3, 4));

        String pizza = bakePizza("flat bread");
        System.out.println(pizza);

        String pizza1 = bakePizza("flat bread", "mozzarella");
        System.out.println(pizza1);

        String pizza2 = bakePizza("flat bread", "mozzarella", "veggies");
        System.out.println(pizza2);

        int x = 1;
        doSomething();

        scanner.close();
    }
    static void happyBirthday(String name, int age){
        System.out.println("Happy Birthday to you!");
        System.out.printf("Happy Birthday dear %s!\n", name);
        System.out.printf("You are %d years old!\n", age);
        System.out.println("Happy Birthday to you!\n");
    }

    static double square(double number){
        return number * number;
    }

    static double cube(double number){
        return number * number * number;
    }

    static String getFullName(String first, String last){
        return first + " " + last;
    }

    static boolean ageCheck(int age){
        if(age >= 18){
            return true;
        } else {
            return false;
        }
    }

    static double add(double a, double b){
        return a + b;
    }

    static double add(double a, double b, double c){
        return a + b + c;
    }

    static double add(double a, double b, double c, double d){
        return a + b + c + d;
    }

    static String bakePizza(String bread){
        return bread + " pizza";
    }

    static String bakePizza(String bread, String cheese){
        return cheese + " " + bread + " pizza";
    }

    static String bakePizza(String bread, String cheese, String topping){
        return topping + " " + cheese + " " + bread + " pizza";
    }

    static void doSomething(){
        int x = 2;
        System.out.println(x);
    }
}
