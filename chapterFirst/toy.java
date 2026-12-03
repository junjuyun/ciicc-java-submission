package chapterFirst;
import java.util.Random;
import java.util.ArrayList;

public class toy {

    /**
     * Toy Object
     * has property of name, brand, price, quantity
     * with a method of setPrice() where you can change
     * the price state of Toy Object
     */
    
    String name;
    String brand;
    double price;
    int quantity;

    void setPrice(double price2) {
        this.price = price2;
    }



    public static void main(String[] args) {
        // create an instance of a toy class = toy object
        /* Multi
        * line
        * comment 
        */
        toy toy1 = new toy();
        toy1.name = "Rare Pink";
        toy1.brand = "Labubu";
        toy1.price = 4500;
        toy1.quantity = 12;
        toy1.setPrice((toy1.price*0.5));
        System.out.println(toy1.price);

        Random r = new Random();
        System.out.println(r.nextInt());
        ArrayList al = new ArrayList<>();
    }
}