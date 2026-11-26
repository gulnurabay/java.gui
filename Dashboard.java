
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class Dashboard extends JFrame {

    private JTable productTable;
    private DefaultTableModel tableModel;

    private ProductDAO productDAO = new ProductDAO();

    public Dashboard() {

        setTitle("Warehouse Management System");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());


        JPanel sidebar = new JPanel();
        sidebar.setBackground(new Color(35, 45, 65));
        sidebar.setPreferredSize(new Dimension(220, 700));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));

        JLabel logo = new JLabel("  WAREHOUSE");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 22));
        logo.setBorder(
                BorderFactory.createEmptyBorder(30, 10, 40, 10)
        );

        JButton dashboardBtn = createButton("Dashboard");
        JButton productsBtn = createButton("Products");
        JButton suppliersBtn = createButton("Suppliers");
        JButton settingsBtn = createButton("Settings");

        sidebar.add(logo);
        sidebar.add(dashboardBtn);
        sidebar.add(productsBtn);
        sidebar.add(suppliersBtn);
        sidebar.add(settingsBtn);


        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(245, 247, 250));
        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        );

        JLabel title = new JLabel("Product Management");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(35, 45, 65));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.add(title, BorderLayout.WEST);



        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.LEFT)
        );
        buttonPanel.setOpaque(false);

        JButton addBtn = new JButton("Add");
        JButton editBtn = new JButton("Edit");
        JButton deleteBtn = new JButton("Delete");
        JButton refreshBtn = new JButton("Refresh");

        buttonPanel.add(addBtn);
        buttonPanel.add(editBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(refreshBtn);



        String[] columns = {
                "ID",
                "Product Name",
                "Category ID",
                "Price"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        productTable = new JTable(tableModel);
        productTable.setRowHeight(30);
        productTable.setFont(new Font("Arial", Font.PLAIN, 14));
        productTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        productTable.getTableHeader().setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        productTable.getTableHeader().setBackground(
                new Color(225, 230, 238)
        );

        JScrollPane scrollPane = new JScrollPane(productTable);


        productDAO.loadProducts(tableModel);

        addBtn.addActionListener(e -> addProduct());

        editBtn.addActionListener(e -> editProduct());

        deleteBtn.addActionListener(e -> deleteProduct());

        refreshBtn.addActionListener(e -> refreshProducts());


        JPanel centerPanel = new JPanel(new BorderLayout(10, 15));
        centerPanel.setOpaque(false);

        centerPanel.add(buttonPanel, BorderLayout.NORTH);
        centerPanel.add(scrollPane, BorderLayout.CENTER);

        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);


        add(sidebar, BorderLayout.WEST);
        add(mainPanel, BorderLayout.CENTER);
    }


    private void addProduct() {

        Object[] data = showProductForm(
                "Add New Product",
                "",
                "",
                ""
        );

        if (data == null) {
            return;
        }

        String name = (String) data[0];
        int categoryId = (int) data[1];
        double price = (double) data[2];

        productDAO.addProduct(name, categoryId, price);

        refreshProducts();
    }


    private void editProduct() {

        int selectedRow = productTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a product to edit!",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int modelRow = productTable.convertRowIndexToModel(selectedRow);

        int id = Integer.parseInt(
                tableModel.getValueAt(modelRow, 0).toString()
        );

        String name = tableModel.getValueAt(modelRow, 1).toString();

        String categoryId = tableModel.getValueAt(modelRow, 2).toString();

        String price = tableModel.getValueAt(modelRow, 3).toString();

        Object[] data = showProductForm(
                "Edit Product",
                name,
                categoryId,
                price
        );

        if (data == null) {
            return;
        }

        String newName = (String) data[0];
        int newCategoryId = (int) data[1];
        double newPrice = (double) data[2];

        productDAO.updateProduct(
                id,
                newName,
                newCategoryId,
                newPrice
        );

        refreshProducts();
    }


    private void deleteProduct() {

        int selectedRow = productTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a product to delete!",
                    "Warning",
                    JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int modelRow = productTable.convertRowIndexToModel(selectedRow);

        int id = Integer.parseInt(
                tableModel.getValueAt(modelRow, 0).toString()
        );

        String name = tableModel.getValueAt(modelRow, 1).toString();

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete \"" + name + "\"?",
                "Confirm Delete",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmation == JOptionPane.YES_OPTION) {

            productDAO.deleteProduct(id);

            refreshProducts();
        }
    }


    private Object[] showProductForm(
            String title,
            String initialName,
            String initialCategory,
            String initialPrice
    ) {

        JTextField nameField = new JTextField(initialName);
        JTextField categoryField = new JTextField(initialCategory);
        JTextField priceField = new JTextField(initialPrice);

        JPanel panel = new JPanel(new GridLayout(0, 2, 10, 10));

        panel.add(new JLabel("Product Name:"));
        panel.add(nameField);

        panel.add(new JLabel("Category ID:"));
        panel.add(categoryField);

        panel.add(new JLabel("Price:"));
        panel.add(priceField);

        int result = JOptionPane.showConfirmDialog(
                this,
                panel,
                title,
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE
        );

        if (result != JOptionPane.OK_OPTION) {
            return null;
        }

        String name = nameField.getText().trim();

        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Product name cannot be empty!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return null;
        }

        try {

            int categoryId = Integer.parseInt(
                    categoryField.getText().trim()
            );

            double price = Double.parseDouble(
                    priceField.getText().trim().replace(",", ".")
            );

            if (categoryId <= 0 || price <= 0) {

                JOptionPane.showMessageDialog(
                        this,
                        "Category ID and price must be positive!",
                        "Input Error",
                        JOptionPane.ERROR_MESSAGE
                );

                return null;
            }

            return new Object[]{
                    name,
                    categoryId,
                    price
            };

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter valid numeric values!",
                    "Input Error",
                    JOptionPane.ERROR_MESSAGE
            );

            return null;
        }
    }


    private void refreshProducts() {
        productDAO.loadProducts(tableModel);
    }


    private JButton createButton(String text) {

        JButton button = new JButton(text);

        button.setMaximumSize(new Dimension(200, 45));
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(35, 45, 65));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setHorizontalAlignment(SwingConstants.LEFT);

        return button;
    }
}
