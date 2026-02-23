# UOH Health Insurance Management Portal

## Overview
The UOH Health Insurance Management Portal is a Java-based application designed to manage health insurance policies for students, staff, and administrators. The portal provides functionalities for user registration, login, and policy management.

## Features
- **User Registration**: Allows students, staff, and administrators to register.
- **User Login**: Enables registered users to log in and access their respective functionalities.
- **Policy Management**: Includes various health insurance policies for students and staff.
- **Policy Enrollment**: Students and staff can enroll in specific policies.
- **Policy Status Tracking**: Users can view the status of their enrolled policies.

## Project Structure
The project contains the following key files:

### Source Files
- `Main.java`: The entry point of the application. It provides the main menu for registration, login, and exit.
- `register.java`: Handles user registration for students, staff, and administrators.
- `login.java`: Manages user login functionality.
- `studentLogin.java`, `staffLogin.java`, `adminLogin.java`: Classes for handling specific user roles.
- `User.java`: Represents a generic user in the system.
- `UserAuthentication.java`: Handles user authentication.
- `enrollStudent.java`, `enrollStaff.java`: Manage policy enrollment for students and staff.
- `staffPolicy1.java`, `staffPolicy2.java`: Define specific staff policies.
- `studentPolicy1.java`, `studentPolicy2.java`: Define specific student policies.
- `adminVerfication.java`: Handles administrative verification tasks.

### Data Files
- `basicHealthPolicy.txt`, `comprehensivePolicy.txt`: Contain details of available health policies.
- `premiumStaffCoverage.txt`, `standardStaffHealthPlan.txt`: Provide information on staff-specific policies.
- `StaffPolicy1Status.txt`, `StaffPolicy2Status.txt`: Track the status of staff policies.
- `StudentPolicy1Status.txt`, `StudentPolicy2Status.txt`: Track the status of student policies.
- `adminLogin.txt`: Stores administrative login details.

## How to Run
1. Ensure you have Java installed on your system.
2. Navigate to the project directory in your terminal.
3. Compile the Java files using the following command:
   ```
   javac *.java
   ```
4. Run the application using the command:
   ```
   java Main
   ```

## Menu Options
1. **Register**: Allows new users to register.
2. **Login**: Enables registered users to log in.
3. **Exit**: Exits the application.

## Dependencies
- Java Development Kit (JDK)

## Notes
- Ensure that all `.txt` files are in the same directory as the compiled `.class` files.
- The application uses these files to manage and display policy details.

## Future Enhancements
- Add a graphical user interface (GUI).
- Implement database integration for persistent data storage.
- Enhance security features for user authentication.
- Add support for policy recommendations based on user profiles.

## Author
- Developed as part of a mini-project for learning Java programming.