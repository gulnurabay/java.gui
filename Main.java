//import java.sql.Connection;
//import java.sql.SQLException;
//
//public class Main {
//    public static void main(String[] args) {
//
//        try (Connection connection = DBConnection.getConnection()) {
//            System.out.println("Database connected successfully!");
//
//        } catch (SQLException e) {
//            System.out.println("Database connection failed!");
//            e.printStackTrace();
//        }
//    }
//}


//
//import java.util.Scanner;
//
//public class Main {
//
//    public static void main(String[] args) {
//
//        Scanner scanner = new Scanner(System.in);
//        ProductDAO productDAO = new ProductDAO();
//
//        while (true) {
//            System.out.println("WAREHOUSE MANAGEMENT");
//            System.out.println("1. Add product");
//            System.out.println("2. Show products");
//            System.out.println("3. Update product");
//            System.out.println("4. Delete product");
//            System.out.println("0. Exit");
//            System.out.print("Choose option: ");
//
//            int choice = scanner.nextInt();
//            scanner.nextLine();
//
//            switch (choice) {
//
//                case 1:
//                    System.out.print("Enter product name: ");
//                    String name = scanner.nextLine();
//
//                    System.out.print("Enter category ID: ");
//                    int categoryId = scanner.nextInt();
//
//                    System.out.print("Enter price: ");
//                    double price = scanner.nextDouble();
//
//                    productDAO.addProduct(name, categoryId, price);
//                    break;
//
//                case 2:
//                    productDAO.showProducts();
//                    break;
//
//                case 3:
//                    System.out.print("Enter product ID: ");
//                    int updateId = scanner.nextInt();
//                    scanner.nextLine();
//
//                    System.out.print("Enter new name: ");
//                    String newName = scanner.nextLine();
//
//                    System.out.print("Enter new category ID: ");
//                    int newCategoryId = scanner.nextInt();
//
//                    System.out.print("Enter new price: ");
//                    double newPrice = scanner.nextDouble();
//
//                    productDAO.updateProduct(
//                            updateId, newName, newCategoryId, newPrice
//                    );
//                    break;
//
//                case 4:
//                    System.out.print("Enter product ID: ");
//                    int deleteId = scanner.nextInt();
//
//                    productDAO.deleteProduct(deleteId);
//                    break;
//
//                case 0:
//                    System.out.println("Program finished!");
//                    scanner.close();
//                    return;
//
//                default:
//                    System.out.println("Invalid option!");
//            }
//        }
//    }
//}
//
//import java.sql.Connection;
//import java.sql.SQLException;
//
//public class Main {
//    public static void main(String[] args) {
//
//        try (Connection connection = DBConnection.getConnection()) {
//
//            System.out.println("Подключение успешно!");
//            System.out.println("Текущая база: " +
//                    connection.getCatalog());
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//}

//
//import java.sql.Connection;
//import java.sql.Statement;
//import java.sql.SQLException;
//
//public class Main {
//    public static void main(String[] args) {
//
//        String sql = """
//            CREATE TABLE IF NOT EXISTS categories (
//                id SERIAL PRIMARY KEY,
//                category_name VARCHAR(100) NOT NULL
//            );
//
//            CREATE TABLE IF NOT EXISTS products (
//                id SERIAL PRIMARY KEY,
//                product_name VARCHAR(100) NOT NULL,
//                category_id INTEGER REFERENCES categories(id),
//                price NUMERIC(10, 2) NOT NULL
//            );
//
//            """;
//
//        try (Connection connection = DBConnection.getConnection();
//             Statement statement = connection.createStatement()) {
//
//            for (String query : sql.split(";")) {
//                if (!query.isBlank()) {
//                    statement.execute(query);
//                }
//            }
//
//            System.out.println("Tables created in warehouse_db!");
//
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//    }
//}

//
//
//import java.util.Scanner;
//
//public class Main {
//
//    public static void main(String[] args) {
//
//        Scanner scanner = new Scanner(System.in);
//        ProductDAO productDAO = new ProductDAO();
//
//        while (true) {
//            System.out.println("WAREHOUSE MANAGEMENT ");
//            System.out.println("1. Add product");
//            System.out.println("2. Show products");
//            System.out.println("3. Update product");
//            System.out.println("4. Delete product");
//            System.out.println("0. Exit");
//            System.out.print("Choose option: ");
//
//            int choice = scanner.nextInt();
//            scanner.nextLine();
//
//            switch (choice) {
//
//                case 1:
//                    System.out.print("Enter product name: ");
//                    String name = scanner.nextLine();
//
//                    System.out.print("Enter category ID: ");
//                    int categoryId = scanner.nextInt();
//
//                    System.out.print("Enter price: ");
//                    double price = scanner.nextDouble();
//
//                    productDAO.addProduct(name, categoryId, price);
//                    break;
//
//                case 2:
//                    productDAO.showProducts();
//                    break;
//
//                case 3:
//                    System.out.print("Enter product ID: ");
//                    int updateId = scanner.nextInt();
//                    scanner.nextLine();
//
//                    System.out.print("Enter new name: ");
//                    String newName = scanner.nextLine();
//
//                    System.out.print("Enter new category ID: ");
//                    int newCategoryId = scanner.nextInt();
//
//                    System.out.print("Enter new price: ");
//                    double newPrice = scanner.nextDouble();
//
//                    productDAO.updateProduct(
//                            updateId, newName, newCategoryId, newPrice
//                    );
//                    break;
//
//                case 4:
//                    System.out.print("Enter product ID: ");
//                    int deleteId = scanner.nextInt();
//
//                    productDAO.deleteProduct(deleteId);
//                    break;
//
//                case 0:
//                    System.out.println("Program finished!");
//                    scanner.close();
//                    return;
//
//                default:
//                    System.out.println("Invalid option!");
//            }
//        }
//    }
//}


import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Dashboard dashboard = new Dashboard();
            dashboard.setVisible(true);
        });

    }
}
