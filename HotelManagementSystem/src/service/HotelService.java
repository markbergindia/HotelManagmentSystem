package service;

import model.*;
import java.util.Scanner;

public class HotelService {

    public static Holder hotel = new Holder();

    static Scanner sc = new Scanner(System.in);

    public static void showFeatures(int type){

        switch(type){

            case 1:
                System.out.println("Luxury Double Room");
                System.out.println("AC + Breakfast");
                System.out.println("Price : 4000");
                break;

            case 2:
                System.out.println("Deluxe Double Room");
                System.out.println("Price : 3000");
                break;

            case 3:
                System.out.println("Luxury Single Room");
                System.out.println("Price : 2200");
                break;

            case 4:
                System.out.println("Deluxe Single Room");
                System.out.println("Price : 1200");
                break;
        }
    }

    public static void checkAvailability(int type){

        int count = 0;

        switch(type){

            case 1:
                for(DoubleRoom r : hotel.luxuryDoubleRoom)
                    if(r == null) count++;
                break;

            case 2:
                for(DoubleRoom r : hotel.deluxeDoubleRoom)
                    if(r == null) count++;
                break;

            case 3:
                for(SingleRoom r : hotel.luxurySingleRoom)
                    if(r == null) count++;
                break;

            case 4:
                for(SingleRoom r : hotel.deluxeSingleRoom)
                    if(r == null) count++;
                break;
        }

        System.out.println("Available Rooms : "+count);
    }

    public static void bookRoom(int type){

        System.out.println("Enter Customer Name : ");
        String name = sc.next();

        System.out.println("Enter Contact : ");
        String contact = sc.next();

        System.out.println("Enter Gender : ");
        String gender = sc.next();

        if(type == 3){

            hotel.luxurySingleRoom[0] =
                    new SingleRoom(name,contact,gender);

        } else if(type == 4){

            hotel.deluxeSingleRoom[0] =
                    new SingleRoom(name,contact,gender);
        }

        System.out.println("Room Booked Successfully!");
    }

    public static void orderFood(int roomNo){
    	
    	 if(hotel.luxurySingleRoom[0] == null){
    	        System.out.println("Room not booked yet!");
    	        return;
    	    }

        System.out.println("Menu");

        System.out.println("1.Sandwich 50");
        System.out.println("2.Pasta 60");
        System.out.println("3.Noodles 70");
        System.out.println("4.Coke 30");

        int item = sc.nextInt();

        System.out.println("Quantity : ");

        int qty = sc.nextInt();

        hotel.luxurySingleRoom[0].food.add(new Food(item,qty));

        System.out.println("Food Ordered Successfully");
    }

    public static void checkout(int roomNo){

        SingleRoom r = hotel.luxurySingleRoom[0];
        
        if(r == null){
            System.out.println("Room not booked yet!");
            return;
        }

        double total = 2200;

        for(Food f : r.food){

            total += f.price;
        }
        
        System.out.println("\n======= BILL =======");
        System.out.println("Room Charge : 2200");

        for(Food f : r.food){
            System.out.println("Food Item Price : " + f.price);
        }


        System.out.println("Total Bill : "+total);

        hotel.luxurySingleRoom[0] = null;

        System.out.println("Checkout Successful");
    }
}