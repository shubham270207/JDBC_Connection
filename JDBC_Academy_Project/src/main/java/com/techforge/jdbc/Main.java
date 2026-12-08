package com.techforge.jdbc;
import java.sql.*;

import java.util.Scanner;

public class Main{

    private static final Scanner sc =new Scanner(System.in);
    private static final CarChallanDAO Challan = new CarChallanDAO();
    
    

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

    private static String readText(String prompt){
        System.out.println(prompt);
        return sc.next().trim();
    }
    //3.Main Method

    public static void main(String[] args){
        System.out.println("Starting JDBC Application..");
        
        //try WIth resource automatically closes connection
        try(Connection connection = DBConnection.getConnection()){
            System.out.println("Database connected Successfully!");

            //Display database Interface 

            System.out.println("Database name:"+ connection.getCatalog());
            System.out.println("Connection Status: "+ connection.isClosed());
        }catch(SQLException e){
            System.out.println("Database connection failed!");
            System.out.println("Erroor: "+ e.getMessage());
            System.out.println("Please checkMySql sevice, database name, username and password.");
        }
        boolean run = true;
        while(run){
            System.out.println("\n==== Car Challan Menu =====");
            System.out.println("1. Display CarChallan\n2.Insert data\n3.Update data\n4.UpdateVehicle\n5.Total no of Vehicle\n6.Total No of Challan\n7.Averge\n8.Total Challan\n9.Unique Category\n10.Exit");  
            int choice = readInt("choice: ");
            switch(choice){
                case 1:
                    CarChallanDAO challan = new CarChallanDAO();
                    challan.displayAll();
                    break;
                case 2:
                    {String brand = readText("Enter Brand:");
                    int vehicleId = readInt("Enter Vehicle ID:");
                    int challanNumber = readInt("Enter Challan Number:");
                    int totalNoOfChallan = readInt("Enter Total No of Challan: ");
                    String challanCategory = readText("Enter Challan Category: ");
                    int challanCategoryAmount = readInt("Enter Challan Category Amount: ");
                    int totalAmount = readInt("Enter Total Amount: ");
                    String vehicleOwnerFirstName = readText("Enter Vehicle Owner First Name:");
                    String vehicleOwnerLastName = readText("Enter Vehicle Owner Last Name:");
                    String vehicleOwnerMobileNo = readText("Enter Vehicle Owner Mobile Number:");
                    Challan.addRecord(brand, vehicleId, challanNumber, totalNoOfChallan, challanCategory, challanCategoryAmount, totalAmount, vehicleOwnerFirstName, vehicleOwnerLastName, vehicleOwnerMobileNo);}
                    break;
                case 3:
                    int vehicleIdToUpdate = readInt("Enter Vehicle ID: ");

                     System.out.println("\nSelect column to update:");
                     System.out.println("11. Brand");
                     System.out.println("12. Vehicle ID");
                     System.out.println("13. Challan Number");
                     System.out.println("14. Total No Of Challan");
                     System.out.println("15. Challan Category");
                     System.out.println("16. Challan Category Amount");
                     System.out.println("17. Total Amount");
                     System.out.println("18. Owner First Name");
                     System.out.println("19. Owner Last Name");
                     System.out.println("20. Owner Mobile Number");
                    int number = readInt("number is: ");
                    String newVariable;
                    switch (number) {
                        case 11:
                            newVariable = readText("Enter New Brand:");
                            break;
                         case 12:
                            newVariable = String.valueOf(readInt("Enter New Vehicle ID:"));
                            break;
                        case 13:
                            newVariable = String.valueOf(readInt("Enter New challan Number:"));
                            break;
                        case 14:
                            newVariable = String.valueOf(readInt("Enter new total No Of Challan:"));
                            break;
                        case 15:
                            newVariable = readText("Enter New challan Category:");
                            break;
                        case 16:
                            newVariable = String.valueOf(readInt("Enter new challan Category Amount:"));
                            break;
                        case 17:
                            newVariable = String.valueOf(readInt("Enter New total Amount:"));
                            break;
                        case 18:
                            newVariable = readText("Enter New vehicle Owner First Name:");
                            break;
                        case 19:
                            newVariable = readText("Enter New vehicle Owner Last Name:");
                            break;
                        case 20:
                             newVariable = readText("Enter New vehicle Owner MobileNo:"); 
                             break; 
                        default:
                            System.out.println("Invalid choice. Please try again.");
                            continue;        
                }
                Challan.updateChallan(vehicleIdToUpdate, number, newVariable);
                break;
                case 4:
                    int VehicleIdToRemoved = readInt("Enter a VehicleId: ");
                    Challan.deletChallan(VehicleIdToRemoved);
                    break;
                case 5:
                    Challan.totalNoOfVehicle();
                    break;
                case 6:
                    Challan.totalNoOfChallan();
                    break;
                case 7:
                    Challan.average();
                    break;
                case 8:
                    Challan.totalChallan();
                    break;
                case 9:
                    Challan.uniqueCategory();
                    break;
                case 10:
                    System.out.println("Exiting application...");
                    run = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }     
         }
         sc.close();
    }
}