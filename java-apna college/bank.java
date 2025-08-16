

class Account{
    public String name;
    protected String email;
}

public class bank {
    public static void main(String args[]){
        Account account1=new Account();
account1.name="Apna college";
account1.email="apnacollegeemail.com";
account1.setPassword("abcd");
System.out.println(account1.getPassword());
    }
}
