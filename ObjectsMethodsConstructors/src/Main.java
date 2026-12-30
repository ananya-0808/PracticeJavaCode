public class Main {
    public static void main(String[] args){
        Car car1 = new Car("Mustang", "Red");
        Car car2 = new Car("Corvette", "Blue");
        Car car3 = new Car("Charger", "Yellow");

        Car[] cars = {car1, car2, car3};

        for(int i = 0; i < cars.length; i++){
            cars[i].drive();
        }

        for(Car car : cars){
            car.drive();
        }

        Car[] cars1 = {new Car("Mustang", "Red"),
                new Car("Corvette", "Blue"),
                new Car("Charger", "Yellow")};

        for(Car car : cars){
            car.color = "black";
        }

        Friend friend1 = new Friend("Spongebob");
        Friend friend2 = new Friend("Patrick");
        Friend friend3 = new Friend("Squidward");
        Friend friend4 = new Friend("Sandy");
        Friend friend5 = new Friend("Gary");

        System.out.println(Friend.numOfFriends);

        Math.round(3.99);

        Friend.showFriends();

        Dog dog = new Dog();
        Cat cat = new Cat();
        Plant plant = new Plant();

        System.out.println(dog.isAlive);
        System.out.println(cat.isAlive);
        System.out.println(plant.isAlive);
        System.out.println(dog.lives);
        System.out.println(cat.lives);
        dog.speak();
        cat.speak();
        plant.photosynthesize();

        Person person = new Person("Tom", "Riddle");
        person.showName();
        Student student = new Student("Harry", "Potter", 3.25);
        student.showName();
        System.out.println(student.gpa);
        student.showGPA();
        Employee employee = new Employee("Rubeus", "Hagrid", 50000);
        employee.showSalary();
    }
}
