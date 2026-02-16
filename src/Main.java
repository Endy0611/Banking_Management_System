import java.util.Scanner;
import java.util.regex.Pattern;

public class Main {
    public static final String RESET = "\033[0m";
    public static final String RED = "\033[0;31m";
    public static final String GREEN = "\033[0;32m";
    public static final String BLUE = "\033[0;34m";
    public static final String CYAN = "\033[0;36m";
    public static final String PURPLE = "\033[0;35m";
    public static Scanner scanner = new Scanner(System.in);
    public static void main (String[] args) {
        String option = "";
        BankingController bankingController = new BankingController(2);

        do{
            bankingController.displayMenu();
            System.out.print("=> Option: ");
            option = scanner.nextLine();
            if(Pattern.matches("^[1-8]+",option)){
                switch (option) {
                   case "1" -> bankingController.displayCreateAccount();
                   case "2" -> bankingController.depositMoney();
                   case "3" -> bankingController.withdrawMoney();
                   case "4" -> bankingController.transferMoney();

                   case "6" -> bankingController.displayAccountInfoMenu();
                }
            } else {
                System.out.println(RED + "Invalid option! Please Choose from 1-8!" + RESET);
                bankingController.pressEnterToContinue();
            }
        }while(!option.equals("8"));
    }
}