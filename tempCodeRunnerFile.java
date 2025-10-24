import java.util.Scanner;

public class accountTest{
    public void main(String [] args){
        account ac1 = new account("Fahim",500);
        account ac2 = new account("machi",200);

        System.out.printf("%s balance : $%.2f%n%n",ac1.getName(),ac1.getBalance());
        System.out.printf("%s balance : $%.2f%n%n",ac2.getName(),ac2.getBalance());

    }
    
}