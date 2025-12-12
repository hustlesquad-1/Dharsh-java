package clinic;

import java.sql.*;
import java.util.Scanner;

public class ClinicalAppointmentSystem {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;
        do {
            System.out.println("\n===== CLINICAL APPOINTMENT SYSTEM =====");
            System.out.println("1. Add Appointment");
            System.out.println("2. View Appointments");
            System.out.println("3. Update Appointment");
            System.out.println("4. Delete Appointment");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: addAppointment(); break;
                case 2: viewAppointments(); break;
                case 3: updateAppointment(); break;
                case 4: deleteAppointment(); break;
                case 5: System.out.println("Thank you!"); break;
                default: System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // Add Appointment
    public static void addAppointment() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO appointments(patient_name, doctor_name, appointment_date, appointment_time, reason) VALUES(?, ?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);

            sc.nextLine(); // clear buffer
            System.out.print("Enter Patient Name: ");
            String patient = sc.nextLine();

            System.out.print("Enter Doctor Name: ");
            String doctor = sc.nextLine();

            System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            System.out.print("Enter Appointment Time (HH:MM:SS): ");
            String time = sc.nextLine();

            System.out.print("Enter Reason: ");
            String reason = sc.nextLine();

            pst.setString(1, patient);
            pst.setString(2, doctor);
            pst.setString(3, date);
            pst.setString(4, time);
            pst.setString(5, reason);

            pst.executeUpdate();
            System.out.println("Appointment Added Successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // View Appointments
    public static void viewAppointments() {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT * FROM appointments";
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);

            System.out.println("\n------ APPOINTMENT LIST ------");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("appointment_id") +
                                   " | Patient: " + rs.getString("patient_name") +
                                   " | Doctor: " + rs.getString("doctor_name") +
                                   " | Date: " + rs.getDate("appointment_date") +
                                   " | Time: " + rs.getTime("appointment_time") +
                                   " | Reason: " + rs.getString("reason"));
            }

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // Update Appointment
    public static void updateAppointment() {
        try {
            Connection con = DBConnection.getConnection();
            System.out.print("Enter Appointment ID to update: ");
            int id = sc.nextInt();
            sc.nextLine(); // clear buffer

            System.out.print("Enter New Patient Name: ");
            String patient = sc.nextLine();

            System.out.print("Enter New Doctor Name: ");
            String doctor = sc.nextLine();

            System.out.print("Enter New Appointment Date (YYYY-MM-DD): ");
            String date = sc.nextLine();

            System.out.print("Enter New Appointment Time (HH:MM:SS): ");
            String time = sc.nextLine();

            System.out.print("Enter New Reason: ");
            String reason = sc.nextLine();

            String sql = "UPDATE appointments SET patient_name=?, doctor_name=?, appointment_date=?, appointment_time=?, reason=? WHERE appointment_id=?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, patient);
            pst.setString(2, doctor);
            pst.setString(3, date);
            pst.setString(4, time);
            pst.setString(5, reason);
            pst.setInt(6, id);

            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("Appointment Updated Successfully!");
            else
                System.out.println("Appointment ID Not Found!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }

    // Delete Appointment
    public static void deleteAppointment() {
        try {
            Connection con = DBConnection.getConnection();
            System.out.print("Enter Appointment ID to delete: ");
            int id = sc.nextInt();

            String sql = "DELETE FROM appointments WHERE appointment_id=?";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setInt(1, id);

            int rows = pst.executeUpdate();
            if (rows > 0)
                System.out.println("Appointment Deleted Successfully!");
            else
                System.out.println("Appointment ID Not Found!");

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
