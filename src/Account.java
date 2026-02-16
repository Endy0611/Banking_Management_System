interface Account {
    void deposit(double amount);
    void withdraw(double amount);
    void transfer(double amount,Account account);
    void displayAccountInfo();
    String getAccountType();
    int getAccountNumber();
    double getBalance();
    void setBalance(double balance);
}
