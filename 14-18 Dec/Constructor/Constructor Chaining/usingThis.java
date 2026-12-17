class Student {

    int id;
    String name;
    int age;

    Student() {
        this(101, "Rahul");
        System.out.println("Default constructor");
    }

    Student(int id, String name) {
        this.id = id;
        this.name = name;
        System.out.println("Parameterized constructor");
    }
}

public class usingThis {

    public static void main(String[] args) {

        Student s1 = new Student();

        System.out.println(s1.id);
        System.out.println(s1.name);
    }
}