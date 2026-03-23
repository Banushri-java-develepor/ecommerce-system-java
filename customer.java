package ecommerce;
import ecommerce.filterproducts;
import java.sql.*;
import java.util.Scanner;
import ecommerce.*;
public class customer {

    Scanner sc = new Scanner(System.in);

    void customerMenu(int userId) {

        int choice;

        do {

            System.out.println("\n===== CUSTOMER MENU =====");
            System.out.println("1 View Products");
            System.out.println("2 Filter by Category");
            System.out.println("3 Search Product");
            System.out.println("4 Add to Cart");
            System.out.println("5 View Cart");
            System.out.println("6 Remove Cart");
            System.out.println("7 Place Order");
            System.out.println("8 Cancel Order");
            System.out.println("9 View Order History");
            System.out.println("10 Logout");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    viewProducts();
                    break;

                case 2:
                    filter();
                    break;

                case 3:
                    searchProduct();
                    break;

                case 4:
                    addToCart(userId);
                    break;

                case 5:
                    viewCart(userId);
                    break;

                case 6:
                    removeFromCart(userId);
                    break;

                case 7:
                   placeOrder(userId);
                    break;

                case 8:
                	cancelOrder(userId);
                	break;
                	
                case 9:
                	viewOrderHistory(userId);
                	break;
                	
                case 10:
                    System.out.println("Logout Successful");
                    break;

                default:
                    System.out.println("Invalid Choice");
                }

                } while (choice != 10);
    }

    // 1️⃣ View Products
        void viewProducts() {

            try {

                Connection con = Admin.getConnection();
                String sql = "SELECT * FROM products";

                PreparedStatement ps = con.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();

                System.out.println("\n================ PRODUCT LIST ================");

                System.out.printf("%-5s %-20s %-15s %-10s %-8s %-30s\n",
                        "ID", "Name", "Category", "Price", "Qty", "Description");

                System.out.println("-------------------------------------------------------------------------------");

                while (rs.next()) {

                    System.out.printf("%-5d %-20s %-15s %-10.2f %-8d %-30s\n",
                            rs.getInt("product_id"),
                            rs.getString("product_name"),
                            rs.getString("category"),
                            rs.getDouble("price"),
                            rs.getInt("quantity"),
                            rs.getString("description")
                    );
                }

            } catch (Exception e) {
                System.out.println(e);
            }
        }
    
    // 2️⃣ Call FLiter class
    void filter() {

        filterproducts f = new filterproducts();
        f.filterMenu();

    }

    // 3️⃣ Search Product
    void searchProduct() {

        try {

            Connection con = Admin.getConnection();

            System.out.print("Enter Product Name: ");
            String name = sc.nextLine();

            String sql = "SELECT * FROM products WHERE product_name LIKE ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                System.out.println(
                        rs.getInt("product_id") + " | " +
                        rs.getString("product_name") + " | " +
                        rs.getDouble("price"));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 4️⃣ Add to Cart
    void addToCart(int userId) {

        try {

            Connection con = Admin.getConnection();

            System.out.print("Enter Product ID: ");
            int pid = sc.nextInt();

            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();

            String sql = "INSERT INTO cart(user_id,product_id,quantity) VALUES(?,?,?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, userId);
            ps.setInt(2, pid);
            ps.setInt(3, qty);

            ps.executeUpdate();

            System.out.println("Product added to cart");

        } catch (Exception e) {
            System.out.println(e);
        }
    }

    // 5️⃣ View Cart
    void viewCart(int userId) {

        try {

            Connection con = Admin.getConnection();

            String sql =
            "SELECT p.product_name,p.price,c.quantity,c.product_id " +
            "FROM cart c JOIN products p ON c.product_id=p.product_id " +
            "WHERE c.user_id=?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n================ CART LIST ================");

            while (rs.next()) {

                System.out.println(
                        rs.getInt("product_id")+" | "+
                        rs.getString("product_name")+" | "+
                        rs.getDouble("price")+" | Qty: "+
                        rs.getInt("quantity"));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    
    void removeFromCart(int userId){

        try{

            Connection con = Admin.getConnection();

            System.out.print("Enter Product ID to remove: ");
            int pid=sc.nextInt();

            String sql="DELETE FROM cart WHERE user_id=? AND product_id=?";

            PreparedStatement ps=con.prepareStatement(sql);

            ps.setInt(1,userId);
            ps.setInt(2,pid);

            int rows=ps.executeUpdate();

            if(rows>0)
                System.out.println("Product removed from cart");
            else
                System.out.println("Product not found in cart");

        }catch(Exception e){
            System.out.println(e);
        }
    }
    
 // 6️⃣ Place Order
    void placeOrder(int userId) {

        try {

            Connection con = Admin.getConnection();

            System.out.print("Enter Product ID: ");
            int pid = sc.nextInt();

            System.out.print("Enter Quantity: ");
            int qty = sc.nextInt();

            // 1️⃣ Check available quantity
            String checkSql = "SELECT quantity FROM products WHERE product_id=?";
            PreparedStatement ps1 = con.prepareStatement(checkSql);
            ps1.setInt(1, pid);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                int availableQty = rs.getInt("quantity");

                if (availableQty >= qty) {

                    // 2️⃣ Insert order
                    String orderSql = "INSERT INTO orders(user_id,product_id,quantity,status) VALUES(?,?,?,?)";
                    PreparedStatement ps2 = con.prepareStatement(orderSql);

                    ps2.setInt(1, userId);
                    ps2.setInt(2, pid);
                    ps2.setInt(3, qty);
                    ps2.setString(4, "Pending");

                    ps2.executeUpdate();

                    // 3️⃣ Reduce product quantity
                    String updateSql = "UPDATE products SET quantity = quantity - ? WHERE product_id=?";
                    PreparedStatement ps3 = con.prepareStatement(updateSql);

                    ps3.setInt(1, qty);
                    ps3.setInt(2, pid);

                    ps3.executeUpdate();

                    System.out.println("Order Placed Successfully");

                } else {

                    System.out.println("Not enough stock available");

                }

            } else {

                System.out.println("Invalid Product ID");

            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }

//    cancel order
    void cancelOrder(int userId) {

        try {

            Connection con = Admin.getConnection();

            System.out.print("Enter Order ID: ");
            int oid = sc.nextInt();

            // Allow cancel only if status = Pending
            String getOrder = "SELECT product_id, quantity, status FROM orders WHERE order_id=? AND user_id=?";

            PreparedStatement ps1 = con.prepareStatement(getOrder);
            ps1.setInt(1, oid);
            ps1.setInt(2, userId);

            ResultSet rs = ps1.executeQuery();

            if (rs.next()) {

                String status = rs.getString("status");

                if (status.equalsIgnoreCase("Pending")) {

                    int pid = rs.getInt("product_id");
                    int qty = rs.getInt("quantity");

                    // Return quantity to product stock
                    String updateProduct = "UPDATE products SET quantity = quantity + ? WHERE product_id=?";
                    PreparedStatement ps2 = con.prepareStatement(updateProduct);

                    ps2.setInt(1, qty);
                    ps2.setInt(2, pid);
                    ps2.executeUpdate();

                    // Update order status
                    String cancelSql = "UPDATE orders SET status='Cancelled' WHERE order_id=?";
                    PreparedStatement ps3 = con.prepareStatement(cancelSql);

                    ps3.setInt(1, oid);
                    ps3.executeUpdate();

                    System.out.println("Order Cancelled and Stock Returned");

                } 
                else if (status.equalsIgnoreCase("Processing")) {

                    System.out.println("Order is Processing. Cannot Cancel.");

                } 
                else if (status.equalsIgnoreCase("Delivered")) {

                    System.out.println("Order already Delivered. Cannot Cancel.");

                } 
                else if (status.equalsIgnoreCase("Cancelled")) {

                    System.out.println("Order already Cancelled.");

                }

            } else {

                System.out.println("Invalid Order ID");

            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
    // 7️⃣ Order History
    void viewOrderHistory(int userId) {

        try {

            Connection con = Admin.getConnection();

            String sql=
            		"SELECT o.order_id,o.product_id,p.product_name,o.quantity,o.status "+
            		"FROM orders o JOIN products p ON o.product_id=p.product_id "+
            		"WHERE o.user_id=?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\n================ ORDER  HISTORY ================");

            while (rs.next()) {

                System.out.println(
                        "Order ID: " + rs.getInt("order_id") +
                        " | Product ID: " + rs.getInt("product_id") +
                        " | Price :" + rs.getInt("price")+
                        " | Qty: " + rs.getInt("quantity") +
                        " | Status: " + rs.getString("status"));
            }

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}