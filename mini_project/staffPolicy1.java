import java.util.*;
import java.io.*;

public class staffPolicy1 extends enrollStaff {
    private String status;

    public staffPolicy1(String name, String id, String phoneNumber, String emailAddress, String status) {
        super(name, id, phoneNumber, emailAddress);
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    private static ArrayList<staffPolicy1> staffPolicy1StatusList = new ArrayList<>();

    public static ArrayList<staffPolicy1> getStaffPolicy1StatusList() {
        return staffPolicy1StatusList;
    }

    public static void adminVerifyStaffPolicy1(Scanner src) {
        int len = getStandardStaffHealthPlan().size();
        String name;
        String id;
        String phoneNumber;
        String emailAddress;
        String status;

        for (int i = 0; i < len; i++) {
            System.out.println("Staff " + (i + 1));
            System.out.println("Data :");
            name = getStandardStaffHealthPlan().get(i).getName();
            System.out.println("Name : " + name);
            id = getStandardStaffHealthPlan().get(i).getId();
            System.out.println("ID : " + id);
            phoneNumber = getStandardStaffHealthPlan().get(i).getPhoneNumber();
            System.out.println("Phone Number : " + phoneNumber);
            emailAddress = getStandardStaffHealthPlan().get(i).getEmailAddress();
            System.out.println("Email Address : " + emailAddress);

            System.out.print("Enter status (active/inactive): ");
            status = src.nextLine();

            if(status.equalsIgnoreCase("active")) {
                System.out.println("Staff is active.");
            } else if (status.equalsIgnoreCase("inactive")) {
                System.out.println("Staff is inactive.");
            } else {
                System.out.println("Invalid status. Please enter 'active' or 'inactive' (u can enter ACTIVE or INACTIVE also).");
                continue; 
            }

            staffPolicy1 staff = new staffPolicy1(name, id, phoneNumber, emailAddress, status);
            staffPolicy1StatusList.add(staff);
        }

        saveStaffPolicy1StatusToFile();
    }

    public static int statusOfstaffPolicy1(String name) {
        for (staffPolicy1 data : staffPolicy1StatusList) {
            if (data.getName().equalsIgnoreCase(name)) {
                String status = data.getStatus();
                if (status == null || status.isEmpty()) {
                    return -1; 
                } else if (status.equalsIgnoreCase("active")) {
                    return 1;
                } else if (status.equalsIgnoreCase("inactive")) {
                    return 0; 
                }
            }
        }
        return -2; 
    }
    

    private static void saveStaffPolicy1StatusToFile() {
        try (FileWriter fw = new FileWriter("StaffPolicy1Status.txt", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

            for (staffPolicy1 data : staffPolicy1StatusList) {
                out.println("Name: " + data.getName());
                    out.println("ID: " + data.getId());
                    out.println("Phone: " + data.getPhoneNumber());
                    out.println("Email: " + data.getEmailAddress());
                    out.println("Status: " + data.getStatus());
                    out.println("------------------------");
            }

            System.out.println("Staff policy statuses have been saved to StaffPolicy1Status.txt.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
