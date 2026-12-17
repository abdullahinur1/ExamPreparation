package Inheritance;

public class Laptop extends ElectronicDevice{
     int ramSize;
    public Laptop(String brand,int ramSize){
        super(brand);
        this.ramSize=ramSize;
    }

    public int getRamSize() {
        return ramSize;
    }

    public void setRamSize(int ramSize) {
        this.ramSize = ramSize;
    }
}
