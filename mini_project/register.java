import java.util.ArrayList;
import java.util.Scanner;

public class register 
{
    ArrayList<studentLogin> studentList;
    ArrayList<adminLogin> adminList;
    ArrayList<staffLogin> staffList;

    public register(ArrayList<studentLogin> studentList, ArrayList<adminLogin> adminList, ArrayList<staffLogin> staffList) 
    {
        this.studentList = studentList;
        this.adminList = adminList;
        this.staffList = staffList;
    }

    public void registerUser(Scanner src) 
    {
        String phoneNumber, emailAddress, userName, password;

        System.out.println("\nRegister as : ");
        System.out.println("1.) Admin ");
        System.out.println("2.) Staff ");
        System.out.println("3.) Student ");
        System.out.println("4.) Exit ");
        System.out.print("Enter option : ");
        int registerOption = src.nextInt();
        src.nextLine();

        if (registerOption < 1 || registerOption > 3) 
        {
            System.out.println("Invalid option!!!");
            return;
        }
        System.out.println("\n\tRegistration form \n");
        System.out.print("Enter PhoneNumber : ");
        phoneNumber = src.nextLine();
        System.out.print("Enter EmailAddress : ");
        emailAddress = src.nextLine();
        System.out.print("Enter username: ");
        userName = src.nextLine();
        System.out.print("Enter password: ");
        password = src.nextLine();

        User user = new User(userName, password, phoneNumber, emailAddress);

        switch (registerOption) 
        {
            case 1:
                if (user.isAdmin()) 
                {
                    adminList.add(new adminLogin(userName, password));
                    System.out.println("Admin registered successfully!");
                } 
                else 
                {
                    System.out.println("Invalid Admin credentials!");
                }
                break;

            case 2:
                if (user.isStaff()) 
                {
                    staffList.add(new staffLogin(userName, password));
                    System.out.println("Staff registered successfully!");
                } 
                else 
                {
                    System.out.println("Invalid Staff credentials!");
                }
                break;

            case 3:
                if (user.isStudent()) 
                {
                    studentList.add(new studentLogin(userName, password));
                    System.out.println("Student registered successfully!");
                } 
                else 
                {
                    System.out.println("Invalid Student credentials!");
                }
                break;
            case 4:
                System.out.println("Exiting.....");
                return;
            default:
                System.out.println("Invalid option!!!");
                break;
        }
    }
}
