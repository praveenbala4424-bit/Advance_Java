package insert;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Student_crud {
	 static Connection connection;
	    static Scanner sc = new Scanner(System.in);

	    // Database Connection Method
	    public static void connectDB() throws Exception {

	        Class.forName("org.postgresql.Driver");

	        connection = DriverManager.getConnection(
	                "jdbc:postgresql://localhost:5432/postgres",
	                "postgres",
	                "postgres");

	        System.out.println("Database Connected");
	    }

	    // INSERT
	    public static void insertStudent() throws Exception {

	        String query = "insert into students (reg_no, name, dept, year) VALUES (?, ?, ?, ?)";

	        PreparedStatement ps = connection.prepareStatement(query);

	        System.out.print("Student Reg No: ");
	        int reg_no = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Student Name: ");
	        String name = sc.nextLine();

	        System.out.print("Department: ");
	        String dept = sc.nextLine();

	        System.out.print("Enter Passed Out Year :");
	        int year = sc.nextInt();

	        ps.setInt(1, reg_no);
	        ps.setString(2, name);
	        ps.setString(3, dept);
	        ps.setInt(4, year);

	        int rows = ps.executeUpdate();

	        System.out.println(rows + " row inserted");

	        ps.close();
	    }

	    // UPDATE
	    public static void updateStudent() throws Exception {

	        String query = "update students SET name=?, dept=?, year=? WHERE reg_no=? ";

	        PreparedStatement ps = connection.prepareStatement(query);

	        System.out.print("Enter Reg No to Update: ");
	        int reg_no = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter New Name: ");
	        String name = sc.nextLine();
	        
	        System.out.print("Enter New Dept: ");
	        String dept = sc.nextLine();
	        
	        System.out.print("Enter the Passed Out Year ");
	        int year = sc.nextInt(); 
	        

	       ps.setString(1, name);
	       ps.setString(2, dept);
	       ps.setInt(3, year);
	       ps.setInt(4, reg_no);

	        int rows = ps.executeUpdate();

	        System.out.println(rows + " row updated");

	        ps.close();
	    }

	    // DELETE
	    public static void deleteStudent() throws Exception {

	        String query = "delete from students WHERE reg_no=?";

	        PreparedStatement ps = connection.prepareStatement(query);

	        System.out.print("Enter Reg No to Delete: ");
	        int reg_no = sc.nextInt();

	        ps.setInt(1, reg_no);

	        int rows = ps.executeUpdate();

	        System.out.println(rows + " row deleted");

	        ps.close();
	    }

	    // VIEW
	    public static void viewStudents() throws Exception {

	        String query = "select * from students";

	        PreparedStatement ps = connection.prepareStatement(query);

	        ResultSet rs = ps.executeQuery();

	        System.out.println("\nStudent Table Data:\n");

	        while (rs.next()) {

	            System.out.println(
	                    "Reg No: " + rs.getInt("reg_no") +
	                    ", Name: " + rs.getString("name") +
	                    ", Dept: " + rs.getString("dept") +
	                    ", Year: " + rs.getInt("year")
	            );
	        }

	        rs.close();
	        ps.close();
	    }

	    // MAIN METHOD
	    public static void main(String[] args) {

	        try {

	            connectDB();

	            while (true) {

	                System.out.println("1.Insert");
	                System.out.println("2.Update");
	                System.out.println("3.Delete");
	                System.out.println("4.View");
	                System.out.println("5.Exit");

	                System.out.print("Choose Option: ");
	                int choice = sc.nextInt();

	                switch (choice) {

	                    case 1:
	                        insertStudent();
	                        break;

	                    case 2:
	                        updateStudent();
	                        break;

	                    case 3:
	                        deleteStudent();
	                        break;

	                    case 4:
	                        viewStudents();
	                        break;

	                    case 5:
	                        connection.close();
	                        sc.close();
	                        System.exit(0);

	                    default:
	                        System.out.println("Invalid Choice");
	                }
	            }

	        } catch (Exception e) {
	            System.out.println(e);
	        }
	    }
	}


