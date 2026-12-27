import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException{
        double temp = 20;
        boolean isSunny = true;

        if(temp <= 30 && temp >= 0 && isSunny){
            System.out.println("The weather is good.");
            System.out.println("It is sunny outside.");
        }
        else if(temp <= 30 && temp >= 0 && !isSunny){
            System.out.println("The weather is good.");
            System.out.println("It is cloudy outside.");
        }
        else if(temp > 30 || temp < 0){
            System.out.println("The weather is bad.");
        }

        Scanner scanner = new Scanner(System.in);

        String username;
        System.out.println("Enter your username: ");
        username = scanner.nextLine();

        if(username.length() < 4 || username.length() > 12){
            System.out.println("Username must be between 4-12 characters.");
        }
        else if(username.contains(" ") || username.contains("_")){
            System.out.println("Username must not contain spaces or underscores.");
        }
        else{
            System.out.println("Welcome " + username);
        }

        String name = "";

        while(name.isEmpty()){
            System.out.println("Enter your name: ");
            name = scanner.nextLine();
        }

        String response = "";

        while(response.equals("Q")){
            System.out.println("You are playing a game");
            System.out.println("Press Q to quit: ");
            response = scanner.next().toUpperCase();
        }

        System.out.println("You have quit the game.");

        int age = 0;
        System.out.println("Enter your age: ");
        age = scanner.nextInt();

        while(age < 0){
            System.out.println("Your age can't be negative.");
            System.out.println("Enter your age: ");
            age = scanner.nextInt();
        }

        System.out.println("You are " + age + " years old");

        int number = 0;
        while(number < 1 || number > 10){
            System.out.println("Enter a number between 1 - 10");
            number = scanner.nextInt();
        }

        Random random = new Random();

        int guess;
        int attempts = 0;
        int min = 1;
        int max = 100;
        int randomNumber = random.nextInt(min, max + 1);

        System.out.println("Number Guessing Game");
        System.out.printf("Guess a number between %d - %d:\n", min, max);

        do{
            System.out.println("Enter a guess: ");
            guess = scanner.nextInt();
            attempts++;

            if(guess < randomNumber){
                System.out.println("Too low, try again.");
            }
            else if(guess > randomNumber){
                System.out.println("Too high, try again");
            }
            else{
                System.out.println("Correct! The number was " + randomNumber);
                System.out.println("# of attempts: " + attempts);
            }

        }while(guess != randomNumber);

        for(int i = 0; i < 10; i++){
            System.out.println(i);
        }

        for(int i = 10; i > 0; i--){
            System.out.println(i);
        }

        for(int i = 0; i <= 10; i+=3){
            System.out.println(i);
        }

        System.out.println("Enter how many times you want to loop: ");
        int max1 = scanner.nextInt();

        for(int i = 0; i < max1; i++){
            System.out.println(i);
        }

        System.out.println("How many seconds to countdown from?");
        int start = scanner.nextInt();

        for(int i = start; i > 0; i--){
            System.out.println(i);
            Thread.sleep(1000);
        }
        System.out.println("Happy New Year!");

        scanner.close();
    }
}
