import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class login {
    private ArrayList<studentLogin> studentList;
    private ArrayList<adminLogin> adminList;
    private ArrayList<staffLogin> staffList;

    public login(ArrayList<studentLogin> studentList, ArrayList<adminLogin> adminList, ArrayList<staffLogin> staffList) {
        this.studentList = studentList;
        this.adminList = adminList;
        this.staffList = staffList;
    }

    public void loginUser(Scanner scanner) {
        int loginOption;

        while (true) {
            System.out.println("\nLogin as : ");
            System.out.println("1.) Admin ");
            System.out.println("2.) Staff ");
            System.out.println("3.) Student ");
            System.out.println("4.) Exit ");
            System.out.print("Enter option : ");

            loginOption = scanner.nextInt();
            scanner.nextLine();

            if (loginOption == 4) {
                System.out.println("Exiting login system");
                break;
            }

            if (loginOption < 1 || loginOption > 4) {
                System.out.println("Invalid option");
                continue;
            }

            System.out.println("\n\tLogin form \n");
            System.out.print("Enter username: ");
            String inputUserName = scanner.nextLine();
            System.out.print("Enter password: ");
            String inputPassword = scanner.nextLine();

            boolean found = false;

            switch (loginOption) {
                case 1:
                    for (adminLogin admin : adminList) {
                        if (admin.getUserName().equals(inputUserName) && admin.getPassword().equals(inputPassword)) {
                            System.out.println("Admin login successful!");
                            found = true;
                            adminVerfication.verifyAdmin(scanner);
                            break;
                        }
                    }
                    break;

                case 2:
                    for (staffLogin staff : staffList) {
                        if (staff.getUserName().equals(inputUserName) && staff.getPassword().equals(inputPassword)) {
                            System.out.println("Staff login successful!");
                            found = true;
                            while (true) {
                                System.out.println("\n\tStaff menu\n");
                                System.out.println("1.) Show all Staff policies");
                                System.out.println("2.) Status of Staff policies");
                                System.out.println("3.) Exit");

                                System.out.print("Enter option: ");
                                int staffOption = scanner.nextInt();
                                scanner.nextLine();

                                switch (staffOption) {
                                    case 1:
                                        enrollStaff.displayPoliciesForStaff(scanner);
                                        System.out.println("Administration will verify your details and enroll you in the selected policy.");
                                        break;

                                    case 2:
                                        int status1 = staffPolicy1.statusOfstaffPolicy1(inputUserName);
                                        String str1 = getStatusMessage(status1);
                                        System.out.println("Standard Staff Health Plan Status : " + str1);

                                        int status2 = staffPolicy2.statusOfstaffPolicy2(inputUserName);
                                        String str2 = getStatusMessage(status2);
                                        System.out.println("Premium Staff Coverage Status : " + str2);
                                        break;

                                    case 3:
                                        System.out.println("Exiting staff login system");
                                        break;

                                    default:
                                        System.out.println("Invalid option");
                                        break;
                                }

                                if (staffOption == 3)
                                    break;
                            }
                        }
                    }
                    break;

                case 3:
                    for (studentLogin student : studentList) {
                        if (student.getUserName().equals(inputUserName) && student.getPassword().equals(inputPassword)) {
                            System.out.println("Student login successful!");
                            found = true;
                            while (true) {
                                System.out.println("\n\tStudent menu\n");
                                System.out.println("1.) Show all Student policies");
                                System.out.println("2.) Status of Student policies");
                                System.out.println("3.) Exit");

                                System.out.print("Enter option: ");
                                int studentOption = scanner.nextInt();
                                scanner.nextLine();

                                switch (studentOption) {
                                    case 1:
                                        enrollStudent.displayPoliciesForStudents(scanner);
                                        System.out.println("Administration will verify your details and enroll you in the selected policy.");
                                        break;

                                    case 2:
                                        int s1 = studentPolicy1.statusOfstudentPolicy1(inputUserName);
                                        String sm1 = getStatusMessage(s1);
                                        System.out.println("Basic Health Policy Status : " + sm1);

                                        int s2 = studentPolicy2.statusOfstudentPolicy2(inputUserName);
                                        String sm2 = getStatusMessage(s2);
                                        System.out.println("Comprehensive Student Policy Status : " + sm2);
                                        break;

                                    case 3:
                                        System.out.println("Exiting student login system");
                                        break;

                                    default:
                                        System.out.println("Invalid option");
                                        break;
                                }

                                if (studentOption == 3)
                                    break;
                            }
                        }
                    }
                    break;
            }

            if (!found) {
                System.out.println("Login failed!! Incorrect username or password.");
            }
        }
    }

    private String getStatusMessage(int statusCode) {
        if (statusCode == 1) return "Verified";
        else if (statusCode == -1) return "Pending";
        else return "Not Verified";
    }

    public void saveStudentLoginDataToFile() {
        try (FileWriter fw = new FileWriter("studentlogindata.txt", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            for (studentLogin student : studentList) {
                out.println("Username: " + student.getUserName());
                out.println("Password: " + student.getPassword());
                out.println("------------------------");
            }
            System.out.println("Student login data saved to studentlogindata.txt.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public void saveStaffLoginDataToFile() {
        try (FileWriter fw = new FileWriter("stafflogindata.txt", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            for (staffLogin staff : staffList) {
                out.println("Username: " + staff.getUserName());
                out.println("Password: " + staff.getPassword());
                out.println("------------------------");
            }
            System.out.println("Staff login data saved to stafflogindata.txt.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    public void saveAdminLoginDataToFile() {
        try (FileWriter fw = new FileWriter("adminlogindata.txt", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            for (adminLogin admin : adminList) {
                out.println("Username: " + admin.getUserName());
                out.println("Password: " + admin.getPassword());
                out.println("------------------------");
            }
            System.out.println("Admin login data saved to adminlogindata.txt.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
