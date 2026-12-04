package org.example;

import javax.swing.tree.DefaultTreeCellRenderer;
import java.util.Scanner;
public class UserInterface {
    private Scanner scanner;
    private ReceiptManager receiptManager;

    public UserInterface() {
        this.scanner = new Scanner(System.in);
        this.receiptManager = new ReceiptManager();
    }
    //Keep asking for input until the user enter a valid integer
    private  int getValidInput() {
        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a number:");
            scanner.nextLine();
        }
        //cler the leftover newlines after reading the number
        int choice = scanner.nextInt();
        scanner.nextLine();

        return choice;
    }

    public void display() {
        boolean running = true;

        while (running) {
            System.out.println("\nWelcome to Taco-Licious!");
            System.out.println("1) New Order");
            System.out.println("0) Exit");
            System.out.println("Select an option: ");

            int choice = getValidInput();


            switch (choice) {
                case 1:
                    newOrder();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option.");

            }
        }
    }

    public void newOrder() {
        Order order = new Order();
        boolean ordering = true;

        while (ordering) {
            System.out.println("\nNewOrder");
            System.out.println("1) Add Taco");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips and Salsa");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.println(" Select an option: ");

            int choice = getValidInput();

            switch (choice) {
                case 1:
                    addTaco(order);
                    break;
                case 2:
                    addDrinks(order);
                    break;
                case 3:
                    addChipsAndSalsa(order);
                    break;
                case 4:
                   if (order.getProducts().isEmpty()) {
                       System.out.println("Your order is empty.");
                   } else {
                       checkout(order);
                       ordering = false;
                   }
                    break;
                case 0:
                    ordering = false;
                    break;
                default:
                    System.out.println("Invalid option.");


            }
        }
    }

    private void addChipsAndSalsa(Order order) {
        System.out.println("Select your salsa");
        System.out.println("1) Salsa Verde");
        System.out.println("2) Salsa Roja");
        System.out.println("3) Chipotle");
        System.out.println("4) Habanero");
        System.out.println("5) Extra Hot");

        int choice = getValidInput();
        String salsa;

        switch (choice) {
            case 1:
                salsa = "Salsa Verde";
                break;
            case 2:
                salsa = "Salsa Roja";
                break;
            case 3:
                salsa = "Chipotle";
                break;
            case 4:
                salsa = "Habanero";
                break;
            case 5:
                salsa = "Extra Hot";
                break;
            default:
                System.out.println("Invalid salsa choice");
                return;
        }
        order.addProduct(new ChipsAndSalsa(salsa));
        System.out.println("Chips and salsa added.");
    }

    public void addTaco(Order order) {
        System.out.println("\nSelect Taco Size");
        System.out.println("1) Single Taco - $3.50");
        System.out.println("2) Three Tacos - 5.00");
        System.out.println("3) Burrito - 8.50");

        int choice = getValidInput();

        TacoSize size;

        switch (choice) {
            case 1:
                size = TacoSize.SINGLE;
                break;
            case 2:
                size = TacoSize.THREE_TACO;
                break;
            case 3:
                size = TacoSize.BURRITO;
                break;
            default:
                System.out.println("Invalid size.");
                return;
        }
        System.out.println("\nSelect Shell Type");

            ShellType[] shells = ShellType.values();

            for (int i = 0; i < shells.length; i++) {
                System.out.println((i + 1) + ")" + shells[i]);
            }
            int shellChoice = getValidInput();

            if (shellChoice < 1 || shellChoice > shells.length) {
                System.out.println("Invalid shell type.");
                return;
            }
            ShellType shell = shells[shellChoice - 1];

        System.out.println("Would you like your taco covered in salsa and queso? (yes/no)");
        String answer = scanner.nextLine();

        boolean covered = answer.equalsIgnoreCase("yes");

        Taco taco = new Taco(size, shell, covered);

        System.out.println("\nSelect Meat");
        System.out.println("1) POLLO (Chicken)");
        System.out.println("2) Carne Asada");
        System.out.println("3) Al Pastor");
        System.out.println("4) Carnitas");
        System.out.println("5) Chorizo");
        System.out.println("6) Pescado");
        System.out.println("7) No Meat");


        int meatChoice = getValidInput();
        String meatName = "";
        switch (meatChoice) {
            case 1:
                meatName ="Pollo (Chicken)";
                break;
            case 2:
                meatName = "Carne Asada";
                break;
            case 3:
                meatName = "Al Pastor";
                break;
            case 4:
                meatName = "Carnitas";
                break;
            case 5:
                meatName = "Chorizo";
                break;
            case 6:
                meatName = "Pescado";
                break;
            case 7:
                break;
            default:
                System.out.println("Invalid meat selections.");
                return;
        }
                if (meatChoice >= 1 && meatChoice <= 6) {
                    System.out.println("Would you like extra meat? (yes/no)");
                    String extraMeat = scanner.nextLine();
                    boolean extra = extraMeat.equalsIgnoreCase("yes");
                    taco.addTopping(new Topping(meatName, ToppingType.MEAT, extra));

                }

        System.out.println("\nSelect Cheese");
        System.out.println("1) Cheddar");
        System.out.println("2) Monterey Jack");
        System.out.println("3) Queso Fresco");
        System.out.println("4) pepper Jack");
        System.out.println("5) no Cheese");

        int cheeseChoice = getValidInput();
        String cheeseName = "";

        switch (cheeseChoice) {
            case 1:
                cheeseName = "Chedder";
                break;
            case 2:
                cheeseName = "Monterey Jack";
                break;
            case 3:
                cheeseName = "Queso Fresco";
                break;
            case 4:
                cheeseName = "Pepper Jack";
                break;
            case 5:
                break;
            default:
                System.out.println("Invalid cheese select.");
                return;
        }
            if (cheeseChoice >= 1 && cheeseChoice <= 4) {
                System.out.println("Would you like extra cheese?  (yes/no)");
                String extraCheese = scanner.nextLine();

                boolean extra = extraCheese.equalsIgnoreCase("yes");
                taco.addTopping(new Topping(cheeseName,ToppingType.CHEESE, extra));
            }
            String[] regularToppings = {
                    "lettuce",
                    "Tomatoes",
                    "Onion",
                    "Cilantro",
                    "Jalapenos",
                    "Pico de Gallo",
                    "Sour cream",

            };
            for (String topping : regularToppings) {
                System.out.println("Would you like " + topping + "? (yes/no)");
                String answerTopping = scanner.nextLine();

                if (answerTopping.equalsIgnoreCase("yes")) {
                    taco.addTopping(new Topping(topping,ToppingType.REGULAR, false));
                }
            }
                    order.addProduct(taco);
                    System.out.println("Taco added to order");
        }
   public void addDrinks(Order order) {
       System.out.println("\nSelect Drink: ");
       System.out.println("1) Coca-Cola");
       System.out.println("2) Sprite");
       System.out.println("3) Fanta");
       System.out.println("4) Jarritos");
       System.out.println("5) Horchata");
       System.out.println("6) Water");

       int drinkChoice = getValidInput();
       String name = "";

       switch (drinkChoice) {
           case 1:
               name = "Coca-Cola";
               break;
           case 2:
               name = "Sprite";
               break;
           case 3:
               name = "Fanta";
               break;
           case 4:
               name = "Jarritos";
               break;
           case 5:
               name = "Horchata";
               break;
           case 6:
               name = "Water";
               break;
           default:
               System.out.println("Invalid drink selection.");
               return;
       }


       System.out.println("\nSelect drink name:");
       System.out.println("1) small - $2.00");
       System.out.println("2) Medium - $2.50");
       System.out.println("3) Large - $3.00");

       int choice = getValidInput();

       DrinkSize size;

       switch (choice) {
           case 1:
               size = DrinkSize.SMALL;
               break;
           case 2:
               size = DrinkSize.MEDIUM;
               break;
           case 3:
               size = DrinkSize.LARGE;
               break;
           default:
               System.out.println("Invalid drink size.");
               return;
       }
           Drink drink = new Drink(name, size);
           order.addProduct(drink);
           System.out.println("Drink added to order.");
   }
   //Display the order summary and allows the usr to confirm or cancel
public boolean checkout(Order order) {
    System.out.println("\nOrder summary");

    for (Product product : order.getProducts()) {
        System.out.println(product.getName());
        System.out.println("Price: $" + product.getPrice());
        System.out.println();
    }
    //Only save the receipt if the customer confirm the order
    System.out.println("Total: $" + order.getTotal());
    System.out.println("Confirm order? (yes/no)");
    String confirm = scanner.nextLine();

    if (confirm.equalsIgnoreCase("yes")) {
        receiptManager.saveReceipt(order);
        System.out.println("order confirmed!");
        return true;
    } else {
        System.out.println("Checkout canceled");
        return false;
    }
}
    }

