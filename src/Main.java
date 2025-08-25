public class Main {
    public static void main(String[] args){

        //Aggregation = Represents a "has-a" relationship between objects
        //              One object contains another object as part of its structure,
        //              but the contained object/s can exist independently.

        Book book1 = new Book("The Summer I Turned Pretty", 350);
        Book book2 = new Book("The Old Man and the Sea", 130);
        Book book3 = new Book("Norwegian Wood", 400);

        Book[] books = {book1, book2, book3};

//        for(Book book : books){
//            System.out.println(book.displayInfo());
//        }

        Library library = new Library("Orbach Library", 1991, books);

        library.displayInfo();



    }
}