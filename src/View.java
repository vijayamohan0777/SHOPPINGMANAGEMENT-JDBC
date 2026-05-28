
import java.util.Scanner;

public class View {

    Scanner sc = new Scanner(System.in);

    Controller controller = new Controller();

    public void start() {

        while (true) {

            System.out.println("\n===== SHOP MENU =====");

            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();

                    controller.addProduct(
                            name,
                            price,
                            quantity
                    );

                    break;

                case 2:

                    controller.displayProducts();

                    break;

                case 3:

                    System.out.print("Enter Product ID: ");

                    int searchId = sc.nextInt();

                    controller.searchProduct(searchId);

                    break;

                case 4:

                    System.out.print("Enter Product ID: ");
                    int updateId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();

                    System.out.print("Enter New Price: ");
                    double newPrice = sc.nextDouble();

                    System.out.print("Enter New Quantity: ");
                    int newQuantity = sc.nextInt();

                    controller.updateProduct(
                            updateId,
                            newName,
                            newPrice,
                            newQuantity
                    );

                    break;

                case 5:

                    System.out.print("Enter Product ID: ");

                    int deleteId = sc.nextInt();

                    controller.deleteProduct(deleteId);

                    break;

                case 6:

                    System.out.println("Thank You");

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}