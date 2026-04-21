import java.util.Scanner;

class Account {
    double bal;
    String name;

    void displayBalance() {
        System.out.println("Account holder name is " + name);
        System.out.println("Balance: " + bal);
    }

    Account(String n, double b) {
        name = n;
        bal = b;
    }
}

public class main {
    public static void main(String[] args) {
        Account ob[] = new Account[2];
        Scanner sc = new Scanner(System.in);

        for (int i = 0; i < 2; i++) {
            while (true) {
                System.out.println("Enter name and balance:");

                String line = sc.nextLine();
                String parts[] = line.split(" ");

                if (parts.length < 2) {
                    System.out.println("Invalid input. Try again.");
                    continue;
                }

                String name = "";
                for (int j = 0; j < parts.length - 1; j++) {
                    name += parts[j] + " ";
                }
                name = name.trim();

                try {
                    double balance = Double.parseDouble(parts[parts.length - 1]);

                    if (balance < 0) {
                        System.out.println("Balance cannot be negative.");
                        continue;
                    }

                    ob[i] = new Account(name, balance);
                    break;

                } catch (Exception e) {
                    System.out.println("Invalid balance. Enter a number.");
                }
            }
        }

        System.out.println("The details of account are:");
        for (int i = 0; i < 2; i++) {
            ob[i].displayBalance();
        }
    }
}
