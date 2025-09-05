package HospitalManagementSystem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctor {
    private Connection connection;

    // Constructor
    public Doctor(Connection connection){
        this.connection = connection;
    }

    public void viewDoctors(){
        try{
            String query = "SELECT * from doctors;";
            PreparedStatement statement = connection.prepareStatement(query);
            ResultSet result = statement.executeQuery();
            System.out.println("Doctors: ");
            System.out.println("+------------+--------------+-------------------+");
            System.out.println("| Doctor Id | Name         | Specialization     |");
            System.out.println("+------------+--------------+-------------------+");

            while(result.next()){
                int doctorId = result.getInt("id");
                String name = result.getString("name");
                String spec = result.getString("specialization");

                System.out.printf("|%-10s | %-12s |%-20s |\n", doctorId, name, spec);
                System.out.println("+------------+--------------+-------------------+");
            }
        } catch(SQLException e){
            e.printStackTrace();
        }
    }

    public boolean getDoctorById(int id){
        String query = "SELECT * from doctors WHERE id = ?;";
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
