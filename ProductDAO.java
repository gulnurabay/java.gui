import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class ProductDAO {


    public void loadProducts(DefaultTableModel model) {

        String sql = "SELECT id, product_name, category_id, price FROM products ORDER BY id";

        model.setRowCount(0);

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {

                model.addRow(new Object[]{
                        result.getInt("id"),
                        result.getString("product_name"),
                        result.getInt("category_id"),
                        result.getDouble("price")
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Database error: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }




    public void addProduct(String name, int categoryId, double price) {
        String sql = "INSERT INTO products (product_name, category_id, price) VALUES (?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, name);
            statement.setInt(2, categoryId);
            statement.setDouble(3, price);

            statement.executeUpdate();
            System.out.println("Товар успешно добавлен!");

        } catch (SQLException e) {
            System.out.println("Ошибка при добавлении товара: " + e.getMessage());
        }
    }


    public void showProducts() {
        String sql = "SELECT * FROM products ORDER BY id";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                System.out.println(
                        "ID: " + result.getInt("id") +
                                " | Название: " + result.getString("product_name") +
                                " | Категория: " + result.getInt("category_id") +
                                " | Цена: " + result.getDouble("price")
                );
            }

        } catch (SQLException e) {
            System.out.println("Ошибка при выводе товаров: " + e.getMessage());
        }
    }


    public void updateProduct(int id, String name, int categoryId, double price) {
        String sql = "UPDATE products SET product_name = ?, category_id = ?, price = ? WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, name);
            statement.setInt(2, categoryId);
            statement.setDouble(3, price);
            statement.setInt(4, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Товар успешно изменён!");
            } else {
                System.out.println("Товар не найден!");
            }

        } catch (SQLException e) {
            System.out.println("Ошибка при изменении товара: " + e.getMessage());
        }
    }


    public void deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);

            int rows = statement.executeUpdate();

            if (rows > 0) {
                System.out.println("Товар успешно удалён!");
            } else {
                System.out.println("Товар не найден!");
            }

        } catch (SQLException e) {
            System.out.println("Ошибка при удалении товара: " + e.getMessage());
        }
    }
}
