// T — это Generic. Теперь репозиторий может работать с любым типом данных
public interface CustomerRepository<T> {
    void save(T data) throws Exception;

    // Default Method: Дополнительная фича Java 8+
    default void logActivity(T data) {
        System.out.println("[LOG]: Работаем с данными: " + data);
    }
}