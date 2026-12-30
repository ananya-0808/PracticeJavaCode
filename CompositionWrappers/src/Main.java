import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Car car = new Car("Corvette", 2025, "V8");
        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.engine.type);

        car.start();

        Integer a = new Integer(123);
        Double b = new Double(3.14);
        Character c = new Character('$');
        Boolean d = new Boolean(true);

        Integer a1 = 123;
        Double b1 = 3.14;
        Character c1 = '$';
        Boolean d1 = true;

        int x = a1;
        double y = b1;
        char z = c1;
        boolean w = d1;

        String a2 = Integer.toString(123);
        String b2 = Double.toString(3.14);
        String c2 = Character.toString('@');
        String d2 = Boolean.toString(false);

        String x1 = a2 + b2 + c2 + d2;

        System.out.println(x1);

        int a4 = Integer.parseInt("123");
        double b4 = Double.parseDouble("3.14");
        char c4 = "Pizza".charAt(0);
        boolean d4 = Boolean.parseBoolean("true");

        char letter = 'b';
        System.out.println(Character.isLetter(letter));

        ArrayList<Integer> list = new ArrayList<>();
        list.add(3);
        list.add(1);
        list.add(2);

        ArrayList<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Orange");
        fruits.add("Banana");
        fruits.add("Coconut");

        fruits.remove(0);
        System.out.println(fruits.get(0));
        System.out.println(fruits.size());
        Collections.sort(fruits);
        System.out.println(fruits);
        for(String fruit : fruits){
            System.out.println(fruit);
        }

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> foods = new ArrayList<>();

        System.out.println("Enter the number of food you would like: ");
        int numOfFood = scanner.nextInt();
        scanner.nextLine();
        for(int i = 1; i <= numOfFood; i++){
            System.out.print("Enter food #" + i + ": ");
            String food = scanner.nextLine();
            foods.add(food);
        }
        System.out.println(foods);

        try{
            System.out.print("Enter a number: ");
            int number = scanner.nextInt();
            System.out.println(number);
        }
        catch(InputMismatchException e){
            System.out.println("You have to type in a number");
        }
        catch(ArithmeticException e){
            System.out.println("You can't divide by 0.");
        }
        catch (Exception e){
            System.out.println("Something went wrong.");
        }
        finally {
            scanner.close();
        }

        try(FileWriter writer = new FileWriter("test.txt")){
            writer.write("I like pizza");
            System.out.println("File had been written.");
        }
        catch (FileNotFoundException e){
            System.out.println("Could not locate file location.");
        }
        catch(IOException e){
            System.out.println("Could not write file.");
        }


    }
}
