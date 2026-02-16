import java.time.format.DateTimeFormatter;

public class CheckingAccount implements Account{
    public static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static final String RESET = "\033[0m";
    public static final String RED = "\033[0;31m";
    public static final String GREEN = "\033[0;32m";
    public static final String BLUE = "\033[0;34m";
    public static final String CYAN = "\033[0;36m";
    public static final String PURPLE = "\033[0;35m";

    private int accountNumber;
    private String userName;
    private String dateOfBirth;
    private String gender;
    private String phoneNumber;
    public double balance;


    public CheckingAccount(int accountNumber, String userName, String dateOfBirth, String gender, String phoneNumber, double balance) {
        this.accountNumber = accountNumber;
        this.userName = userName;
        this.dateOfBirth = dateOfBirth;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.balance = balance;
    }
    public static String formatAccountNumber(int accountNumber) {
        String numStr = String.valueOf(accountNumber);
        return numStr.substring(0, 3) + " " + numStr.substring(3, 6) + " " + numStr.substring(6, 9);
    }
    @Override
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        } else {
            System.out.println(RED + "You don't have money!" + RESET);
        }
    }

    @Override
    public String getAccountType() {
        return "Checking";
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println(RED + "[!] Invalid amount!" + RESET);
        } else if (amount > balance) {
            System.out.println(RED + "[!] Cannot withdraw! Your balance is lower than amount." + RESET);
        } else {
            balance -= amount;
        }
    }

    @Override
    public void transfer(double amount, Account account) {
        if (amount <= 0) {
            System.out.println(RED + "[!] Invalid amount!" + RESET);
        } else if (amount > balance) {
            System.out.println(RED + "[!] Insufficient balance!" + RESET);
        } else {
            balance -= amount;
            account.setBalance(account.getBalance() + amount);
        }
    }

    @Override
    public void displayAccountInfo() {
        System.out.println(BLUE + "-".repeat(52));
        System.out.println("|" + " ".repeat(10) + "Checking Account's Information" + " ".repeat(10) + "|" );
        System.out.println("-".repeat(52) + RESET);
        System.out.println("Account Type: Checking Account");
        System.out.println("Account Number: " + formatAccountNumber((getAccountNumber())));
        System.out.println("User Name: " + getUserName());
        System.out.println("Data Of Birth: " + getDateOfBirth());
        System.out.println("Gender: " + getGender());
        System.out.println("Phone Number: " + getPhoneNumber());
        System.out.println("Balance: $" + getBalance());
        System.out.println(BLUE + "-".repeat(43) + RESET);


    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
