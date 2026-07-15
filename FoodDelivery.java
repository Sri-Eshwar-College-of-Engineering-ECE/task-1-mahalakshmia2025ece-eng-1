abstract class FoodItem {
    String foodName;
    double basePrice;

    FoodItem(String foodName, double basePrice) {
        this.foodName = foodName;
        this.basePrice = basePrice;
    }

    abstract double calculatePrice();
}

class Pizza extends FoodItem {
    Pizza(String foodName, double basePrice) {
        super(foodName, basePrice);
    }

    double calculatePrice() {
        return basePrice * 1.10;
    }
}

class Burger extends FoodItem {
    Burger(String foodName, double basePrice) {
        super(foodName, basePrice);
    }

    double calculatePrice() {
        return basePrice + 30;
    }
}

class Biryani extends FoodItem {
    Biryani(String foodName, double basePrice) {
        super(foodName, basePrice);
    }

    double calculatePrice() {
        return basePrice + 50;
    }
}

public class FoodDelivery {
    public static void main(String[] args) {

        Pizza p = new Pizza("Pizza", 250);
        Burger b = new Burger("Burger", 180);
        Biryani br = new Biryani("Biryani", 300);

        FoodItem[] food = {p, b, br};

        for (FoodItem f : food) {
            System.out.println(f.foodName + " : " + f.calculatePrice());
        }
    }
}