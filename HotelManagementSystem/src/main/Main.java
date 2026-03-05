package main;

import service.HotelService;
import util.FileHandler;
import model.Holder;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Holder hotel = FileHandler.load();

        HotelService.hotel = hotel;

        int choice;
        int type;

        do{

            System.out.println("\n===== HOTEL MANAGEMENT =====");

            System.out.println("1.Display Room Details");
            System.out.println("2.Room Availability");
            System.out.println("3.Book Room");
            System.out.println("4.Order Food");
            System.out.println("5.Checkout");
            System.out.println("6.Exit");

            choice = sc.nextInt();

            switch(choice){

                case 1:

                    System.out.println("Enter Room Type (1-4)");

                    type = sc.nextInt();

                    HotelService.showFeatures(type);

                    break;

                case 2:

                    System.out.println("Enter Room Type (1-4)");

                    type = sc.nextInt();

                    HotelService.checkAvailability(type);

                    break;

                case 3:

                    System.out.println("Enter Room Type (1-4)");

                    type = sc.nextInt();

                    HotelService.bookRoom(type);

                    break;

                case 4:

                    HotelService.orderFood(1);

                    break;

                case 5:

                    HotelService.checkout(1);

                    break;
            }

        } while(choice != 6);

        FileHandler.save(HotelService.hotel);

        sc.close();
    }
}