package copyconstructor;
public class Person {
    String name;
    int id;

    // Person() {

    // }

    //Parametarized constructor
    Person(String _name,int _id) {
        name=_name;
        id=_id;
    }

    //Copy Constructor
    Person(Person p){
        name=p.name;
        id=p.id;
    }

    public static void main(String[] args) {
        Person p1=new Person("Sathvik",697390);
        Person p2=new Person(p1);

        System.out.println(p1.id+" "+p1.name);
        System.out.println(p2.id+" "+p2.name);
    }
}
