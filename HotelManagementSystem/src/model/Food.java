package model;
import java.io.Serializable;

public class Food implements Serializable {

    public int itemNo;
    public int quantity;
    public double price;

    public Food(int itemNo, int quantity) {

        this.itemNo = itemNo;
        this.quantity = quantity;

        switch(itemNo) {

            case 1: price = quantity * 50; break;
            case 2: price = quantity * 60; break;
            case 3: price = quantity * 70; break;
            case 4: price = quantity * 30; break;
        }
    }
}