import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class enrollStudent implements Serializable 
{
    private String phoneNumber, emailAddress, name, id;

    public enrollStudent(String name, String id, String phoneNumber, String emailAddress) 
    {
        this.name = name;
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    public String getEmailAddress() { return emailAddress; }
    public void setEmailAddress(String emailAddress) { this.emailAddress = emailAddress; }

    private static ArrayList<enrollStudent> basicHealthPolicy = new ArrayList<>();

    public static ArrayList<enrollStudent> getBasicHealthPolicy() 
    {
        return basicHealthPolicy;
    }

    private static ArrayList<enrollStudent> comprehensivePolicy = new ArrayList<>();

    public static ArrayList<enrollStudent> getComprehensivePolicy() 
    {
        return comprehensivePolicy;
    }

    public static void displayPoliciesForStudents(Scanner scanner) 
    {
        while (true) 
        {
            System.out.println("\n\tStudent Policies\n");
            System.out.println("Currently we have the following policies\n");
            System.out.println("1.) Basic Health Policy");
            System.out.println("2.) Comprehensive Student Policy");
            System.out.println("3.) Exit");

            System.out.print("Enter option: ");
            int option = scanner.nextInt();
            scanner.nextLine(); 

            String id, name, phoneNumber, emailAddress;

            switch (option) 
            {
                case 1:
                    System.out.println("\nBasic Health Policy\n");
                    System.out.println("Description  : Provides essential medical coverage for outpatient care, emergencies, and annual check-ups for free.");
                    System.out.print("Do you want to enroll in this policy? (yes/no) : ");
                    String enrollOption = scanner.nextLine();

                    if (enrollOption.equalsIgnoreCase("yes")) 
                    {
                        System.out.print("Enter ID: ");
                        id = scanner.nextLine();
                        System.out.print("Enter Name: ");
                        name = scanner.nextLine();
                        System.out.print("Enter Phone Number: ");
                        phoneNumber = scanner.nextLine();
                        System.out.print("Enter Email Address: ");
                        emailAddress = scanner.nextLine();

                        enrollStudent student = new enrollStudent(name, id, phoneNumber, emailAddress);
                        basicHealthPolicy.add(student);
                        saveToTxtFile(student, "basicHealthPolicy.txt");

                        System.out.println("You have successfully enrolled in the Basic Health Policy.");
                    } 
                    else 
                    {
                        System.out.println("You have not enrolled in the Basic Health Policy.");
                    }
                    break;

                case 2:
                    System.out.println("\nComprehensive Student Policy\n");
                    System.out.println("Description : Extensive coverage for inpatient care, mental health, surgeries, and global emergencies.");
                    System.out.print("Do you want to enroll in this policy? (yes/no) : ");
                    String enrollOption2 = scanner.nextLine();

                    if (enrollOption2.equalsIgnoreCase("yes")) 
                    {
                        System.out.print("Enter ID: ");
                        id = scanner.nextLine();
                        System.out.print("Enter Name: ");
                        name = scanner.nextLine();
                        System.out.print("Enter Phone Number: ");
                        phoneNumber = scanner.nextLine();
                        System.out.print("Enter Email Address: ");
                        emailAddress = scanner.nextLine();

                        enrollStudent student = new enrollStudent(name, id, phoneNumber, emailAddress);
                        comprehensivePolicy.add(student);
                        saveToTxtFile(student, "comprehensivePolicy.txt");

                        System.out.println("You have successfully enrolled in the Comprehensive Student Policy.");
                    } 
                    else 
                    {
                        System.out.println("You have not enrolled in the Comprehensive Student Policy.");
                    }
                    break;

                case 3:
                    System.out.println("Exiting enrollment menu...");
                    return;

                default:
                    System.out.println("Invalid input!!");
                    break;
            }
        }
    }

    public static void displayBasicHealthPolicyData() 
    {
        System.out.println("Basic Health Policy Data:");
        for (enrollStudent student : basicHealthPolicy) 
        {
            System.out.println("Name: " + student.getName() + ", ID: " + student.getId() +
                               ", Phone Number: " + student.getPhoneNumber() +
                               ", Email Address: " + student.getEmailAddress());
        }
    }

    public static void displayComprehensivePolicyData() 
    {
        System.out.println("Comprehensive Policy Data:");
        for (enrollStudent student : comprehensivePolicy) 
        {
            System.out.println("Name: " + student.getName() + ", ID: " + student.getId() +
                               ", Phone Number: " + student.getPhoneNumber() +
                               ", Email Address: " + student.getEmailAddress());
        }
    }

    private static void saveToTxtFile(enrollStudent student, String filename) 
    {
        try (FileWriter fw = new FileWriter(filename, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) 
        {
            out.println("Name: " + student.getName());
            out.println("ID: " + student.getId());
            out.println("Phone: " + student.getPhoneNumber());
            out.println("Email: " + student.getEmailAddress());
            out.println("------------------------");
        } 
        catch (IOException e) 
        {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
