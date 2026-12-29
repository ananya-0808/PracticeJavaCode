import java.util.Scanner;
public class Main {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        int[] numbers = {1, 9, 2, 8, 3, 5, 4};
        String[] fruits = {"apple", "orange", "banana"};

        int target = 7;
        boolean isFound = false;

        for(int i = 0; i < numbers.length; i++){
            if(target == numbers[i]){
                System.out.println("Element found at index: " + i);
                isFound = true;
                break;
            }
        }
        if(!isFound){
            System.out.println("Element not found in the array");
        }

        System.out.print("Enter a fruit to search for: ");
        String target2 = scanner.nextLine();

        String target1 = "orange";

        for(int i = 0; i < fruits.length; i++){
            if(target2.equals(fruits[i])){
                System.out.println("Element found at index: " + i);
                isFound = true;
                break;
            }
        }

        if(!isFound){
            System.out.println("Element not found in the array");
        }

        System.out.println(add(1, 2, 3, 4));
        System.out.println(average(1, 2, 3, 4));

        String[] fruits1 = {"apple", "orange", "banana"};
        String[] vegetables1 = {"potato", "onion", "carrot"};
        String[] meats1 = {"chicken", "pork", "beef", "fish"};

        String[][] groceries = {fruits1, vegetables1, meats1};
        groceries[0][0] = "pineapple";

        for(String[] foods : groceries){
            for(String food : foods){
                System.out.println(food + " ");
            }
            System.out.println();
        }

        char[][] telephone = {{'1', '2', '3'},
                              {'4', '5', '6'},
                              {'7', '8', '9'},
                              {'*', '0', '#'}};
        for(char[] row : telephone){
            for(char number : row){
                System.out.println(number + " ");
            }
            System.out.println();
        }

        String[] questions = {"What is the main function of a router?",
        "Which part of the computer is considered the brain?",
        "What year was Facebook launched?",
        "Who is known as the father of computers?",
        "What was the first programming language?"};

        String[][] options = {{"1. Storing files", "2. Encrypting data", "3. Directing internet traffic", "4. Managing passwords"},
                {"1. CPU", "2. Hard Drive", "3. RAM", "4. GPU"},
                {"1. 2000", "2. 2004", "3. 2006", "4. 2008"},
                {"1. Steve Jobs", "2. Bill Gates", "3. Alan Turing", "4. Charles Babbage"},
                {"1. COBOL", "2. C", "3. Fortran", "4. Assembly"}};

        int[] answers = {3, 1, 2, 4, 3};

        int score = 0;
        int guess;

        System.out.println("*****************************");
        System.out.println("Welcome to the Java Quiz Game");
        System.out.println("*****************************");

        for(int i = 0; i < questions.length; i++){
            System.out.println(questions[i]);
            for(String option : options[i]){
                System.out.println(option);
            }
            System.out.print("Enter your guess: ");
            guess = scanner.nextInt();

            if(guess == answers[i]){
                System.out.println("*******");
                System.out.println("Correct");
                System.out.println("*******");
                score++;
            } else{
                System.out.println("*******");
                System.out.println(" Wrong. ");
                System.out.println("*******");
            }
        }
        System.out.println("Your final score is: " + score + " out of " + questions.length);

        scanner.close();
    }
    static int add(int...numbers){
        int sum = 0;
        for(int number : numbers){
            sum += number;
        }
        return sum;
    }

    static double average(double...numbers){
        double sum = 0;
        if(numbers.length == 0){
            return 0;
        }
        for(double number : numbers){
            sum += number;
        }
        return sum / numbers.length;
    }
}
