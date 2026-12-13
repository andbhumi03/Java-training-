
package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DBconnection.getConnection();

            System.out.println("Database Connected Successfully!");

            while (true) {

                System.out.println("\n===== VEHICLE CHALLAN MANAGEMENT =====");
                System.out.println("1. Insert Vehicle");
                System.out.println("2. Display Vehicles");
                System.out.println("3. Update Vehicle");
                System.out.println("4. Delete Vehicle");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {

                    case 1:
                        // INSERT
                        System.out.print("Enter Vehicle ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Brand: ");
                        String brand = sc.nextLine();

                        System.out.print("Enter Chassis Number: ");
                        String chassis = sc.nextLine();

                        System.out.print("Enter Total Challans: ");
                        int challans = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Challan Category: ");
                        String category = sc.nextLine();

                        System.out.print("Enter Amount: ");
                        double amount = sc.nextDouble();
                        sc.nextLine();

                        System.out.print("Enter Owner Name: ");
                        String owner = sc.nextLine();

                        System.out.print("Enter Owner Mobile: ");
                        String mobile = sc.nextLine();

                        String insertQuery =
                                "INSERT INTO car_challan_details " +
                                        "(vehicle_id, brand, chassis_no, total_challans, " +
                                        "challan_category, amount, owner_name, owner_mobile) " +
                                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

                        PreparedStatement insertPs =
                                con.prepareStatement(insertQuery);

                        insertPs.setInt(1, id);
                        insertPs.setString(2, brand);
                        insertPs.setString(3, chassis);
                        insertPs.setInt(4, challans);
                        insertPs.setString(5, category);
                        insertPs.setDouble(6, amount);
                        insertPs.setString(7, owner);
                        insertPs.setString(8, mobile);

                        int inserted = insertPs.executeUpdate();

                        System.out.println(inserted + " record inserted!");

                        insertPs.close();
                        break;


                    case 2:
                        // DISPLAY
                        String selectQuery =
                                "SELECT * FROM car_challan_details";

                        PreparedStatement selectPs =
                                con.prepareStatement(selectQuery);

                        ResultSet rs = selectPs.executeQuery();

                        while (rs.next()) {

                            System.out.println("\nVehicle ID: "
                                    + rs.getInt("vehicle_id"));

                            System.out.println("Brand: "
                                    + rs.getString("brand"));

                            System.out.println("Chassis No: "
                                    + rs.getString("chassis_no"));

                            System.out.println("Total Challans: "
                                    + rs.getInt("total_challans"));

                            System.out.println("Category: "
                                    + rs.getString("challan_category"));

                            System.out.println("Amount: "
                                    + rs.getDouble("amount"));

                            System.out.println("Owner: "
                                    + rs.getString("owner_name"));

                            System.out.println("Mobile: "
                                    + rs.getString("owner_mobile"));
                        }

                        rs.close();
                        selectPs.close();
                        break;


                    case 3:
                        // UPDATE
                        System.out.print("Enter Vehicle ID to update: ");
                        int updateId = sc.nextInt();

                        System.out.print("Enter new amount: ");
                        double newAmount = sc.nextDouble();
                        sc.nextLine();

                        String updateQuery =
                                "UPDATE car_challan_details SET amount = ? " +
                                        "WHERE vehicle_id = ?";

                        PreparedStatement updatePs =
                                con.prepareStatement(updateQuery);

                        updatePs.setDouble(1, newAmount);
                        updatePs.setInt(2, updateId);

                        int updated = updatePs.executeUpdate();

                        if (updated > 0) {
                            System.out.println("Record updated successfully!");
                        } else {
                            System.out.println("Vehicle ID not found!");
                        }

                        updatePs.close();
                        break;


                    case 4:
                        // DELETE
                        System.out.print("Enter Vehicle ID to delete: ");
                        int deleteId = sc.nextInt();
                        sc.nextLine();

                        String deleteQuery =
                                "DELETE FROM car_challan_details " +
                                        "WHERE vehicle_id = ?";

                        PreparedStatement deletePs =
                                con.prepareStatement(deleteQuery);

                        deletePs.setInt(1, deleteId);

                        int deleted = deletePs.executeUpdate();

                        if (deleted > 0) {
                            System.out.println("Record deleted successfully!");
                        } else {
                            System.out.println("Vehicle ID not found!");
                        }

                        deletePs.close();
                        break;


                    case 5:
                        System.out.println("Exiting Vehicle Challan Management...");
                        con.close();
                        sc.close();
                        return;


                    default:
                        System.out.println("Invalid choice! Try again.");
                }
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
