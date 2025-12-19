import java.io.*;
import java.util.*;

class Student {
    int roll;
    String name;
    String branch;
    double cgpa;

    Student(int roll, String name, String branch, double cgpa) {
        this.roll = roll;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    public String toString() {
        return roll + "," + name + "," + branch + "," + cgpa;
    }
}

public class StudentManagementSystem {

    static final String FILE_NAME = "students.txt";
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) {
        int choice = 0;

        do {
            try {
                System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Student");
                System.out.println("2. View All Students");
                System.out.println("3. Search Student by Roll No");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");

                choice = Integer.parseInt(br.readLine());

                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewStudents();
                        break;
                    case 3:
                        searchStudent();
                        break;
                    case 4:
                        deleteStudent();
                        break;
                    case 5:
                        System.out.println("Exiting program...");
                        break;
                    default:
                        System.out.println("Invalid choice!");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 5);
    }

    static void addStudent() throws IOException {
        System.out.print("Enter Roll No: ");
        int roll = Integer.parseInt(br.readLine());

        System.out.print("Enter Name: ");
        String name = br.readLine();

        System.out.print("Enter Branch: ");
        String branch = br.readLine();

        System.out.print("Enter CGPA: ");
        double cgpa = Double.parseDouble(br.readLine());

        Student s = new Student(roll, name, branch, cgpa);

        FileWriter fw = new FileWriter(FILE_NAME, true);
        fw.write(s.toString() + "\n");
        fw.close();

        System.out.println("Student added successfully.");
    }

    static void viewStudents() throws IOException {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            System.out.println("No records found.");
            return;
        }

        BufferedReader fr = new BufferedReader(new FileReader(file));
        String line;

        System.out.println("\nRoll\tName\tBranch\tCGPA");
        System.out.println("---------------------------------");

        while ((line = fr.readLine()) != null) {
            String[] data = line.split(",");
            System.out.println(data[0] + "\t" + data[1] + "\t" + data[2] + "\t" + data[3]);
        }

        fr.close();
    }

    static void searchStudent() throws IOException {
        System.out.print("Enter Roll No to search: ");
        int rollNo = Integer.parseInt(br.readLine());

        BufferedReader fr = new BufferedReader(new FileReader(FILE_NAME));
        String line;
        boolean found = false;

        while ((line = fr.readLine()) != null) {
            String[] data = line.split(",");
            if (Integer.parseInt(data[0]) == rollNo) {
                System.out.println("\nStudent Found:");
                System.out.println("Roll No: " + data[0]);
                System.out.println("Name: " + data[1]);
                System.out.println("Branch: " + data[2]);
                System.out.println("CGPA: " + data[3]);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }

        fr.close();
    }

    static void deleteStudent() throws IOException {
        System.out.print("Enter Roll No to delete: ");
        int rollNo = Integer.parseInt(br.readLine());

        File inputFile = new File(FILE_NAME);
        File tempFile = new File("temp.txt");

        BufferedReader fr = new BufferedReader(new FileReader(inputFile));
        BufferedWriter bw = new BufferedWriter(new FileWriter(tempFile));

        String line;
        boolean deleted = false;

        while ((line = fr.readLine()) != null) {
            String[] data = line.split(",");
            if (Integer.parseInt(data[0]) != rollNo) {
                bw.write(line + "\n");
            } else {
                deleted = true;
            }
        }

        fr.close();
        bw.close();

        inputFile.delete();
        tempFile.renameTo(inputFile);

        if (deleted)
            System.out.println("Student record deleted.");
        else
            System.out.println("Student not found.");
    }
}
