package Inheritance;

public class ElectronicDevice {
    private String brand;
    private boolean ison;


    ElectronicDevice(String TheBrand){
        this.brand=TheBrand;
        this.ison=false;
    }

    //getters and setters


    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public boolean isIson() {
        return ison;
    }

    public void setIson(boolean ison) {
        this.ison = ison;
    }

    //methods

    void turOn(){
        if (ison)
            return;
        else
            ison=true;

        System.out.println("Turning on:"+brand + "Device");
    }

    void turnoff(){
        if (!ison)
            return;
        else
            ison=false;
        System.out.println("Turning off:"+brand + "Device");
    }
}
