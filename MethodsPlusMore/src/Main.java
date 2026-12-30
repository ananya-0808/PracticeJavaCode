public class Main {
    public static void main(String[] args){
        Dog dog = new Dog();
        Cat cat = new Cat();
        Fish fish = new Fish();

        dog.move();
        cat.move();
        fish.move();

        Car car1 = new Car("Ford", "Mustang", 2025, "Red");
        Car car2 = new Car("Chevrolet", "Corvette", 2026, "Blue");
        System.out.println(car1);
        System.out.println(car2);

        Circle circle = new Circle(3);
        Triangle triangle = new Triangle(4, 5);
        Rectangle rectangle = new Rectangle(6, 7);

        circle.display();
        triangle.display();
        rectangle.display();

        Rabbit rabbit = new Rabbit();
        Hawk hawk = new Hawk();
        Fish1 fish1 = new Fish1();

        rabbit.flee();
        hawk.hunt();
        fish1.hunt();
        fish1.flee();


    }
}
