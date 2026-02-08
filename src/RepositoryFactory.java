public class RepositoryFactory {
    // Статическая фабрика
    public static CustomerRepository<String> getRepository() {
        // Здесь мы решаем, какую реализацию отдать. Сейчас это БД.
        return new DbCustomerRepository();
    }
}