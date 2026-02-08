public class Customer {
    private String name;
    private String accountNumber;
    private double balance;

    // Геттеры (нужны для JSON и вывода)
    public String getName() { return name; }
    public String getAccounts() { return accountNumber; }
    public double getBalance() { return balance; }

    // Тот самый Builder
    public static class Builder {
        private String name;
        private String accountNumber;
        private double balance;

        public Builder name(String name) { // Метод называется name
            this.name = name;
            return this;
        }

        public Builder accountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
            return this;
        }

        public Builder balance(double balance) {
            this.balance = balance;
            return this;
        }

        public Customer build() {
            Customer customer = new Customer();
            customer.name = this.name;
            customer.accountNumber = this.accountNumber;
            customer.balance = this.balance;
            return customer;
        }
    }
}