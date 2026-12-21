package encapsulation;
class Student {
    private int age;

    public void setAge(int age) {
        if (age >= 5 && age <= 100) {
            this.age = age;
        } else {
            System.out.println("Invalid age!");
        }
    }

    public int getAge() {
        return age;
    }
}

public class ValidationDemo {
    public static void main(String[] args) {

        Student s = new Student();

        s.setAge(20);
        System.out.println("Age: " + s.getAge());

        s.setAge(-5);
        System.out.println("Age: " + s.getAge());
    }
}
