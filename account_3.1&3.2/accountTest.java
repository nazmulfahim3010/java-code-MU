import java.util.Scanner;

public class accountTest{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        account myAccount = new account();
        System.out.printf("intial name is: %s%n%n",myAccount.getName());
        System.out.println("please enter the name: ");
        
        String theName = input.nextLine();
        myAccount.setName(theName);
        System.out.println();

        System.out.printf("Name in object my account is : %s%n%n",myAccount.getName());
    }
}