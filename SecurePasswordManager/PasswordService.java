import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;

public class PasswordService {

    ArrayList<Account> accounts = new ArrayList<>();

    // Constructor to load accounts when service starts
    public PasswordService() {
        loadAccounts();
    }

    public void addAccount(Account acc) {

        accounts.add(acc);

        try {
            FileWriter writer = new FileWriter("accounts.txt", true);

            writer.write(acc.website + "," + acc.username + "," + acc.password + "\n");

            writer.close();

        } catch (IOException e) {
            System.out.println("Error saving account.");
        }

        System.out.println("Account added successfully!");
    }

    public void viewAccounts() {

        if(accounts.isEmpty()){
            System.out.println("No accounts stored.");
            return;
        }

        for(Account a : accounts){
            System.out.println("Website: " + a.website);
            System.out.println("Username: " + a.username);
            System.out.println("---------------------");
        }
    }

    // Method to read accounts from file
    private void loadAccounts() {

        try {
            BufferedReader reader = new BufferedReader(new FileReader("accounts.txt"));

            String line;

            while((line = reader.readLine()) != null){

                String[] parts = line.split(",");

                String website = parts[0];
                String username = parts[1];
                String password = parts[2];

                accounts.add(new Account(website, username, password));
            }

            reader.close();

        } catch(IOException e){
            System.out.println("No previous accounts found.");
        }
    }
}