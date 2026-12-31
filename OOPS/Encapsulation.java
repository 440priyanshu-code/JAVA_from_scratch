class Account 
{
    public String name ;
    protected String email;
    private String password;


// Since we used private for passwords ,now to access the password we will use getter and setter 
//getter & setter 
public String getPassword()
  {
    return this.password;
  }
  public void setPassword(String pass)
  {
    this.password = pass;
  }
}

public class Encapsulation
{
    public static void main(String[] args) {
        Account account1 = new Account();
        account1.name ="Shivam mishra";
        account1.email = "mishra@gmail.com";
        account1.setPassword("abcd");
        System.out.println(account1.getPassword());
    }
} 
 