package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

       /* Topping meat = new Topping("Carne Asada", ToppingType.MEAT, true);
        Topping cheese = new Topping("Cheddar", ToppingType.CHEESE, true);
        Topping lettuce = new Topping("Lettuce", ToppingType.REGULAR, false);

        System.out.println(meat.getPrice(TacoSize.SINGLE));
        System.out.println(meat.getPrice(TacoSize.THREE_TACO));
        System.out.println(meat.getPrice(TacoSize.BURRITO));

        System.out.println(cheese.getPrice(TacoSize.SINGLE));
        System.out.println(cheese.getPrice(TacoSize.THREE_TACO));
        System.out.println(cheese.getPrice(TacoSize.BURRITO));

        System.out.println(lettuce.getPrice(TacoSize.SINGLE));

        Taco taco = new Taco(TacoSize.SINGLE, ShellType.values()[0], true);

        taco.addTopping(new Topping("Chicken", ToppingType.MEAT, false));
        taco.addTopping(new Topping("Cheese", ToppingType.CHEESE, true));

        System.out.println("Taco total: $" + taco.getPrice());

        Drink drink = new Drink("Sprite", DrinkSize.MEDIUM);
        System.out.println(drink.getPrice());

        ChipsAndSalsa chips = new ChipsAndSalsa();
        System.out.println(chips.getPrice());

        Order order = new Order();

        order.addProduct(taco);
        order.addProduct(drink);
        order.addProduct(chips);

        System.out.println("Order Total: $11
     " + order.getTotal());

        ReceiptManager receiptManager = new ReceiptManager();
       receiptManager.saveReceipt(order); */

        UserInterface ui = new UserInterface();
        ui.display();

    }
}