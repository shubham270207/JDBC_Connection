package com.techforge.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.*;
import java.util.Scanner;

public class CarChallanDAO {
    private static final Scanner sc =new Scanner(System.in);
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (sc.hasNextInt()) {
                return sc.nextInt();
            }
            System.out.println("Please enter a valid number.");
            sc.next();
        }
    }

    public void displayAll(){
        String sql = "Select brand, vehicle_id, challan_number, total_no_of_challan,challan_category, challan_category_amount, total_amount, Vehicle_owner_first_name, Vehicle_owner_last_name, vehicle_owner_mobile_no from Car_Challan_Detail";
        try(Connection c = DBConnection.getConnection();
    PreparedStatement ps = c.prepareStatement(sql);
    ResultSet rs = ps.executeQuery()){
        System.out.printf("%-15s %-12s %-18s %-22s %-22s %-25s %-15s %-22s %-22s %-20s\n", "Brand", "Vehicle ID", "Challan Number", "Total No of Challan", "Challan Category", "Challan Category Amount", "Total Amount", "Vehicle Owner First Name", "Vehicle Owner Last Name", "Vehicle Owner Mobile No");
        while(rs.next()) System.out.printf("%-15s %-12s %-18s %-22s %-22s %-25s %-15s %-22s %-22s %-20s%n", rs.getString("brand"), rs.getString("vehicle_id"), rs.getString("challan_number"), rs.getInt("total_no_of_challan"), rs.getString("challan_category"), rs.getDouble("challan_category_amount"), rs.getDouble("total_amount"), rs.getString("vehicle_owner_first_name"), rs.getString("vehicle_owner_last_name"), rs.getString("vehicle_owner_mobile_no"));
    }catch(SQLException e){
        e.printStackTrace();}
    }

    public void addRecord(String brand, int vehicleId, int challanNumber, int totalNoOfChallan, String challanCategory, int challanCategoryAmount, int totalAmount, String vehicleOwnerFirstName, String vehicleOwnerLastName, String vehicleOwnerMobileNo){
        String sql = "Insert into Car_Challan_Detail(brand, vehicle_id, challan_number, total_no_of_challan, challan_category, challan_category_amount, total_amount, Vehicle_owner_first_name, Vehicle_owner_last_name, vehicle_owner_mobile_no) values(?,?,?,?,?,?,?,?,?,?)";
        try(Connection c = DBConnection.getConnection();
    PreparedStatement ps = c.prepareStatement(sql)){
        ps.setString(1, brand);
        ps.setInt(2, vehicleId);
        ps.setInt(3, challanNumber);
        ps.setInt(4, totalNoOfChallan);
        ps.setString(5, challanCategory);
        ps.setInt(6, challanCategoryAmount);
        ps.setInt(7, totalAmount);
        ps.setString(8, vehicleOwnerFirstName);
        ps.setString(9, vehicleOwnerLastName);
        ps.setString(10, vehicleOwnerMobileNo);
        System.out.println(ps.executeUpdate()+ " table rows inserted.");
    }
    catch(SQLException e){
        e.printStackTrace();
    }
    }
    public void updateChallan(int vehicleIdToUpdate, int choice, String newValue){
        String column = "";

    // Select database column
    switch (choice) {

        case 11:
            column = "brand";
            break;

        case 12:
            column = "vehicle_id";
            break;

        case 13:
            column = "challan_number";
            break;

        case 14:
            column = "total_no_of_challan";
            break;

        case 15:
            column = "challan_category";
            break;

        case 16:
            column = "challan_category_amount";
            break;

        case 17:
            column = "total_amount";
            break;

        case 18:
            column = "Vehicle_owner_first_name";
            break;

        case 19:
            column = "Vehicle_owner_last_name";
            break;

        case 20:
            column = "vehicle_owner_mobile_no";
            break;

        default:
            System.out.println("Invalid choice!");
            return;
        }        String sql = "Update Car_challan_Detail set "+ column + " = ? Where vehicle_id = ?";
        try(Connection c = DBConnection.getConnection();
    PreparedStatement ps = c.prepareStatement(sql)){
        ps.setString(1, newValue);
        ps.setInt(2, vehicleIdToUpdate);
        System.out.println(ps.executeUpdate()+ " table rows updated.");
    }catch(SQLException e){
        e.printStackTrace();
    }
    }

    public void deletChallan(int VehicleIdToRemove){
        String sql = "Delete From Car_Challan_detail Where vehicle_id = ?";
        try(Connection c = DBConnection.getConnection();
    PreparedStatement ps = c.prepareStatement(sql)){
        ps.setInt(1, VehicleIdToRemove);
        System.out.println(ps.executeUpdate()+ " vehicleId rows removed");
    }
    catch(SQLException e){
        e.printStackTrace();
    }
    }

    /* System.out.printf("%-15s %-12s %-18s %-22s %-22s %-25s %-15s %-22s %-22s %-20s\n", "Brand", "Vehicle ID", "Challan Number", "Total No of Challan", "Challan Category", "Challan Category Amount", "Total Amount", "Vehicle Owner First Name", "Vehicle Owner Last Name", "Vehicle Owner Mobile No");
        while(rs.next()) System.out.printf("%-15s %-12s %-18s %-22s %-22s %-25s %-15s %-22s %-22s %-20s%n", rs.getString("brand"), rs.getString("vehicle_id"), rs.getString("challan_number"), rs.getInt("total_no_of_challan"), rs.getString("challan_category"), rs.getDouble("challan_category_amount"), rs.getDouble("total_amount"), rs.getString("vehicle_owner_first_name"), rs.getString("vehicle_owner_last_name"), rs.getString("vehicle_owner_mobile_no"));
     */

    public void totalNoOfVehicle(){
        String sql = "select COUNT(*) as total_no_of_vehicle from Car_Challan_Detail";
        try(Connection c = DBConnection.getConnection();
            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
              if (rs.next()) {
            System.out.println("Total no of Vehicle" + "\n" + rs.getInt(1));
        }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void totalNoOfChallan(){
        String sql = "select count(challan_number) as total_no_of_challan from Car_Challan_Detail";
        try(Connection c = DBConnection.getConnection();
    PreparedStatement ps = c.prepareStatement(sql);
    ResultSet rs = ps.executeQuery()){
        
        if(rs.next()){
            System.out.println("Total No of Challan "+"\n"+ rs.getInt(1));
        }
    }catch(SQLException e){
        e.printStackTrace();
    }
    }

    public void average(){
        String sql = "select AVG(total_amount) as total_challan_amount from Car_Challan_Detail";
        try(Connection c = DBConnection.getConnection();
    PreparedStatement ps = c.prepareStatement(sql);
    ResultSet rs = ps.executeQuery()){
        if(rs.next()){
            System.out.println("Average of Total Challan Amount"+"\n"+rs.getInt(1));
        }
    }catch(SQLException e){
        e.printStackTrace();
    }
    }

    public void totalChallan(){
        String sql = "select Sum(challan_number) as total_challan from Car_Challan_Detail";
        try(Connection c = DBConnection.getConnection();
    PreparedStatement ps = c.prepareStatement(sql);
    ResultSet rs = ps.executeQuery()){
        if(rs.next()){
            System.out.println("Total Challan"+"\n"+rs.getInt(1));
        }
    }catch(SQLException e){
        e.printStackTrace();
    }
    }
    
    public void uniqueCategory(){
        String sql = "SELECT DISTINCT challan_category from Car_Challan_Detail";
        try(Connection c = DBConnection.getConnection();
    PreparedStatement ps = c.prepareStatement(sql);
    ResultSet rs = ps.executeQuery()){
        System.out.println("Unique Category: ");
        while(rs.next()){
            String category = rs.getString(1);
            System.out.println(category);
        }
    }catch(SQLException e){
        e.printStackTrace();
    }
    }
    static void error(SQLException e){
        System.out.println("SQL error: "+e.getMessage());
    }
}
