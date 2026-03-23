package ecommerce;

import java.sql.*;
import java.util.Scanner;

public class filterproducts {

    Scanner sc = new Scanner(System.in);

    String url = "jdbc:mysql://localhost:3306/e_commerce";
    String user = "root";
    String password = "1206";

    // ========== FILTER MENU ============
    void filterMenu() {

        int ch;

        do {

            System.out.println("\n****** FILTER PRODUCTS ******");
            System.out.println("1 Filter By Price");
            System.out.println("2 Filter By Brand");
            System.out.println("3 Filter by Category");
            System.out.println("8 Back");

            System.out.print("Enter choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    filterByPrice();
                    break;

                case 2:
                    filterByBrand();
                    break;

                case 3:
                    filterByCategory();
                    break;

                case 8:
                    System.out.println("Back to Customer Menu");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (ch != 8);
    }

    //========= PRINT TABLE HEADER =========
    void printHeader() {

       
        System.out.printf("%-5s %-25s %-15s %-20s %-10s\n",
                "ID", "Product Name", "Brand", "Category", "Price");
        System.out.println("-------------------------------------------------------------------------------------");
    }

    // ================= FILTER BY PRICE =================
    void filterByPrice() {

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.print("Enter Minimum Price: ");
            double min = sc.nextDouble();

            System.out.print("Enter Maximum Price: ");
            double max = sc.nextDouble();
            sc.nextLine();

            String sql = "SELECT * FROM products WHERE price BETWEEN ? AND ?";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1, min);
            ps.setDouble(2, max);

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            System.out.println("\n----- PRICE FILTER PRODUCTS -----");
            printHeader();

            while (rs.next()) {

                found = true;

                System.out.printf("%-5d %-25s %-15s %-20s %-10.2f\n",
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("brand"),
                        rs.getString("category"),
                        rs.getDouble("price"));
            }

            if (!found) {
                System.out.println("No products found in this price range.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= FILTER BY BRAND =================
    void filterByBrand() {

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.print("Enter Brand: ");
            String brand = sc.nextLine();

            String sql = "SELECT * FROM products WHERE LOWER(brand) LIKE LOWER(?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + brand + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            System.out.println("\n----- BRAND FILTER PRODUCTS -----");
            printHeader();

            while (rs.next()) {

                found = true;

                System.out.printf("%-5d %-25s %-15s %-20s %-10.2f\n",
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("brand"),
                        rs.getString("category"),
                        rs.getDouble("price"));
            }

            if (!found) {
                System.out.println("No products found for this brand.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ================= FILTER BY CATEGORY =================
    void filterByCategory() {

        try {

            Connection con = DriverManager.getConnection(url, user, password);

            System.out.print("Enter Category: ");
            String category = sc.nextLine();

            String sql = "SELECT * FROM products WHERE LOWER(category) LIKE LOWER(?)";

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + category + "%");

            ResultSet rs = ps.executeQuery();

            boolean found = false;

            System.out.println("\n----- CATEGORY FILTER PRODUCTS -----");
            printHeader();

            while (rs.next()) {

                found = true;

                System.out.printf("%-5d %-25s %-15s %-20s %-10.2f\n",
                        rs.getInt("product_id"),
                        rs.getString("product_name"),
                        rs.getString("brand"),
                        rs.getString("category"),
                        rs.getDouble("price"));
            }

            if (!found) {
                System.out.println("No products found in this category.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}