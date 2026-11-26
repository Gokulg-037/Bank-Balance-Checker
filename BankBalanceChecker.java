import java.sql.*;
import java.util.Scanner;

public class BankBalanceChecker {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/bank_db";
        String username = "root";
        String password = "Your_Password";

        Scanner sc = new Scanner(System.in);

        try {
            
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            System.out.println("Database Connected Successfully!");

            
            System.out.print("Enter Account ID: ");
            int id = sc.nextInt();

           
            String query = "SELECT * FROM accounts WHERE account_id = ?";

            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            
            if (rs.next()) {

                System.out.println("\nAccount Details");
                System.out.println("Name: " + rs.getString("holder_name"));
                System.out.println("Account ID: " + rs.getInt("account_id"));
                System.out.println("Balance: ₹" + rs.getDouble("balance"));

            } else {
                System.out.println("Account Not Found!");
            }

            
            rs.close();
            ps.close();
            con.close();
            sc.close();

        } catch (SQLException e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}