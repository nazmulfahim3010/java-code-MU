import java.util.Scanner;

public class accountTest{
    public static void main(String [] args){
        Scanner input = new Scanner(System.in);
        System.out.println("what is your name person 1: ");
        String name = input.nextLine();
        System.out.println("Enter your balance person 1: ");
        double balance = input.nextDouble();
        input.nextLine();
        System.out.println("what is your name person 2: ");
        String name1 = input.nextLine();
        System.out.println("Enter your balance person 2: ");
        double balance1 = input.nextDouble();
        input.nextLine(); 

        account ac1 = new account(name,balance);
        account ac2 = new account(name1,balance1);

        System.out.printf("%s balance : $%.2f%n%n",ac1.getName(),ac1.getBalance());
        System.out.printf("%s balance : $%.2f%n%n",ac2.getName(),ac2.getBalance());

        System.out.printf("Enter deposite amount for person: ");
        double depos1= input.nextDouble();
        System.out.printf("%n adding %.2f on %s 's account %n",depos1,ac1.getName());
        ac1.deposit(depos1);

        System.out.printf("Enter deposite amount for person 2: ");
        double depos2= input.nextDouble();
        System.out.printf("%n adding %.2f on %s 's account %n",depos2,ac2.getName());
        ac1.deposit(depos2);
        ///similar checking balance

        
   
    }
    
}