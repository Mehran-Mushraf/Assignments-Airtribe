package cafeInventory;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // reading input: provided for you
        Product[] products = new Product[10];  // an array with room for 10 products
        int count = 0;                         // how many products are stored so far
        int choice;
        do {
            System.out.println("\n--- Campus Cafe Inventory ---");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Total stock value");
            System.out.println("4. Average price");
            System.out.println("5. Restock a product");
            System.out.println("6. Duplicate a product");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();   // clears the leftover newline after nextInt()
            if (choice < 0 || choice > 6) {
                System.out.println("Invalid choice, try again.");
            }
            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();

                    if (count+1 > products.length) {
                        System.out.println("Stock is full, cannot add more products.");
                    } else if (price <= 0 ) {
                        System.out.println("Invalid price.");
                    } else if (quantity < 0) {
                        System.out.println("Invalid quantity.");
                    } else {
                        Product newProduct = new Product(name, price, quantity);
                        products[count] = newProduct;
                        count++;
                    }
                    break;
                case 2:
                    if (count == 0) {
                        System.err.println("There are no product available!");
                    } else {
                        for(int i=0; i<count; i++) {
                            System.out.print((i + 1) + ". ");
                            products[i].display();
                        }
                    }
                    break;
                case 3:
                    double total = 0.0;

                    if (count == 0) {
                        System.out.println("There is no product in the inventory!");
                    } else {
                        for (int i=0; i<count; i++) {
                            total += products[i].stockValue();
                        }
                        System.out.println(total);
                    }
                    break;
                case 4:
                    double sum = 0.0;
                    for (int i=0; i<count; i++) {
                        sum += products[i].price;
                    }

                    if (count == 0) {
                        System.out.println("No products available to calculate average price.");
                    } else {
                        System.out.println("Average price: " + (sum / count));
                        System.out.println("Rounded down. " + (int) (sum / count));
                    }
                    break;
                case 5:
                    System.out.print("Product number: ");
                    int num = sc.nextInt();
                    System.out.print("Quantity to add: ");
                    int extra = sc.nextInt();
                    sc.nextLine();

                    if (num > 0  && num <= count) {
                        if (extra > 0) {
                            products[num - 1].quantity += extra;
                        } else {
                            System.out.println("Invalid quantity.");
                        }
                    } else {
                        System.out.println("Invalid product number.");
                    }
                    break;
                case 6:
                    System.out.print("Product number: ");
                    int n = sc.nextInt();
                    sc.nextLine();

                    if (n > 0 && n <= count && count < products.length) {
                        Product product = new Product(products[n - 1]);
                        product.name = product.name + " (copy)";
                        products[count] = product;
                        count++;
                    } else {
                        System.out.println("Invalid product number or array is full.");
                    }
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
            }
        } while (choice != 0);
        System.out.println("Products created in total: " + Product.totalProducts);
    }
}