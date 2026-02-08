import java.util.Objects;

// 'abstract' запрещает создание экземпляра этого класса напрямую (Абстракция)
public abstract class BankAccount {
    private String accountNumber;
    private double balance;

    public BankAccount(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        setBalance(balance); // Используем сеттер для первичной проверки
    }

    public String getAccountNumber() { return accountNumber; }

    public double getBalance() { return balance; }

    // Инкапсуляция: проверяем данные перед сохранением
    public void setBalance(double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Баланс не может быть отрицательным.");
        }
        this.balance = balance;
    }
    public void withdraw(double amount) throws InsufficientFundsException, InvalidInputException { if (amount <= 0) { throw new InvalidInputException("Сумма должна быть больше нуля!"); } if (amount > balance) { throw new InsufficientFundsException("Недостаточно денег! Баланс: " + balance); } this.balance -= amount; System.out.println("Снято: " + amount); }
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма пополнения должна быть положительной.");
        }
        this.balance += amount;
    }

    // Абстрактный метод: каждый тип счета будет реализовать его по-своему
    public abstract void processEndOfMonth();

    @Override
    public String toString() {
        return "Счет: " + accountNumber + " | Баланс: " + balance;
    }

    // equals и hashCode из 1-го задания остаются здесь
}