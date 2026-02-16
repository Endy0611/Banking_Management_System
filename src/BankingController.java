import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.Scanner;
import java.util.regex.Pattern;

public class BankingController {
    public static DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    public static final String RESET = "\033[0m";
    public static final String RED = "\033[0;31m";
    public static final String GREEN = "\033[0;32m";
    public static final String BLUE = "\033[0;34m";
    public static final String CYAN = "\033[0;36m";
    public static final String PURPLE = "\033[0;35m";
    public static Scanner scanner = new Scanner(System.in);
    String option;

    private Account[] accounts;
    private int accountCount;
    private Random random;
    public BankingController(int maxAccounts) {
        accounts = new Account[maxAccounts];
        accountCount = 0;
        random = new Random();
    }

    private int generateAccountNumber() {
        int accountNumber;
        boolean isUnique;

        do {
            accountNumber = 100000000 + random.nextInt(900000000);
            isUnique = true;

            for (int i = 0; i < accountCount; i++) {
                if (accounts[i].getAccountNumber() == accountNumber) {
                    isUnique = false;
                    break;
                }
            }
        } while (!isUnique);

        return accountNumber;
    }

    public void pressEnterToContinue() {
        System.out.println(CYAN + "[+]Press enter to continue..." + RESET);
        scanner.nextLine();
    }

    public void displayMenu() {
        System.out.println(BLUE + "-".repeat(43));
        System.out.println("|" + " ".repeat(10) + "Online Banking System" + " ".repeat(10) + "|" );
        System.out.println("-".repeat(43) + RESET);
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. Transfer Money");
        System.out.println("5. Transaction History");
        System.out.println("6. Display Account Info");
        System.out.println("7. Delete Account");
        System.out.println("8. Exit");
        System.out.println(BLUE + "-".repeat(43) + RESET);
    }

    public void accountCreateInfo(String accountType){
        if (accountCount > 2) {
            System.out.println("You can not add more account!");
        }
        System.out.println(BLUE  + "-".repeat(43));
        System.out.println("|" + " ".repeat(10) + "Input Account Information" + " ".repeat(6) + "|" );
        System.out.println("-".repeat(43) + RESET);
        boolean validUserName = false;
        String userName = "";
        while (!validUserName) {
            System.out.print("[+] Enter your Username: ");
            String userNameInput = scanner.nextLine();
            if (Pattern.matches("^[a-zA-Z\\s]+$", userNameInput)){
                userName = userNameInput;
                validUserName = true;
            } else {
                System.out.println(RED + "[!] Invalid Input!" + RESET);
            }
        }

        String dateOfBirth = "";
        boolean validBirthday = false;

        while (!validBirthday) {
            System.out.print("[+] Enter your Date of Birth (DD-MM-YYYY): ");
            dateOfBirth = scanner.nextLine().trim();

            if (!Pattern.matches("^\\d{2}-\\d{2}-\\d{4}$", dateOfBirth)) {
                System.out.println(RED + "[!] Invalid format! Use DD-MM-YYYY" + RESET);
                continue;
            }

            String[] parts = dateOfBirth.split("-");
            int day   = Integer.parseInt(parts[0]);
            int month = Integer.parseInt(parts[1]);
            int year  = Integer.parseInt(parts[2]);

            LocalDate currentDate = LocalDate.now();

            if (year < 1900 || year > currentDate.getYear() ||
                    month < 1 || month > 12 || day < 1 || day > 31) {
                System.out.println(RED + "[!] Invalid date!" + RESET);
                continue;
            }

            int maxDay = 31;
            if (month == 4 || month == 6 || month == 9 || month == 11) {
                maxDay = 30;
            } else if (month == 2) {
                maxDay = ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) ? 29 : 28;
            }

            if (day > maxDay) {
                System.out.println(RED + "[!] Invalid date!" + RESET);
                continue;
            }

            int age = currentDate.getYear() - year;
            if (month > currentDate.getMonthValue() ||
                    (month == currentDate.getMonthValue() && day > currentDate.getDayOfMonth())) {
                age--;
            }

            if (age < 18) {
                System.out.println(RED + "[!] You must be at least 18 years old!" + RESET);
            } else if (age > 60) {
                System.out.println(RED + "[!] Age must not be more than 60 years old!" + RESET);
            } else {
                validBirthday = true;
            }
        }


        String gender = "";
        boolean validGender = false;
        while (!validGender) {
            System.out.print("[+] Choose Gender (1. Male/ 2. Female): ");
            String genderInput = scanner.nextLine().toLowerCase();
            if(genderInput.equals("1")){
                gender = "Male";
                validGender = true;
            }
            else if(genderInput.equals("2")){
                gender = "Female";
                validGender = true;
            } else {
                System.out.println(RED + "[!] Invalid choice! please input 1-2" + RESET);
            }
        }

        String phoneNumber = "";
        boolean validPhoneNumber = false;
        while (!validPhoneNumber) {
            System.out.print("[+] Enter Phone Number: ");
            String phoneNumberInput = scanner.nextLine();
            if (Pattern.matches("^0[0-9]{8}$", phoneNumberInput)) {
                phoneNumber = phoneNumberInput;
                validPhoneNumber = true;
            } else {
                System.out.println(RED + "Invalid Phone Number!" + RESET);
            }
        }

        int accountNumber = generateAccountNumber();

        if (accountType.equals("Checking")) {
            CheckingAccount newAccount = new CheckingAccount(accountNumber, userName, dateOfBirth, gender, phoneNumber, 0.0);
            accounts[accountCount] = newAccount;
            accountCount++;
            System.out.println(GREEN + "Checking Account created successfully!" + RESET);
        } else if (accountType.equals("Saving")) {
            SavingAccount newAccount = new SavingAccount(accountNumber, userName, dateOfBirth, gender, phoneNumber, 0.0, 0.05);
            accounts[accountCount] = newAccount;
            accountCount++;
            System.out.println(GREEN + "Saving Account created successfully!" + RESET);
        }
        pressEnterToContinue();
    }

    public void displayAccountInfoMenu() {
        System.out.println(BLUE + "-".repeat(46));
        System.out.println("|" + " ".repeat(8) + "Display Account Information" + " ".repeat(10) + "|");
        System.out.println("-".repeat(46) + RESET);

        if (accountCount == 0) {
            System.out.println(RED + "[!] No accounts exist in the system!" + RESET);
        } else {
            for (int i = 0; i < accountCount; i++) {
                accounts[i].displayAccountInfo();
                System.out.println();
            }
        }

        pressEnterToContinue();
    }

    public void depositMoney() {
        System.out.println(BLUE + "-".repeat(43));
        System.out.println("|" + " ".repeat(10) + "Deposit Account  " + " ".repeat(14) + "|" );
        System.out.println("-".repeat(43) + RESET);

        if (accountCount == 0) {
            System.out.println(RED + "[!] You don't have account. Please create account first!" + RESET);
        }

        System.out.println("1. Checking Account");
        System.out.println("2. Saving Account");
        System.out.println("3. Back");
        System.out.println(BLUE + "-".repeat(52) + RESET);
        System.out.println("=> Option: ");
        String option = scanner.nextLine();

        switch (option) {
            case "1":
                Account checkingAccount = null;
                for (int i = 0; i < accountCount; i++) {
                    if (accounts[i].getAccountType().equals("Checking")) {
                        checkingAccount = accounts[i];
                        break;
                    }
                }
                if (checkingAccount != null) {
                    System.out.println(BLUE + "-".repeat(43));
                    System.out.println("|" + " ".repeat(10) + "Deposit Checking Account  " + " ".repeat(14) + "|" );
                    System.out.println("-".repeat(43) + RESET);
                    System.out.print("[+] Input Deposit Amount: $");
                    String checkingAmount = scanner.nextLine();
                    System.out.print("[+] Input Remark: ");
                    String remark = scanner.nextLine();
                    if (Pattern.matches("^[0-9]+(\\.[0-9]{1,2})?$", checkingAmount)) {
                        double amount = Double.parseDouble(checkingAmount);
                        checkingAccount.deposit(Double.parseDouble(checkingAmount));
                        System.out.println(CYAN + "Deposit Balance: $" + String.format("%.2f", amount) + RESET);
                        System.out.println(GREEN + "New Balance: $" + String.format("%.2f", checkingAccount.getBalance()) + RESET);
                        System.out.println(PURPLE + "Remark: " + remark + RESET);
                    } else {
                        System.out.println(RED + "[!] Invalid Deposit Amount!" + RESET);
                    }
                }
                pressEnterToContinue();
                break;
            case "2":
                Account savingAccount = null;
                for (int i = 0; i < accountCount; i++) {
                    if (accounts[i].getAccountType().equals("Saving")) {
                        savingAccount = accounts[i];
                        break;
                    }
                }
                if (savingAccount != null) {
                    System.out.println(BLUE + "-".repeat(43));
                    System.out.println("|" + " ".repeat(10) + "Deposit Saving Account  " + " ".repeat(14) + "|" );
                    System.out.println("-".repeat(43) + RESET);
                    System.out.print("[+] Input Deposit Amount: $");
                    String savingAmount = scanner.nextLine();
                    System.out.print("[+] Input Remark: ");
                    String remark = scanner.nextLine();
                    if (Pattern.matches("^[0-9]+(\\.[0-9]{1,2})?$", savingAmount)) {
                        double amount = Double.parseDouble(savingAmount);
                        savingAccount.deposit(Double.parseDouble(savingAmount));
                        System.out.println(CYAN + "Deposit Balance: $" + String.format("%.2f", amount) + RESET);
                        System.out.println(GREEN + "New Balance: $" + String.format("%.2f", savingAccount.getBalance()) + RESET);
                        System.out.println(PURPLE + "Remark: " + remark + RESET);
                    } else {
                        System.out.println(RED + "[!] Invalid Deposit Amount!" + RESET);
                    }
                }
                pressEnterToContinue();
                break;
            case "3":
                System.out.println(" ");
                break;
        }
    }

    public void withdrawMoney() {
        System.out.println(BLUE + "-".repeat(43));
        System.out.println("|" + " ".repeat(10) + "Withdraw Account  " + " ".repeat(14) + "|" );
        System.out.println("-".repeat(43) + RESET);
        if (accountCount == 0) {
            System.out.println(RED + "[!] You don't have account. Please create account first!" + RESET);
        }
        System.out.println("1. Checking Account");
        System.out.println("2. Saving Account");
        System.out.println("3. Back");
        System.out.println(BLUE + "-".repeat(43) + RESET);
        System.out.print("=> Option: ");
        String option = scanner.nextLine();
        switch (option) {
            case "1" :
                Account checkingAccount = null;
                for (int i = 0; i < accountCount; i++) {
                    if (accounts[i].getAccountType().equals("Checking")) {
                        checkingAccount = accounts[i];
                        break;
                    }
                }
                if (checkingAccount != null) {
                    System.out.println(BLUE + "-".repeat(43));
                    System.out.println("|" + " ".repeat(10) + "Withdraw Checking Account  " + " ".repeat(14) + "|" );
                    System.out.println("-".repeat(43) + RESET);
                    System.out.println("[+] Input Withdraw Amount: $");
                    String withdrawAmount = scanner.nextLine();
                    System.out.println("[+] Input Remark: ");
                    String remark = scanner.nextLine();
                    if (Pattern.matches("^[0-9]+(\\.[0-9]{1,2})?$", withdrawAmount)) {
                        double amount = Double.parseDouble(withdrawAmount);
                        checkingAccount.withdraw(Double.parseDouble(withdrawAmount));
                        System.out.println(CYAN + "[+] Withdraw Balance: $" + String.format("%.2f", amount)+ RESET);
                        System.out.println(GREEN + "[+] Balance Now: " + String.format("%.2f", checkingAccount.getBalance()) + RESET);
                        System.out.println(PURPLE + "Remark: " + remark + RESET);
                    } else {
                        System.out.println(RED + "[!] Invalid Withdraw Amount!" + RESET);
                    }
                }
                pressEnterToContinue();
                break;
            case "2" :
                Account savingAccount = null;
                for(int i = 0; i < accountCount; i++){
                    if (accounts[i].getAccountType().equals("Saving")){
                        savingAccount = accounts[i];
                        break;
                    }
                }
                if (savingAccount != null) {
                    System.out.println(BLUE + "-".repeat(43));
                    System.out.println("|" + " ".repeat(10) + "Withdraw Saving Account  " + " ".repeat(14) + "|" );
                    System.out.println("-".repeat(43) + RESET);
                    System.out.println("[+] Input Withdraw Amount: $");
                    String withdrawAmount = scanner.nextLine();
                    System.out.println("[+] Input Remark: ");
                    String remark = scanner.nextLine();
                    if (Pattern.matches("^[0-9]+(\\.[0-9]{1,2})?$", withdrawAmount)) {
                        double amount = Double.parseDouble(withdrawAmount);
                        savingAccount.withdraw(Double.parseDouble(withdrawAmount));
                        System.out.println(CYAN + "[+] Withdraw Balance: $" + String.format("%.2f", amount)+ RESET);
                        System.out.println(GREEN + "[+] Balance Now: " + String.format("%.2f", savingAccount.getBalance()) + RESET);
                        System.out.println(PURPLE + "Remark: " + remark + RESET);
                    } else {
                        System.out.println(RED + "[!] Invalid Withdraw Amount!" + RESET);
                    }
                }
        }
    }

    public void transferMoney() {
        System.out.println(BLUE + "-".repeat(43));
        System.out.println("|" + " ".repeat(10) + "Transfer Account  " + " ".repeat(14) + "|" );
        System.out.println("-".repeat(43) + RESET);

        if (accountCount < 2) {
            System.out.println(RED + "[!] You need both Checking and Saving accounts to transfer!" + RESET);
            pressEnterToContinue();
            return;
        }

        Account checkingAccount = null;
        Account savingAccount = null;

        for (int i = 0; i < accountCount; i++) {
            if (accounts[i].getAccountType().equals("Checking")) {
                checkingAccount = accounts[i];
            } else if (accounts[i].getAccountType().equals("Saving")) {
                savingAccount = accounts[i];
            }
        }

        if (checkingAccount == null || savingAccount == null) {
            System.out.println(RED + "[!] You need both Checking and Saving accounts to transfer!" + RESET);
            pressEnterToContinue();
            return;
        }
        System.out.println("1. Checking Account -> Saving Account");
        System.out.println("2. Saving Account -> Checking Account");
        System.out.println("3. Back");
        System.out.println(BLUE + "-".repeat(43) + RESET);
        System.out.println("=> Option: ");
        String option = scanner.nextLine();
        switch (option) {
            case "1":
                System.out.println(BLUE + "-".repeat(43));
                System.out.println("|" + " ".repeat(7) + "Transfer From Checking Account → Saving Account" + " ".repeat(7) + "|");
                System.out.println("-".repeat(43) + RESET);
                System.out.print("[+] Input Amount for transfer: $");
                String amountInput = scanner.nextLine();
                if (Pattern.matches("^[0-9]+(\\.[0-9]{1,2})?$", amountInput)) {
                    double amount = Double.parseDouble(amountInput);
                    checkingAccount.transfer(amount, savingAccount);
                    if (amount > checkingAccount.getBalance()) {
                        System.out.println(RED + "[!] Cannot Transfer!" + RESET);
                    } else {
                        checkingAccount.setBalance(checkingAccount.getBalance());
                        System.out.println(PURPLE + "-".repeat(43));
                        System.out.println(checkingAccount.getBalance() + " ");
                        System.out.println(PURPLE + "-".repeat(43));

                    }
                }
                break;
            case "2":
                System.out.println(BLUE + "-".repeat(43));
                System.out.println("|" + " ".repeat(7) + "Transfer From Saving Account → Checking Account" + " ".repeat(7) + "|");
                System.out.println("-".repeat(43) + RESET);
                System.out.print("[+] Input Amount for transfer: $");
                String amountinput = scanner.nextLine();
                if (Pattern.matches("^[0-9]+(\\.[0-9]{1,2})?$", amountinput)) {
                    double amount = Double.parseDouble(amountinput);
                    savingAccount.transfer(amount, checkingAccount);
                    if (amount > savingAccount.getBalance()) {
                        System.out.println(RED + "[!] Cannot Transfer!" + RESET);
                    } else {
                        savingAccount.setBalance(savingAccount.getBalance());
                        System.out.println(PURPLE + "-".repeat(43));
                        System.out.println(savingAccount.getBalance() + " ");
                        System.out.println(PURPLE + "-".repeat(43));

                    }
                }
                break;
        }

    }

//    public void deleteAccount() {
//        if (accountCount == 0) {
//            System.out.println(RED + "[!] You don't have account yet!" + RESET);
//            pressEnterToContinue();
//            return;
//        }
//        System.out.println(BLUE + "-".repeat(43));
//        System.out.println("|" + " ".repeat(10) + "Delete Account  " + " ".repeat(14) + "|" );
//        System.out.println("-".repeat(43) + RESET);
//        System.out.println("1. Checking Account");
//        System.out.println("2. Saving Account");
//        System.out.println("3. Back");
//        System.out.println(BLUE + "-".repeat(43) + RESET);
//        System.out.println("=> Option: ");
//        String option = scanner.nextLine();
//
//        switch (option) {
//            case "1" :
//                for (int i = 1; i < accountCount; i++) {
//                    accounts[i].displayAccountInfo();
//                    System.out.println();
//                }
//                break;
//            case "2" :
//        }
//    }

    public void displayCreateAccount() {
        System.out.println(BLUE +"-".repeat(43));
        System.out.println("|" + " ".repeat(10) + "Create Account Bank" + " ".repeat(12) + "|" );
        System.out.println("-".repeat(43) + RESET);
        System.out.println("1. Checking Account");
        System.out.println("2. Saving Account");
        System.out.println("3. Exit");
        System.out.print("=> Option: ");
        option = scanner.nextLine();

        switch (option) {
            case "1" -> accountCreateInfo("Checking");
            case "2" -> accountCreateInfo("Saving");
            default -> System.out.println(RED + "Invalid Input!" + RESET);
        }
    }

}