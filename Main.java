import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductDAO dao = new ProductDAO();

        int choice;

        do {

            System.out.println("\n===== PRODUCT INVENTORY SYSTEM =====");

            System.out.println("1. Add Product");

            System.out.println("2. View Products");

            System.out.println("3. Update Product");

            System.out.println("4. Delete Product");

            System.out.println("5. Exit");

            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    dao.insertProduct();
                    break;

                case 2:
                    dao.displayProducts();
                    break;

                case 3:
                    dao.updateProduct();
                    break;

                case 4:
                    dao.deleteProduct();
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 5);

        sc.close();
    }
}