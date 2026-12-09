// Task 6 (Part B - Lesson 2)
public class Main {
    // TODO: write the main method.
    //  1. Create the book with a constructor: Java Basics by Suda, 2024, isbn 978-0001
    //  2. Create shop "Campus Store" and add 3 products (use constructors, no dot assignment):
    //       P001 Notebook 59.5, stock 20
    //       P002 Pen      15.0, stock 50
    //       P003 Bag     250.0, stock 2
    //  3. Print the book's printInfo(), then P001's printInfo(), then the shop's printSummary()
    public static void main(String[] args){
        Book B1= new Book("978-0001","Java Basics","Suda",(2024));
        Product[] myproduct = new Product[3];
        myproduct [0] = new Product("P001","Notebook",59.5,20,"");
        myproduct [1] = new Product("P002","Pen",15.0,50,"");
        myproduct [2] = new Product("P003","Bag",250.0,2,"");

        Shop s1= new Shop("Campus Store");
        s1.addProduct(myproduct[0]);
        s1.addProduct(myproduct[1]);
        s1.addProduct(myproduct[2]);
        B1.printInfo();
        s1.items[0].printInfo();
        s1.printSummary();




    }
}
