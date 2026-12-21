class Chef{
    public void prepareFood() {
        System.out.println("Chef is preparing food");
    }
}class Cashier{
    public void processPayment() {
        System.out.println("Cashier is processing payment");
    }
}

class Waiter{
    public void serviceFood() {
        System.out.println("Waiter is serving food");
    }
}

class SRP{
    public static void main(String[] args){
        Chef chef = new Chef();
        Cashier cashier = new Cashier();
        Waiter waiter = new Waiter();

        chef.prepareFood();
        cashier.processPayment();
        waiter.serviceFood();
    }
}