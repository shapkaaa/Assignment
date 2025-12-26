public class Main {
    public static void main(String[] args) {

        Bank bank = new Bank("Kaspi Bank");

        Customer c1 = new Customer("Alice");
        Customer c2 = new Customer("Bob");

        SavingsAccount a1 = new SavingsAccount("A001", 1000, 5);
        SavingsAccount a2 = new SavingsAccount("A002", 500, 3);
        SavingsAccount a3 = new SavingsAccount("A003", 1500, 4);

        c1.addAccount(a1);
        c1.addAccount(a2);
        c2.addAccount(a3);

        bank.addCustomer(c1);
        bank.addCustomer(c2);

        System.out.println("=== Все клиенты ===");
        for (Customer c : bank.getCustomers()) {
            System.out.println(c.getName());
        }

        System.out.println("\n=== Фильтр: баланс > 800 ===");
        for (Customer c : bank.filterByBalance(800)) {
            System.out.println(c.getName());
        }

        bank.sortByAccountsCount();

        System.out.println("\n=== Сортировка по количеству счетов ===");
        for (Customer c : bank.getCustomers()) {
            System.out.println(c.getName() + " : " + c.getAccounts().size());
        }

        System.out.println("\n=== Проверка toString ===");
        System.out.println(a1);

        System.out.println("\n=== Проверка equals ===");
        System.out.println(a1.equals(new SavingsAccount("A001", 0, 1)));
    }
}
