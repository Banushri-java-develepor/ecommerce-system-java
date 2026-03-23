package ecommerce;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
class AddProduct {

	void addProduct() {

	    Scanner sc = new Scanner(System.in);

	    try {

	        Connection con = Admin.getConnection();

	        System.out.print("Enter Product Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Category: ");
	        String category = sc.nextLine();

	        System.out.print("Enter Price: ");
	        double price = sc.nextDouble();

	        System.out.print("Enter Quantity: ");
	        int quantity = sc.nextInt();
	        sc.nextLine();   // clear buffer

	        System.out.print("Enter Description: ");
	        String description = sc.nextLine();

	        String sql = "INSERT INTO products(product_name,category,price,quantity,description) VALUES(?,?,?,?,?)";

	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, name);
	        ps.setString(2, category);
	        ps.setDouble(3, price);
	        ps.setInt(4, quantity);
	        ps.setString(5, description);

	        int rows = ps.executeUpdate();

	        if (rows > 0)
	            System.out.println("Product Added Successfully");

	    } catch (Exception e) {
	        System.out.println(e);
	    }
	}
}

class UpdateProduct {

    void updateProduct() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = Admin.getConnection();

            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();

            System.out.print("Enter New Price: ");
            double price = sc.nextDouble();

            System.out.print("Enter New  quantity: ");
            int  quantity = sc.nextInt();

            String sql = "UPDATE products SET price=?,quantity=? WHERE product_id=?";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setDouble(1, price);
            ps.setInt(2, quantity);
            ps.setInt(3, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Product Updated");
            else
                System.out.println("Product Not Found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
class ViewProducts {

    void viewProducts() {

        try {

            Connection con = Admin.getConnection();

            String sql = "SELECT * FROM products";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n================ PRODUCT LIST ================");

            // Table Header
            System.out.printf("%-5s %-20s %-15s %-10s %-10s %-30s\n",
                    "ID", "Name", "Category", "Price", "Qty", "Description");

            System.out.println("-------------------------------------------------------------------------------");

            while (rs.next()) {

                System.out.println(
                        "ID: " + rs.getInt("product_id") +
                        " | Name: " + rs.getString("product_name") +
                        " | Category: " + rs.getString("category") +
                        " | Price: " + rs.getDouble("price") +
                        " | Quantity: " + rs.getInt("quantity") +
                        " | Description: " + rs.getString("description")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
class DeleteProduct {

    void deleteProduct() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = Admin.getConnection();

            System.out.print("Enter Product ID to Delete: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM products WHERE product_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("Product Deleted");
            else
                System.out.println("Product Not Found");

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

class ViewOrders {

    void viewOrders() {

        try {

            Connection con = Admin.getConnection();

            String sql = "SELECT * FROM orders";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            System.out.println("\n================ VIWE ALL ORDERS ================");

            // Table Header
            System.out.printf("%-5s %-20s %-15s %-10s %-10s %-30s\n",
                    "ID", "Name", "Category", "Price", "Qty", "Description");

            System.out.println("-------------------------------------------------------------------------------");
            while (rs.next()) {

                System.out.println(
                        "Order ID: " + rs.getInt("order_id") +
                        " | User ID: " + rs.getInt("user_id") +
                        " | Product ID: " + rs.getInt("product_id") +
                        " | Quantity: " + rs.getInt("quantity") +
                        " | Status: " + rs.getString("status")
                );
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

class UpdateOrderStatus {

    void updateStatus() {

        Scanner sc = new Scanner(System.in);

        try {

            Connection con = Admin.getConnection();

            System.out.print("Enter Order ID: ");
            int oid = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter New Status (Processing / Completed): ");
            String status = sc.nextLine();

            // Admin cannot modify cancelled orders
            String sql = "UPDATE orders SET status=? WHERE order_id=? AND status!='Cancelled'";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setInt(2, oid);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                System.out.println("Order status updated successfully");

            } else {

                System.out.println("Cannot update. Order is cancelled by customer.");

            }

        } catch (Exception e) {

            System.out.println(e);

        }
    }
}

public class Admin {

	static String url = "jdbc:mysql://localhost:3306/e_commerce";
    static String user = "root";
    static String password = "1206";

    static Connection getConnection() throws Exception {
        
        return DriverManager.getConnection(url, user, password);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {

            System.out.println("\n===== ADMIN DASHBOARD =====");
            System.out.println("1 Add Product");
            System.out.println("2 Update Product");
            System.out.println("3 View Product");
            System.out.println("4 Delete Product");
            System.out.println("5 View All Orders");
            System.out.println("6 Update Order Status");
            System.out.println("7 Logout");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    new AddProduct().addProduct();
                    break;

                case 2:
                    new UpdateProduct().updateProduct();
                    break;
                    
                case 3:
                    new ViewProducts().viewProducts();
                    break;
                case 4:
                	
                    new DeleteProduct().deleteProduct();
                    break;

                case 5:
                    new ViewOrders().viewOrders();
                    break;

                case 6:
                    new UpdateOrderStatus().updateStatus();
                    break;

                case 7:
                    System.out.println("Logout Successful");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 7);
    }
}
