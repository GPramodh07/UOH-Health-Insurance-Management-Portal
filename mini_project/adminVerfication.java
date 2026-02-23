import java.util.Scanner;

public class adminVerfication 
{
    public static void verifyAdmin(Scanner src) 
    {
        while (true) 
        {
            System.out.println("\n\tWelcome to the Admin Portal\n");
            System.out.println("\n\tAdmin menu\n");
            System.out.println("1.) View Staff Enrollments ");
            System.out.println("2.) View Student Enrollments ");
            System.out.println("3.) Exit ");
            System.out.print("Enter option : ");
            int adminOption = src.nextInt();
            src.nextLine(); 

            switch (adminOption) 
            {
                case 1:
                    System.out.println("\n\tStaff Enrollments \n");
                    while (true) 
                    {
                        System.out.println("1.) Standard Staff Health Plan Enrollments Data");
                        System.out.println("2.) Premium Staff Coverage Enrollments Data");
                        System.out.println("3.) Exit");
                        System.out.print("Enter option: ");
                        int option = src.nextInt();
                        src.nextLine();

                        switch (option) 
                        {
                            case 1:
                                staffPolicy1.adminVerifyStaffPolicy1(src);
                                break;

                            case 2:
                                staffPolicy2.adminVerifyStaffPolicy2(src);
                                break;
                            case 3:
                                System.out.println("Exiting to Admin Menu.....");
                                break;  
                            default:
                                System.out.println("Invalid option");
                                break;
                        }    
                        if (option == 3) break; 
                    }
                    break; 

                case 2:
                    System.out.println("\n\tStudent Enrollments \n");
                    while (true) 
                    {
                        System.out.println("1.) Basic Health Policy Enrollments Data");
                        System.out.println("2.) Comprehensive Student Policy Enrollments Data");
                        System.out.println("3.) Exit");
                        System.out.print("Enter option: ");
                        int option = src.nextInt();
                        src.nextLine();

                        switch (option) 
                        {
                            case 1:
                                studentPolicy1.adminVerifyStudentPolicy1(src);
                                break;
                            case 2:
                                studentPolicy2.adminVerifyStudentPolicy2(src);
                                break;
                            case 3:
                                System.out.println("Exiting to Admin Menu.....");
                                break; 
                            default:
                                System.out.println("Invalid option");
                                break;
                        }    
                        if (option == 3) break; 
                    }
                    break;  

                case 3:
                    System.out.println("Exiting.....");
                    return;  

                default:
                    System.out.println("Invalid option!!!");
                    break;
            }    
        }
    }
}
