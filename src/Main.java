import java.util.Scanner;

class Product {
    String name;
    double price;
    int amount;

    public Product(String name, double price, int amount) {
        this.name = name;
        this.price = price;
        this.amount = amount;
    }
}

class SuperMarket {
    Product bread;
    Product fruit;
    Product cheese;
    Product toiletPaper;

    public SuperMarket(Product bread, Product fruit, Product cheese, Product toiletPaper) {
        this.bread = bread;
        this.fruit = fruit;
        this.cheese = cheese;
        this.toiletPaper = toiletPaper;
    }

    public void buyItem(Product product, int amount) {
        if (amount <= product.amount) {
            product.amount = product.amount - amount;
            double totalPrice = amount * product.price;

            System.out.println("You bought " + amount + " " + product.name +
                    " for " + totalPrice + " euro");
        } else {
            System.out.println("You cannot buy " + amount + " " + product.name +
                    ", we only have " + product.amount + " " + product.name +
                    " in stock.");
        }
    }

    public void buyBread(int amount) {
        buyItem(this.bread, amount);
    }

    public void buyFruit(int amount) {
        buyItem(this.fruit, amount);
    }

    public void buyCheese(int amount) {
        buyItem(this.cheese, amount);
    }

    public void buyToiletPaper(int amount) {
        buyItem(this.toiletPaper, amount);
    }
}

class Customer {
    String name;
    SuperMarket superMarket;

    public Customer(String name) {
        this.name = name;
    }

    public void goToSuperMarket(SuperMarket superMarket) {
        this.superMarket = superMarket;
    }

    public void buyItem(String productName, int amount) {
        if (this.superMarket == null) {
            System.out.println("Select a supermarket to go to first");
            return;
        }

        if (productName.equals("bread")) {
            superMarket.buyBread(amount);
        } else if (productName.equals("fruit")) {
            superMarket.buyFruit(amount);
        } else if (productName.equals("cheese")) {
            superMarket.buyCheese(amount);
        } else if (productName.equals("toiletpaper")) {
            superMarket.buyToiletPaper(amount);
        } else {
            System.out.println("Product not found");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Product bread = new Product("bread", 2.0, 10);
        Product fruit = new Product("fruit", 1.5, 20);
        Product cheese = new Product("cheese", 3.0, 5);
        Product toiletPaper = new Product("toiletpaper", 4.0, 8);

        SuperMarket supermarket = new SuperMarket(bread, fruit, cheese, toiletPaper);
        Customer customer = new Customer("Ali");

        Scanner scanner = new Scanner(System.in);

        System.out.println("Which product do you want to buy?");
        String productName = scanner.nextLine();

        System.out.println("How many do you want to buy?");
        int amount = scanner.nextInt();

        customer.goToSuperMarket(supermarket);
        customer.buyItem(productName.toLowerCase(), amount);

        scanner.close();
    }
}