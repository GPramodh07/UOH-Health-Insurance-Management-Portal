import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class enrollStaff implements Serializable {

    private String phoneNumber, emailAddress, name, id;

    public enrollStaff(String name, String id, String phoneNumber, String emailAddress) {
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

    private static ArrayList<enrollStaff> standardStaffHealthPlan = new ArrayList<>();

    public static ArrayList<enrollStaff> getStandardStaffHealthPlan() {
        return standardStaffHealthPlan;
    }
    private static ArrayList<enrollStaff> premiumStaffCoverage = new ArrayList<>();

    public static ArrayList<enrollStaff> getpremiumStaffCoverage() {
        return premiumStaffCoverage;
    }

    public static void displayPoliciesForStaff(Scanner scanner) {
        while (true) {
            System.out.println("\n\tStaff Policies\n");
            System.out.println("Currently we have the following policies\n");
            System.out.println("1.) Standard Staff Health Plan");
            System.out.println("2.) Premium Staff Coverage");
            System.out.println("3.) Exit");

            System.out.print("Enter option: ");
            int option = scanner.nextInt();
            scanner.nextLine();

            String id, name, phoneNumber, emailAddress;

            switch (option) {
                case 1:
                    System.out.println("\nStandard Staff Health Plan\n");
                    System.out.println("Description  : Essential coverage for outpatient, hospitalization, and emergencies.");
                    System.out.print("Do you want to enroll in this policy? (yes/no) : ");
                    String enrollOption = scanner.nextLine();

                    if (enrollOption.equalsIgnoreCase("yes")) {
                        System.out.print("Enter ID: ");
                        id = scanner.nextLine();
                        System.out.print("Enter Name: ");
                        name = scanner.nextLine();
                        System.out.print("Enter Phone Number: ");
                        phoneNumber = scanner.nextLine();
                        System.out.print("Enter Email Address: ");
                        emailAddress = scanner.nextLine();

                        enrollStaff staff = new enrollStaff(name, id, phoneNumber, emailAddress);
                        standardStaffHealthPlan.add(staff);
                        saveToTxtFile(staff, "standardStaffHealthPlan.txt");

                        System.out.println("You have successfully enrolled in the Standard Staff Health Plan.");
                    } else {
                        System.out.println("You have not enrolled in the Standard Staff Health Plan.");
                    }
                    break;

                case 2:
                    System.out.println("\nPremium Staff Coverage:");
                    System.out.println("Description : Comprehensive coverage with additional benefits.");
                    System.out.print("Do you want to enroll in this policy? (yes/no) : ");
                    String enrollOption2 = scanner.nextLine();

                    if (enrollOption2.equalsIgnoreCase("yes")) {
                        System.out.print("Enter ID: ");
                        id = scanner.nextLine();
                        System.out.print("Enter Name: ");
                        name = scanner.nextLine();
                        System.out.print("Enter Phone Number: ");
                        phoneNumber = scanner.nextLine();
                        System.out.print("Enter Email Address: ");
                        emailAddress = scanner.nextLine();

                        enrollStaff staff = new enrollStaff(name, id, phoneNumber, emailAddress);
                        premiumStaffCoverage.add(staff);
                        saveToTxtFile(staff, "premiumStaffCoverage.txt");

                        System.out.println("You have successfully enrolled in the Premium Staff Coverage.");
                    } else {
                        System.out.println("You have not enrolled in the Premium Staff Coverage.");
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

    public static void displayStandardStaffHealthPlanData() {
        System.out.println("Standard Staff Health Plan Data:");
        for (enrollStaff staff : standardStaffHealthPlan) {
            System.out.println("Name: " + staff.getName() + ", ID: " + staff.getId() +
                               ", Phone Number: " + staff.getPhoneNumber() +
                               ", Email Address: " + staff.getEmailAddress());
        }
    }

    public static void displayPremiumStaffCoverageData() {
        System.out.println("Premium Staff Coverage Data:");
        for (enrollStaff staff : premiumStaffCoverage) {
            System.out.println("Name: " + staff.getName() + ", ID: " + staff.getId() +
                               ", Phone Number: " + staff.getPhoneNumber() +
                               ", Email Address: " + staff.getEmailAddress());
        }
    }

    private static void saveToTxtFile(enrollStaff staff, String filename) {
        try (FileWriter fw = new FileWriter(filename, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            out.println("Name: " + staff.getName());
            out.println("ID: " + staff.getId());
            out.println("Phone: " + staff.getPhoneNumber());
            out.println("Email: " + staff.getEmailAddress());
            out.println("------------------------");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
