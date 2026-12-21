interface IVegetarianMenu {
    void getVegItems();
}

interface INonVegetarianMenu {
    void getNonVegItems();
}

class VegetarianMenu implements IVegetarianMenu {
    @Override
    public void getVegItems() {
        System.out.println("Paneer Butter Masala");
    }
}

class NonVegetarianMenu implements INonVegetarianMenu {
    @Override
    public void getNonVegItems() {
        System.out.println("Chicken Tikka");
    }
}


public class ISP {
    public static void main(String[] args) {
        VegetarianMenu veg = new VegetarianMenu();
        NonVegetarianMenu nonVeg = new NonVegetarianMenu();

        veg.getVegItems();
        nonVeg.getNonVegItems();
    }
}
