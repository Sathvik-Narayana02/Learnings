package constructoroverloading;
public class Student {
    String name;
    int age;

    Student() {
        name = "Unknown";
        age = 0;
    }

    Student(String name) {
        this.name = name;
        age = 0;
    }

    Student(String name, int age) {
        this.name=name;
        this.age=age;
    }

    void display() {
        System.out.println(name+ " " +age);
    }

    public static void main(String[] args){
        Student s1 = new Student();
        Student s2 = new Student("Sathvik");
        Student s3 = new Student("Vikas",22);

        s1.display();
        s2.display();
        s3.display();
    }

}
