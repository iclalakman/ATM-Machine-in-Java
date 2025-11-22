import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        // public Account (id, balance, annualInterestRate)
        // public Account (id, balance)
        Scanner input = new Scanner(System.in);

        Account [] my_accounts = new Account[10];
        for (int i = 0; i < 10; i++){
            my_accounts[i] = new Account(i,50.0);
        }

        while (true) {
            System.out.println("Enter an account id: ");
            int input_id = input.nextInt();

            while (input_id < 0 || input_id > 10) {
                System.out.println("Incorrect id. Please try again.");
                System.out.println("Enter an account id: ");
                input_id = input.nextInt();
            }
            while (true) {
                System.out.println("Main menu: \n" + "1 check balance: \n" + "2 withdraw: \n" + "3 deposit : \n" + "4 exit\n");
                System.out.println("Enter a choice: ");
                int choice = input.nextInt();

                if (choice == 4) {
                    System.out.println("Exiting...\n");
                    break;
                }

                switch (choice) {
                    case 1:
                        System.out.println("The balance is " + my_accounts[input_id].getBalance());
                        break;
                    case 2:
                        System.out.println("Enter an amount to withdraw: ");
                        double with_amount = input.nextDouble();
                        my_accounts[input_id].withdraw(with_amount);
                        break;
                    case 3:
                        System.out.println("Enter an amount to deposit: ");
                        double dep_amount = input.nextDouble();
                        my_accounts[input_id].deposit(dep_amount);
                        break;
                    default:
                        System.out.println("Invalid choice.");
                }
            }
        }
    }
}