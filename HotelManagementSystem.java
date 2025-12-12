package hotel;

import java.sql.*;
import java.util.Scanner;

public class HotelManagementSystem {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== HOTEL RESTAURANT MENU ORDER SYSTEM =====");
            System.out.println("1. Add Menu Item");
            System.out.println("2. View Menu");
            System.out.println("3. Take Order");
            System.out.println("4. View Orders");
            System.out.println("5. Delete Order");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: addMenuItem(); break;
                case 2: viewMenu(); break;
                case 3: takeOrder(); break;
                case 4: viewOrders(); break;
                case 5: deleteOrder(); break;
                case 6: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // ADD MENU ITEM
    public static void addMenuItem() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO menu(item_name, price) VALUES(?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);

            sc.nextLine();
            System.out.print("Enter Item Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Price: ");
            double price = sc.nextDouble();

            pst.setString(1, name);
            pst.setDouble(2, price);

            pst.executeUpdate();
            System.out.println("Menu Item Added Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // VIEW MENU
    public static void viewMenu() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM menu";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n------ MENU LIST ------");
            while (rs.next()) {
                System.out.println(rs.getInt("id") + ". " +
                                   rs.getString("item_name") + " - ₹" +
                                   rs.getDouble("price"));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // TAKE ORDER
    public static void takeOrder() {
        try {
            viewMenu(); // show menu first

            Connection con = DBConnection.getConnection();
            String fetch = "SELECT * FROM menu WHERE id=?";
            PreparedStatement pst = con.prepareStatement(fetch);

            System.out.print("\nEnter Item ID to Order: ");
            int id = sc.nextInt();

            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                String item = rs.getString("item_name");
                double price = rs.getDouble("price");

                System.out.print("Enter Quantity: ");
                int qty = sc.nextInt();

                double total = qty * price;

                String insert = "INSERT INTO orders(item_name, quantity, total) VALUES(?, ?, ?)";
                PreparedStatement pst2 = con.prepareStatement(insert);

                pst2.setString(1, item);
                pst2.setInt(2, qty);
                pst2.setDouble(3, total);

                pst2.executeUpdate();
                System.out.println("Order Placed! Total = ₹" + total);

            } else {
                System.out.println("Item Not Found!");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // VIEW ORDERS
    public static void viewOrders() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM orders";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n------ ORDER LIST ------");
            while (rs.next()) {
                System.out.println("Order ID: " + rs.getInt("order_id") +
                                   " | Item: " + rs.getString("item_name") +
                                   " | Qty: " + rs.getInt("quantity") +
                                   " | Total: ₹" + rs.getDouble("total"));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // DELETE ORDER
    public static void deleteOrder() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "DELETE FROM orders WHERE order_id=?";
            PreparedStatement pst = con.prepareStatement(sql);

            System.out.print("Enter Order ID to Delete: ");
            int id = sc.nextInt();

            pst.setInt(1, id);
            int rows = pst.executeUpdate();

            if (rows > 0)
                System.out.println("Order Deleted Successfully!");
            else
                System.out.println("Order ID Not Found!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
