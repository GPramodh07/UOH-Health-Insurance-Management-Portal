import java.util.Scanner;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n\tWelcome to the UOH Health Insurance Management Portal!");

        ArrayList<studentLogin> studentList = new ArrayList<>();
        ArrayList<adminLogin> adminList = new ArrayList<>();
        ArrayList<staffLogin> staffList = new ArrayList<>();

        register reg = new register(studentList, adminList, staffList);

        while (true) {
            System.out.println("\nMenu");
            System.out.println("1.) Register ");
            System.out.println("2.) Login ");
            System.out.println("3.) Exit ");
            System.out.print("Enter option : ");
            int option = scanner.nextInt();
            scanner.nextLine(); 

            switch (option) {
                case 1:
                    reg.registerUser(scanner);
                    break;

                case 2:
                    login log = new login(studentList, adminList, staffList);
                    log.loginUser(scanner);
                    break;

                case 3:
                    System.out.println("Exiting.....");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid option!!!");
                    break;
            }
        }
    }
}
