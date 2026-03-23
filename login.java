package ecommerce;

import java.sql.*;
import java.util.Scanner;
import ecommerce.Register;
public class login {

    static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/e_commerce";
        String user = "root";
        String password = "1206";

        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(url, user, password);
    }
    class adminlogin{
    	void adminlg() {
    		String a="admin";
    		String password="admin@123";
    		Scanner o=new Scanner(System.in);
    		
    		System.out.println("Enter Username: ");
    		String user = o.next();
    		System.out.println("Enter Password: ");
    		String pw=o.next();

    		if(a.equals(user) && password.equals(pw)) {
    			System.out.println(" ***Login Sucessfully***  ");
    			Admin.main(null);    	
    			}
    		else {
    			System.out.println("*** Invalid Username or Password ***");
    		}
    	}
    	
    }

    public void loginUser() {

        Scanner sc = new Scanner(System.in);

        try (Connection con = getConnection()) {

            System.out.println("===== USER LOGIN =====");

            System.out.println("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String pwd = sc.nextLine();

            // 🔹 Fetch user_id and role
            String sql = "SELECT user_id, role FROM users WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, pwd);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                int userId = rs.getInt("user_id");
                String role = rs.getString("role");

                System.out.println("*** Login Successful ***");
                System.out.println("Welcome " + username);

                // Role based access
                if (role.equalsIgnoreCase("admin")) {

                    System.out.println("Opening Admin Dashboard...");
                    Admin.main(null);   

                } else {

                    System.out.println("Opening Customer Dashboard...");

                    customer c = new customer();
                    c.customerMenu(userId); 
                }

            } else {
                System.out.println("Invalid Username or Password!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        new login().loginUser();
    }
} 