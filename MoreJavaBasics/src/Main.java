import java.util.Scanner;
public class Main {
    public static void main(String[] args){

        //nested if statements
        boolean isStudent = true;
        boolean isSenior = true;
        double price = 9.99;

        if(isStudent){
            if(isSenior){
                System.out.println("You get a senior discount of 20%");
                System.out.println("You get a student discount of 10%");
                price *= 0.7;
            }
            else{
                System.out.println("You get a student discount of 10%");
                price *= 0.9;
            }
        }
        else{
            if(isSenior){
                System.out.println("You get a senior discount of 20%");
                price *= 0.8;
            }
        }
        System.out.printf("The price of a ticket is: $%.2f\n", price);

        // string methods
        String name = "Ananya";

        int length = name.length();
        System.out.println(length);

        char letter = name.charAt(0);
        System.out.println(letter);

        int index = name.indexOf("y");
        System.out.println(index);

        int lastIndex = name.lastIndexOf("a");
        System.out.println(lastIndex);

        String lowerName = name.toLowerCase();
        System.out.println(lowerName);

        String upperName = name.toUpperCase();
        System.out.println(upperName);

        String trimName = name.trim();
        System.out.println(trimName);

        String replaceName = name.replace("a", "o");
        System.out.println(replaceName);

        if((name.isEmpty())){
            System.out.println("Your name is empty");
        }else{
            System.out.println("Hello " + name);
        }

        if(name.contains(" ")){
            System.out.println("Your name contains a space");
        }else{
            System.out.println("Your name does not contain a space");
        }

        if(name.equals("password")){
            System.out.println("Your name can't be password");
        }else{
            System.out.println("Hello " + name);
        }

        if(name.equalsIgnoreCase("password")){
            System.out.println("Your name can't be password");
        }else{
            System.out.println("Hello " + name);
        }

        //substrings

        Scanner scanner = new Scanner(System.in);

        String email;
        String username;
        String domain;

        System.out.print("Enter your email: ");
        email = scanner.nextLine();

        if(email.contains("@")){
            username = email.substring(0, 7);
            domain = email.substring(8, 17);
        }
        else{
            System.out.println("Emails must contain @");
        }

        String email1 = "fake123@gmail.com";
        String domain1 = email1.substring(8);
        String username1 = email1.substring(0, email1.indexOf("@"));
        String domain2 = email1.substring(email1.indexOf("@") + 1);

        System.out.println(domain1);
        System.out.println(username1);
        System.out.println(domain2);

        // Weight Convertor

        double weight;
        double newWeight;
        int choice;

        System.out.println("Weight Conversion Program");
        System.out.println("1: Convert lbs to kgs");
        System.out.println("2: Convert kgs to lbs");

        System.out.print("Choose an option: ");
        choice = scanner.nextInt();

        if(choice == 1){
            System.out.print("Enter the weight in lbs: ");
            weight = scanner.nextDouble();
            newWeight = weight * 0.453592;
            System.out.printf("The new weight in kgs is: %.2f", newWeight);
        }
        else if(choice == 2){
            System.out.print("Enter the weight in kgs: ");
            weight = scanner.nextDouble();
            newWeight = weight * 2.20462;
            System.out.printf("The new weight in lbs is: %.2f", newWeight);
        }
        else{
            System.out.println("That was not a valid choice");
        }

        // Ternary Operator
        int score = 70;
        String passOrFail = (score >= 60) ? "Pass" : "Fail";
        System.out.println(passOrFail);

        int num = 3;
        String evenOrOdd = (num % 2 == 0) ? "Even" : "Odd";
        System.out.println(evenOrOdd);

        int hours = 13;
        String timeOfDay = (hours < 12) ? "A.M." : "P.M.";
        System.out.println(timeOfDay);

        int income = 60000;
        double taxRate = (income >= 40000) ? 0.25 : 0.15;
        System.out.println(taxRate);

        // Temperature Convertor
        double temp;
        double newTemp;
        String unit;

        System.out.print("Enter the temperature: ");
        temp = scanner.nextDouble();

        System.out.println("Convert to Calsius or Farenheit? (C or F): ");
        unit = scanner.next().toUpperCase();

        newTemp = (unit.equals("C")) ? (temp - 32) * 5 / 9 : (temp * 9 / 5) + 32;
        System.out.printf("%.1fdeg%s", newTemp, unit);

        // Enhanced Switch
        System.out.print("Enter the day of the week: ");
        String day = scanner.nextLine();

        switch(day){
            case "Monday" -> System.out.println("It is a weekday");
            case "Tuesday" -> System.out.println("It is a weekday");
            case "Wednesday" -> System.out.println("It is a weekday");
            case "Thursday" -> System.out.println("It is a weekday");
            case "Friday" -> System.out.println("It is a weekday");
            case "Saturday" -> System.out.println("It is a weekend");
            case "Sunday" -> System.out.println("It is a weekend");
            default -> System.out.println(day + " is not a day");
        }

        switch(day){
            case "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" ->
                    System.out.println("It is a weekday");
            case "Saturday", "Sunday" -> System.out.println("It is a weekend");
            default -> System.out.println(day + " is not a day");
        }

        scanner.close();
    }
}
