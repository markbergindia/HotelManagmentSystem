package model;
import java.io.Serializable;
import java.util.ArrayList;

public class SingleRoom implements Serializable {

    public String name;
    public String contact;
    public String gender;

    public ArrayList<Food> food = new ArrayList<>();

    public SingleRoom() {}

    public SingleRoom(String name,String contact,String gender){

        this.name = name;
        this.contact = contact;
        this.gender = gender;
    }
}