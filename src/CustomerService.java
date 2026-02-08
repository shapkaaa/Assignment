import java.util.function.Function;

public class CustomerService {
    private final CustomerRepository<String> repository;

    public CustomerService(CustomerRepository<String> repository) {
        this.repository = repository;
    }

    public void createCustomer(String name) throws Exception {
        // Лямбда-выражение: переводит имя в верхний регистр
        Function<String, String> formatName = (n) -> n.trim().toUpperCase();
        String formattedName = formatName.apply(name);

        if (formattedName.isEmpty()) throw new Exception("Name is empty!");

        repository.logActivity(formattedName); // Вызов default метода
        repository.save(formattedName);
    }
}