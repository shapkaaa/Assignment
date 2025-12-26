mport java.util.ArrayList;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Bank {
    private String name;
    private List<Customer> customers = new ArrayList<>();

    public Bank(String name) {
        this.name = name;
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public List<Customer> filterByBalance(double minBalance) {
        List<Customer> result = new ArrayList<>();

        for (Customer c : customers) {
            for (BankAccount acc : c.getAccounts()) {
                if (acc.getBalance() > minBalance) {
                    result.add(c);
                    break;
                }
            }
        }
        return result;
    }

    public void sortByAccountsCount() {
        customers.sort(Comparator.comparingInt(c -> c.getAccounts().size()));
    }
}
