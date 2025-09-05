package HospitalManagementSystem;

import java.security.PrivilegedAction;
import java.sql.*;
import java.util.Date;
import java.util.Scanner;

public class HospitalManagementSystem {
    private static final String url = "jdbc:mysql://localhost:3306/hotel_db";
    private static final String username = "root";
    private static final String password = "Mysql@1234#";

    public static void main(String[] args) {
        try{
            // Driver load
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch(ClassNotFoundException e){
            e.printStackTrace();
        }

        Scanner sc = new Scanner(System.in);

        try{
             Connection connection = DriverManager.getConnection(url, username, password);
//             now create instances or object of patient and doctor class and pass credentials

            Patient patient = new Patient(connection, sc);
            Doctor doctor = new Doctor(connection);

//            main menu
            while(true){
                System.out.println("HOSPITAL MANAGEMENT SYSTEM ");
                System.out.println("1. Add Patient");
                System.out.println("2. View Patients");
                System.out.println("3. View Doctors");
                System.out.println("4. Book Appointment");
                System.out.println("5. Exit");

                System.out.println("Enter Your Choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice){
                    case 1:
                        patient.addPatient();
                        System.out.println();
                        break;

                    case 2:
                        patient.viewPatients();
                        System.out.println();
                        break;

                    case 3:
                        doctor.viewDoctors();
                        System.out.println();
                        break;

                    case 4:
                        bookAppointment(patient, doctor, connection, sc);
                        System.out.println();
                        break;

                    case 5:
                        System.out.print("Thank You For Using Hospital Management Syatem");
                        int i = 5;
                        while(i > 0){
                            try{
                               Thread.sleep(300);
                            } catch(InterruptedException e){
                                e.printStackTrace();
                            }
                            System.out.print(".");
                            i--;
                        }
                        return;

                    default:
                        System.out.println("Invalid choice please enter valid choice");
                }
            }
        } catch(SQLException e){
          e.printStackTrace();
        }
    }

    public static void bookAppointment(Patient patient, Doctor doctor, Connection connection, Scanner sc){
        System.out.println("Enter Patient ID: ");
        int patientId = sc.nextInt();
        sc.nextLine();
        System.out.println("Enter doctor Id");
        int doctorId = sc.nextInt();
        System.out.println("Enter Appointment Date (YYYY-MM-DD: ");
        String appointmentDate = sc.next();

        boolean flag1 = patient.getPatientById(patientId);
        boolean flag2 = doctor.getDoctorById(doctorId);

        if(flag1 && flag2){
             if(checkDoctorAvailability(appointmentDate, doctorId, connection)){

                  try{
                      String query = "INSERT INTO appointments(patient_id, doctor_id, appointment_date) VALUES(?,?,?);";
                      PreparedStatement statement = connection.prepareStatement(query);
                      statement.setInt(1,patientId);
                      statement.setInt(2,doctorId);
                      statement.setString(3,appointmentDate);

                      int rowsaffected = statement.executeUpdate();

                      if(rowsaffected > 0){
                          System.out.println("Appointment Booked!");
                      } else {
                          System.out.println("Failed to Book Appointment!");
                      }
                  } catch(SQLException e){
                      e.printStackTrace();
                  }

             } else {
                 System.out.println("Doctor not available for this date!!");
             }
        } else {
            System.out.println("Either Doctor or Patient doesn't exist!!!");
        }
    }

    public static boolean checkDoctorAvailability(String appointmentDate, int doctorId, Connection connection){
             String query = "SELECT COUNT(*) FROM appointments WHERE appointment_date = ? AND doctor_id = ?;";
             try{
                 PreparedStatement statement = connection.prepareStatement(query);
                 statement.setString(1,appointmentDate);
                 statement.setInt(2,doctorId);

                 ResultSet result = statement.executeQuery();
                 if(result.next()){
                     int count = result.getInt(1);
                     if(count == 0)
                         return true;
                     else
                         return false;
                 }
             } catch(SQLException e){
                 e.printStackTrace();
             }
             return false;
    }
}
