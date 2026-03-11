import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PasswordService service = new PasswordService();

        while (true) {

            System.out.println("\nSecure Password Manager");
            System.out.println("1. Add Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("Enter Website: ");
                String site = sc.next();

                System.out.print("Enter Username: ");
                String user = sc.next();

                System.out.print("Enter Password: ");
                String pass = sc.next();

                /* Password Strength Check */
                String strength = PasswordStrengthChecker.checkStrength(pass);
                System.out.println("Password Strength: " + strength);

                try {
                    pass = EncryptionUtil.encrypt(pass);
                } catch (Exception e) {
                    System.out.println("Encryption failed.");
                }

                Account acc = new Account(site, user, pass);
                service.addAccount(acc);
            }

            else if (choice == 2) {
                service.viewAccounts();
            }

            else if (choice == 3) {
                System.out.println("Exiting program...");
                break;
            }

            else {
                System.out.println("Invalid choice. Try again.");
            }
        }
    }
}