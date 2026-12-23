import java.util.Scanner;
public class BankingSystem
{
    static Scanner sc = new Scanner(System.in);
    public static void main(String args[]){
        // JAVA BANKING PROGRAM
        double balance = 0.00;
        boolean isRunning = true;
        int choice;
        while(isRunning){
        System.out.println("\n**********************");
        System.out.println("*** BANKING SYSTEM ***");
        System.out.println("1. Show Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");
        System.out.println("**********************");
        System.out.print("Enter your choice (1-4): ");
        choice = sc.nextInt();

        switch(choice){
            case 1 -> showBalance(balance);
            case 2 -> balance += deposit();
            case 3 -> balance -= withdraw(balance);
            case 4 -> {
                System.out.println("\n**********************");
                System.out.println("SYSTEM: Program closed"); 
                System.out.println("**********************");
                isRunning = false;
            }
            default -> System.out.println("ERROR: INVALID VALUE");
        }
        }
        sc.close();
    }
    static void showBalance(double balance){
        System.out.println("\n**********************");
        System.out.printf("Current Balance: ₹%.3f\n", balance);
        System.out.println("**********************");

    }
    static double deposit(){
        double amount = 0.0;
        System.out.println("\n**********************");
        System.out.print("Enter an amount to deposit: ");
        amount = sc.nextDouble();
        if (amount <= 0) {
            System.out.println("ERROR: Amount can't be negative or zero");
            System.out.println("**********************");
            return 0;
        }
        else{
            System.out.println("SYSTEM: Amount deposited successfully");
            System.out.println("**********************");
            return amount;
        }
    }
    static double withdraw(double balance){
        double amount;
        System.out.println("\n**********************");
        System.out.print("Enter the amount to be withdrawn: ");
        amount = sc.nextDouble();
        if(amount > balance){
            System.out.println("ERROR: Insufficent funds available");
            System.out.println("**********************");
            return 0;
        }
        else if(amount <= 0){
            System.out.println("ERROR: Amount can't be negative or zero");
            System.out.println("**********************");
            return 0;
        }
        else{
            System.out.printf("System: ₹%.2f withdrawn successfully\n", amount);
            System.out.println("**********************");
            return amount;
        }
    }
}