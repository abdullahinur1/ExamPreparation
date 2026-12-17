public class Person {

    private String Name;//instance variable
    private static int numOfObjects;//static variable
//    int ID;

    Person(){
        this("Captain");
//        Name="Abdullahi";
//        numOfObjects++;

    }

    Person(String n){
        this.Name=n;
        numOfObjects++;
//        this.ID=I;
    }

     //gets and setters
    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }


    //display method
    public void Display(){ //instance method
        System.out.println("Name is: "+getName());

    }

    //display numOfObjects
    static void NumOfObjects(){
        System.out.println("numOfObjects are:" + numOfObjects);
    }


}
