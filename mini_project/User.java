public class User implements UserAuthentication 
{
    private String userName;
    private String password;
    private String phoneNumber;
    private String emailAddress;

    public User(String userName, String password , String phoneNumber, String emailAddress) 
    {
        this.userName = userName;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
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

    public String getPhoneNumber() 
    {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) 
    {
        this.phoneNumber = phoneNumber;
    }

    public String getEmailAddress() 
    {
        return emailAddress;
    }

    public void setEmailAddress(String emailAddress) 
    {
        this.emailAddress = emailAddress;
    }
    
    boolean isAdmin() 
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
            return false;
        }
        else if(chars[3] == 'S' || chars[0] == 's') 
        {
            return false;
        }
        
        return false;
    }

    boolean isStaff()
    {
        char[] chars = userName.toCharArray();

        if(chars[0] == 'S' || chars[0] == 's') 
        {
            return true;
        }
        else if(chars[1] == 'T' || chars[0] == 't') 
        {
            return false;
        }
        else if(chars[2] == 'A' || chars[0] == 'a') 
        {
            return false;
        }
        else if(chars[3] == 'F' || chars[0] == 'f') 
        {
            return false;
        }
        return false;
    }

    boolean isStudent() 
    {
        char[] chars = userName.toCharArray();

        if(chars[0] == 'S' || chars[0] == 's') 
        {
            return true;
        }
        else if(chars[1] == 'T' || chars[0] == 't') 
        {
            return false;
        }
        else if(chars[2] == 'U' || chars[0] == 'u') 
        {
            return false;
        }
        else if(chars[3] == 'D' || chars[0] == 'd') 
        {
            return false;
        }
        return false;
    }
}
