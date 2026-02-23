public class studentLogin implements UserAuthentication 
{
    private String userName;
    private String password;

    public studentLogin(String userName, String password) 
    {
        this.userName = userName;
        this.password = password;
    }

    @Override
    public String getUserName() 
    {
        return userName;
    }

    @Override
    public String getPassword() 
    {
        return password;
    }

    @Override
    public void setUserName(String userName) 
    {
        this.userName = userName;
    }

    @Override
    public void setPassword(String password) 
    {
        this.password = password;
    }

    public void displayStudentInfo() 
    {
        System.out.println("Student Username : " + userName);
        System.out.println("Student Password : " + password);
    }

    public boolean validateCredentials(String inputUserName, String inputPassword) 
    {
        return this.userName.equals(inputUserName) && this.password.equals(inputPassword);
    }
}
