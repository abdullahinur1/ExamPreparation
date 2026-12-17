//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Person Per1=new Person("Abdirahman");
    Person Per2=new Person("Abdishakur");
    Person Per3=new Person("Abdiqani");
//    Per1.setName("Abdul");
//    Per1.setName("Xamdi");
    Per1.Display();
    Per2.Display();
    Per3.setName("AbdiQani walaalkis");
    System.out.println(Per3.getName());

    Person.NumOfObjects();


}
