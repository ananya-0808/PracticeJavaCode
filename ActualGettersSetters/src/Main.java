public class Main {
    public static void main(String[] args){

        Car car = new Car("Charger", "Yellow", 10000);

        car.setColor("Blue");
        car.setPrice(50000);

        System.out.println(car.getColor() + " " + car.getModel() + " " + car.getPrice());

        Book book1 = new Book("The Fellowship of the Ring", 423);
        Book book2 = new Book("The Two Towers", 352);
        Book book3 = new Book("The Return of the King", 416);

        Book[] books = {book1, book2, book3};

        for(Book book : books){
            System.out.println(book.displayInfo());
        }

        Library library = new Library("NYC Public Library", 1897, books);
        library.displayInfo();
    }
}
