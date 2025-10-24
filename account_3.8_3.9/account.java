public class account{
    private String name;
    private double balance;

    public account(String name,double balance){
        this.name=name;

        if(balance>0.0){
            this.balance=balance;
        }
    }
    public void deposit(double depositeAmount){
        if(depositeAmount>0.0){
            balance = balance + depositeAmount;
        }
    }
    public double getBalance(){
        return balance;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }
}