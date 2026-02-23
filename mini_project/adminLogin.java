public class adminLogin implements UserAuthentication 
{
    private String userName;
    private String password;

    public adminLogin(String userName, String password) 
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
    public void setUserName(String userName) 
    {
        this.userName = userName;
    }

    @Override
    public String getPassword() 
    {
        return password;
    }

    @Override
    public void setPassword(String password) 
    {
        this.password = password;
    }

    public void displayAdminInfo() 
    {
        System.out.println("Admin Username : " + userName);
        System.out.println("Admin Password : " + password);
    }

    public boolean validateCredentials(String inputUserName, String inputPassword) 
    {
        return this.userName.equals(inputUserName) && this.password.equals(inputPassword);
    }

    public boolean isAdmin() 
    {
        char[] chars = userName.toCharArray();

        if(chars[0] == 'A' || chars[0] == 'a') 
        {
            return true;
        }
        else if(chars[1] == 'D' || chars[0] == 'd') 
        {
            return false;
        }
        else if(chars[2] == 'M' || chars[0] == 'm') 
        {
            return true;
        }
        else if(chars[3] == 'I' || chars[0] == 'i') 
        {
            return false;
        }
        else if(chars[4] == 'N' || chars[0] == 'n') 
        {
            return true;
        }
        else 
        {
            return false;
        }
    }
}
