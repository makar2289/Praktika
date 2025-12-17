import java.time.LocalDateTime;

public class BankAccount {
    // Поля класса
    private String ownerName;      // имя владельца
    private int balance;           // баланс
    private LocalDateTime openingDate; // дата открытия
    private boolean isBlocked;     // флажок заблокирован ли счет

    /**
     * Конструктор, который принимает только один параметр - имя владельца.
     * Остальные поля инициализируются начальными значениями.
     */
    public BankAccount(String ownerName) {
        this.ownerName = ownerName;
        this.balance = 0;  // начальный баланс 0
        this.openingDate = LocalDateTime.now();  // текущая дата и время
        this.isBlocked = false;  // счет не заблокирован по умолчанию
    }

    // Геттеры и сеттеры для всех полей
    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public int getBalance() {
        return balance;
    }

    // Убрали сеттер для баланса, так как изменения должны происходить только через методы
    // public void setBalance(int balance) {
    //     this.balance = balance;
    // }

    public LocalDateTime getOpeningDate() {
        return openingDate;
    }

    public void setOpeningDate(LocalDateTime openingDate) {
        this.openingDate = openingDate;
    }

    public boolean isBlocked() {
        return isBlocked;
    }

    public void setBlocked(boolean blocked) {
        isBlocked = blocked;
    }

    /**
     * Метод для пополнения счета.
     * @param amount сумма для пополнения
     * @return true если операция успешна, false если нет
     */
    public boolean deposit(int amount) {
        // Проверяем, что счет не заблокирован и сумма положительная
        if (isBlocked) {
            System.out.println("Ошибка: счет заблокирован!");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Ошибка: сумма для пополнения должна быть положительной!");
            return false;
        }

        balance += amount;
        System.out.println("Счет успешно пополнен на " + amount + ". Новый баланс: " + balance);
        return true;
    }

    /**
     * Метод для снятия денег.
     * @param amount сумма для снятия
     * @return true если операция успешна, false если нет
     */
    public boolean withdraw(int amount) {
        // Проверяем, что счет не заблокирован и сумма положительная
        if (isBlocked) {
            System.out.println("Ошибка: счет заблокирован!");
            return false;
        }

        if (amount <= 0) {
            System.out.println("Ошибка: сумма для снятия должна быть положительной!");
            return false;
        }

        // Проверяем, достаточно ли средств на счете
        if (amount > balance) {
            System.out.println("Ошибка: недостаточно средств на счете! Баланс: " + balance + ", запрошено: " + amount);
            return false;
        }

        balance -= amount;
        System.out.println("Со счета снято " + amount + ". Новый баланс: " + balance);
        return true;
    }

    /**
     * Метод для перевода денег на другой счет.
     * @param otherAccount счет получателя
     * @param amount сумма перевода
     * @return true если операция успешна, false если нет
     */
    public boolean transfer(BankAccount otherAccount, int amount) {
        // Проверяем, что счет не заблокирован
        if (isBlocked) {
            System.out.println("Ошибка: ваш счет заблокирован!");
            return false;
        }

        // Проверяем, что счет получателя не заблокирован
        if (otherAccount.isBlocked()) {
            System.out.println("Ошибка: счет получателя заблокирован!");
            return false;
        }

        // Проверяем, что сумма положительная
        if (amount <= 0) {
            System.out.println("Ошибка: сумма перевода должна быть положительной!");
            return false;
        }

        // Проверяем, достаточно ли средств на счете
        if (amount > balance) {
            System.out.println("Ошибка: недостаточно средств для перевода! Баланс: " + balance + ", сумма перевода: " + amount);
            return false;
        }

        // Проверяем, что это не перевод самому себе
        if (this == otherAccount) {
            System.out.println("Ошибка: нельзя перевести деньги на тот же счет!");
            return false;
        }

        // Выполняем перевод: снимаем с текущего счета и пополняем другой
        if (this.withdraw(amount)) {
            // Если снятие прошло успешно, пополняем другой счет
            boolean depositSuccess = otherAccount.deposit(amount);
            if (depositSuccess) {
                System.out.println("Перевод успешно выполнен! Перевод: " + amount +
                        " на счет " + otherAccount.getOwnerName());
                return true;
            } else {
                // Если пополнение не удалось, возвращаем деньги
                this.deposit(amount);
                System.out.println("Ошибка при пополнении счета получателя. Операция отменена.");
                return false;
            }
        }

        return false;
    }

    /**
     * Метод для блокировки счета.
     */
    public void blockAccount() {
        isBlocked = true;
        System.out.println("Счет " + ownerName + " заблокирован.");
    }

    /**
     * Метод для разблокировки счета.
     */
    public void unblockAccount() {
        isBlocked = false;
        System.out.println("Счет " + ownerName + " разблокирован.");
    }

    /**
     * Метод для получения информации о счете.
     */
    public void displayAccountInfo() {
        System.out.println("\n=== Информация о счете ===");
        System.out.println("Владелец: " + ownerName);
        System.out.println("Баланс: " + balance);
        System.out.println("Дата открытия: " + openingDate);
        System.out.println("Статус: " + (isBlocked ? "Заблокирован" : "Активен"));
        System.out.println("==========================\n");
    }

    /**
     * Переопределение метода toString() для удобного вывода информации.
     */
    @Override
    public String toString() {
        return "BankAccount{" +
                "ownerName='" + ownerName + '\'' +
                ", balance=" + balance +
                ", openingDate=" + openingDate +
                ", isBlocked=" + isBlocked +
                '}';
    }
}