class InstanceVariableDemo {

    int id;
    String name;

    public static void main(String[] args) {

        InstanceVariableDemo s1 = new InstanceVariableDemo();
        InstanceVariableDemo s2 = new InstanceVariableDemo();

        s1.id = 101;
        s1.name = "Rahul";

        s2.id = 102;
        s2.name = "Priya";

        System.out.println(s1.id + " " + s1.name);
        System.out.println(s2.id + " " + s2.name);
    }
}