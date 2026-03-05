package model;
import java.io.Serializable;

public class Holder implements Serializable {

    public DoubleRoom luxuryDoubleRoom[] = new DoubleRoom[10];
    public DoubleRoom deluxeDoubleRoom[] = new DoubleRoom[20];

    public SingleRoom luxurySingleRoom[] = new SingleRoom[10];
    public SingleRoom deluxeSingleRoom[] = new SingleRoom[20];
}