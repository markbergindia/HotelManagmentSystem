package model;

public class DoubleRoom extends SingleRoom {

    public String name2;
    public String contact2;
    public String gender2;

    public DoubleRoom(){}

    public DoubleRoom(String name,String contact,String gender,
                      String name2,String contact2,String gender2){

        super(name,contact,gender);

        this.name2 = name2;
        this.contact2 = contact2;
        this.gender2 = gender2;
    }
}