import java.util.*;
import java.io.*;

public class staffPolicy2 extends enrollStaff
{
    private String status;

    public staffPolicy2(String name, String id, String phoneNumber, String emailAddress, String status) {
        super(name, id, phoneNumber, emailAddress);
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    private static ArrayList<staffPolicy2> staffPolicy2StatusList = new ArrayList<>();

    public static ArrayList<staffPolicy2> getStaffPolicy2StatusList() {
        return staffPolicy2StatusList;
    }

    public static void adminVerifyStaffPolicy2(Scanner src) {
        int len = getpremiumStaffCoverage().size();
        String name;
        String id;
        String phoneNumber;
        String emailAddress;
        String status;

        for (int i = 0; i < len; i++) {
            System.out.println("Staff " + (i + 1));
            System.out.println("Data :");
            name = getpremiumStaffCoverage().get(i).getName();
            System.out.println("Name : " + name);
            id = getpremiumStaffCoverage().get(i).getId();
            System.out.println("ID : " + id);
            phoneNumber = getpremiumStaffCoverage().get(i).getPhoneNumber();
            System.out.println("Phone Number : " + phoneNumber);
            emailAddress = getpremiumStaffCoverage().get(i).getEmailAddress();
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

            staffPolicy2 staff = new staffPolicy2(name, id, phoneNumber, emailAddress, status);
            staffPolicy2StatusList.add(staff);
        }

        saveStaffPolicy2StatusToFile();
    }

    public static int statusOfstaffPolicy2(String name) {
        for (staffPolicy2 data : staffPolicy2StatusList) {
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

    private static void saveStaffPolicy2StatusToFile() {
        try (FileWriter fw = new FileWriter("StaffPolicy2Status.txt", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

                for (staffPolicy2 data : staffPolicy2StatusList) {
                    out.println("Name: " + data.getName());
                    out.println("ID: " + data.getId());
                    out.println("Phone: " + data.getPhoneNumber());
                    out.println("Email: " + data.getEmailAddress());
                    out.println("Status: " + data.getStatus());
                    out.println("------------------------");
                }
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
