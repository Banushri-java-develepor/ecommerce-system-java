package ecommerce;

import java.sql.*;
import java.util.Scanner;
import java.util.regex.Pattern;
import ecommerce.login;
import ecommerce.Admin;
public class Register {

    static Connection getConnection() throws Exception {
        String url = "jdbc:mysql://localhost:3306/e_commerce";
        String user = "root";
        String password = "1206";

        return DriverManager.getConnection(url, user, password);
    }

    public void registerUser() {

        Scanner sc = new Scanner(System.in);

        try (Connection con = getConnection()) {

            System.out.println("===== USER REGISTRATION =====");

            // ✅ Username Check
            String username;
            while (true) {
                System.out.print("Enter Username: ");
                username = sc.nextLine();

                if (username.length() < 3) {
                    System.out.println("Username must be at least 3 characters.");
                    continue;
                }

                String checkQuery = "SELECT username FROM users WHERE username = ?";
                PreparedStatement checkPs = con.prepareStatement(checkQuery);
                checkPs.setString(1, username);
                ResultSet rs = checkPs.executeQuery();

                if (rs.next()) {
                    System.out.println("Username already exists. Try another.");
                } else {
                    break;
                }
            }

            // ✅ Password
            String pwd;
            while (true) {
                System.out.print("Enter Password: ");
                pwd = sc.nextLine();

                if (pwd.length() > 4) break;

                System.out.println("Password must be greater than 4 characters.");
            }

            // ✅ Email Validation
            String email;
            String emailRegex = "^[a-zA-Z0-9]+@gmail\\.com$";

            while (true) {
                System.out.print("Enter Email (user123@gmail.com): ");
                email = sc.nextLine();

                if (Pattern.matches(emailRegex, email)) break;

                System.out.println("Invalid Gmail format.");
            }

            // ✅ Phone Validation
            String phone;
            String phoneRegex = "^[6-9][0-9]{9}$";

            while (true) {
                System.out.print("Enter Phone: ");
                phone = sc.nextLine();

                if (Pattern.matches(phoneRegex, phone)) break;

                System.out.println("Phone must be 10 digits & start with 6-9.");
            }

            // ✅ Address
            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            // 🔹 Insert Query
            String sql = "INSERT INTO users (username, password, email, phone, address) VALUES (?, ?, ?, ?, ?)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, username);
            ps.setString(2, pwd);
            ps.setString(3, email);
            ps.setString(4, phone);
            ps.setString(5, address);

            int rows = ps.executeUpdate();

            if (rows > 0)
                System.out.println("*** Registration Successful! ***");
            else
                System.out.println("Registration Failed!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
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
    public static void main(String[] args) {
    	

    	   
    	}
    }
