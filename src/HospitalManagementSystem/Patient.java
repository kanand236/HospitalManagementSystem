package HospitalManagementSystem;

import java.sql.*;
import java.util.Scanner;

public class Patient {
    private Connection connection;

    private Scanner sc;

    // Constructor
    public Patient(Connection connection, Scanner sc){
        this.connection = connection;
        this.sc = sc;
    }

    public void addPatient(){
        System.out.println("Enter patient name: ");
        String name = sc.nextLine();
        System.out.println("Enter patient age: ");
        int age = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter patient gender: ");
        String gender = sc.nextLine();

        try{
          String query = "INSERT INTO patients(name, age, gender) VALUES(?,?,?);";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1,name);
            ps.setInt(2,age);
            ps.setString(3,gender);

            int affectedrows = ps.executeUpdate();

            if(affectedrows > 0){
                System.out.println("Insert Added Successfully");
            } else {
                System.out.println("Failed to Add patient");
            }
        } catch(SQLException e){
            e.printStackTrace();
        }

    }

    public void viewPatients(){

        try{
            String query = "SELECT * from patients";
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet result = ps.executeQuery();
            System.out.println("Patient: ");
            System.out.println("+------------+--------------+---------+----------------+");
            System.out.println("| Patient Id | Name         | age     | Gender         |");
            System.out.println("+------------+--------------+---------+----------------+");

            while(result.next()){
               int id = result.getInt("id");
               String name = result.getString("name");
               int age = result.getInt("age");
               String gender = result.getString("gender");
                System.out.printf("| %-10s | %-10s| %-8s| %-12s|\n", id,name,age,gender);
                System.out.println("+------------+--------------+---------+----------------+");
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
    }

    public boolean getPatientById(int id){
       String query = "Select * from patients WHERE id = ?;";
       try{
           PreparedStatement statement = connection.prepareStatement(query);
           statement.setInt(1,id);
           ResultSet result = statement.executeQuery();
           if(result.next()){
               return true;
           } else{
               return false;
           }
       } catch(SQLException e){
           e.printStackTrace();
       }
       return false;
    }
}
