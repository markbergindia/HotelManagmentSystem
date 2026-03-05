package util;

import java.io.*;
import model.Holder;

public class FileHandler {

    public static void save(Holder hotel) {

        try {

            ObjectOutputStream oos =
                    new ObjectOutputStream(
                            new FileOutputStream("backup.dat"));

            oos.writeObject(hotel);

        } catch(Exception e){

            System.out.println("Error saving file");
        }
    }

    public static Holder load() {

        try {

            ObjectInputStream ois =
                    new ObjectInputStream(
                            new FileInputStream("backup.dat"));

            return (Holder) ois.readObject();

        } catch(Exception e){

            return new Holder();
        }
    }
}