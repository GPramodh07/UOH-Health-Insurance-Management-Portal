import java.util.*;
import java.io.*;

public class studentPolicy1 extends enrollStudent
{
    private String status;

    public studentPolicy1(String name, String id, String phoneNumber, String emailAddress, String status) {
        super(name, id, phoneNumber, emailAddress);
        this.status = status;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    private static ArrayList<studentPolicy1> studentPolicy1StatusList = new ArrayList<>();

    public static ArrayList<studentPolicy1> getStudentPolicy1StatusList() {
        return studentPolicy1StatusList;
    }

    public static void adminVerifyStudentPolicy1(Scanner src) {
        int len = getBasicHealthPolicy().size();
        String name;
        String id;
        String phoneNumber;
        String emailAddress;
        String status;

        for (int i = 0; i < len; i++) {
            System.out.println("Student " + (i + 1));
            System.out.println("Data :");
            name = getBasicHealthPolicy().get(i).getName();
            System.out.println("Name : " + name);
            id = getBasicHealthPolicy().get(i).getId();
            System.out.println("ID : " + id);
            phoneNumber = getBasicHealthPolicy().get(i).getPhoneNumber();
            System.out.println("Phone Number : " + phoneNumber);
            emailAddress = getBasicHealthPolicy().get(i).getEmailAddress();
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

            studentPolicy1 student = new studentPolicy1(name, id, phoneNumber, emailAddress, status);
            studentPolicy1StatusList.add(student);
        }

        saveStudentPolicy1StatusToFile();
    }

    public static int statusOfstudentPolicy1(String name) {
        for (studentPolicy1 data : studentPolicy1StatusList) {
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

    private static void saveStudentPolicy1StatusToFile() {
        try (FileWriter fw = new FileWriter("StudentPolicy1Status.txt", true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {

                for (studentPolicy1 data : studentPolicy1StatusList) {
                    out.println("Name: " + data.getName());
                    out.println("ID: " + data.getId());
                    out.println("Phone: " + data.getPhoneNumber());
                    out.println("Email: " + data.getEmailAddress());
                    out.println("Status: " + data.getStatus());
                    out.println("------------------------");
                }
        } catch (IOException e) {
            System.out.println("An error occurred while saving the data.");
            e.printStackTrace();
        }
    }
}

