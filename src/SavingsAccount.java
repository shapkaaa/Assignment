public class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance); // Вызов конструктора родителя (Наследование)
        this.interestRate = interestRate;
    }

    // Полиморфизм: переопределяем метод специально для сберегательного счета
    @Override
    public void processEndOfMonth() {
        double interest = getBalance() * (interestRate / 100);
        deposit(interest);
        System.out.println("Начислены проценты: " + interest);
    }

    @Override
    public String toString() {
        return super.toString() + " | Ставка: " + interestRate + "%";
    }
}