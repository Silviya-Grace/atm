import java.util.Scanner;
public class atm {
    Scanner sc = new Scanner(System.in);
    String[] users = {"user1", "user2", "user3"};
    int[] pins = {1111, 2222, 3333};
    int[] balance = {5000, 3000, 10000};
    int currentUser = -1;
    public void login() {
        System.out.print("Enter Username: ");
        String uname = sc.nextLine();
        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < users.length; i++) {
            if (users[i].equals(uname) && pins[i] == pin) {
                currentUser = i;
                System.out.println("---Login Successful----");
                menu();
                return;
            }
        }
        System.out.println("---Invalid Username or PIN--");
    }

    public void menu() {
        while (true) {
            System.out.println("----- ATM MENU -----");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Amount");
            System.out.println("3. Withdraw Amount");
            System.out.println("4. Logout");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    checkBalance();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    logout();
                    return;
                default:
                    System.out.println("----Invalid choice---");
            }
        }
    }

    public void checkBalance() {
        System.out.println("Current Balance: ₹" + balance[currentUser]);
    }

    public void deposit() {
        System.out.print("Enter amount to deposit: ");
        int amt = sc.nextInt();
        sc.nextLine();

        if (amt > 0) {
            balance[currentUser] += amt;
            System.out.println("Amount Deposited Successfully");
            checkBalance();
        } else {
            System.out.println("Invalid amount");
        }
    }
    public void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        int amt = sc.nextInt();
        sc.nextLine();

        if (amt > 0 && amt <= balance[currentUser]) {
            balance[currentUser] -= amt;
            System.out.println("--Please collect your cash--");
            checkBalance();
        } else {
            System.out.println("---Insufficient balance--");
        }
    }
    public void logout() {
        System.out.println("--Logged out successfully--");
        currentUser = -1;
    }
    public static void main(String[] args) {
        atm a = new atm();
        a.login();
    }
}
