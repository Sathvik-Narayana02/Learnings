class StaticVariableDemo {

    int id;
    String name;

    static String company = "Google";

    public static void main(String[] args) {

        StaticVariableDemo e1 = new StaticVariableDemo();
        StaticVariableDemo e2 = new StaticVariableDemo();

        e1.id = 101;
        e1.name = "Rahul";

        e2.id = 102;
        e2.name = "Priya";

        System.out.println(e1.name + " " + company);
        System.out.println(e2.name + " " + company);

        StaticVariableDemo.company = "Microsoft";

        System.out.println(e1.name + " " + company);
        System.out.println(e2.name + " " + company);
    }
}