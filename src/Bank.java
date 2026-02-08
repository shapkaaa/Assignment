import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Bank {
    private List<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer customer) {
        this.customers.add(customer);
    }

    // Метод для получения JSON (то, что тебе нужно по заданию)
    public String toJson() {
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            json.append("{")
                    .append("\"name\":\"").append(c.getName()).append("\",")
                    .append("\"account\":\"").append(c.getAccounts()).append("\",")
                    .append("\"balance\":").append(c.getBalance())
                    .append("}");
            if (i < customers.size() - 1) json.append(",");
        }
        json.append("]");
        return json.toString();
    }

    // Исправленный фильтр (теперь не ругается на getAccounts)
    public List<Customer> getWealthyCustomers(double threshold) {
        return customers.stream()
                .filter(c -> c.getBalance() > threshold)
                .collect(Collectors.toList());
    }

    public void sortCustomersByName() {
        customers.sort(Comparator.comparing(Customer::getName));
    }
}