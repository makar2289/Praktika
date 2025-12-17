public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тестирование класса BankAccount ===\n");

        // 1. Создаем счета с помощью конструктора с одним параметром
        System.out.println("1. Создание счетов:");
        BankAccount account1 = new BankAccount("Новокшонов Макар");
        BankAccount account2 = new BankAccount("Игорь Синицин");

        account1.displayAccountInfo();
        account2.displayAccountInfo();

        // 2. Тестируем метод ()
        System.out.println("2. Тестирование пополнения счета:");
        boolean depositResult1 = account1.deposit(1000);
        System.out.println("Результат пополнения: " + depositResult1);
        account1.displayAccountInfo();

        // Попытка пополнить на отрицательную сумму
        boolean depositResult2 = account1.deposit(-100);
        System.out.println("Результат пополнения отрицательной суммы: " + depositResult2);

        // 3. Тестируем метод withdraw()
        System.out.println("\n3. Тестирование снятия средств:");
        boolean withdrawResult1 = account1.withdraw(300);
        System.out.println("Результат снятия 300: " + withdrawResult1);
        account1.displayAccountInfo();

        // Попытка снять больше, чем есть на счете
        boolean withdrawResult2 = account1.withdraw(800);
        System.out.println("Результат снятия 800 (больше баланса): " + withdrawResult2);

        // Попытка снять отрицательную сумму
        boolean withdrawResult3 = account1.withdraw(-50);
        System.out.println("Результат снятия отрицательной суммы: " + withdrawResult3);

        // 4. Тестируем метод transfer()
        System.out.println("\n4. Тестирование перевода средств:");

        // Пополняем счет для тестирования перевода
        account2.deposit(500);

        System.out.println("Баланс до перевода:");
        System.out.println("Счет 1: " + account1.getBalance());
        System.out.println("Счет 2: " + account2.getBalance());

        // Перевод денег со счета 1 на счет 2
        boolean transferResult1 = account1.transfer(account2, 200);
        System.out.println("Результат перевода 200: " + transferResult1);

        System.out.println("Баланс после перевода:");
        System.out.println("Счет 1: " + account1.getBalance());
        System.out.println("Счет 2: " + account2.getBalance());

        // Попытка перевода больше, чем есть на счете
        boolean transferResult2 = account1.transfer(account2, 1000);
        System.out.println("Результат перевода 1000 (больше баланса): " + transferResult2);

        // Попытка перевода на заблокированный счет
        System.out.println("\n5. Тестирование перевода на заблокированный счет:");
        account2.blockAccount();
        boolean transferResult3 = account1.transfer(account2, 100);
        System.out.println("Результат перевода на заблокированный счет: " + transferResult3);

        // 6. Тестирование перевода с заблокированного счета
        System.out.println("\n6. Тестирование перевода с заблокированного счета:");
        account2.unblockAccount();
        account1.blockAccount();
        boolean transferResult4 = account1.transfer(account2, 100);
        System.out.println("Результат перевода с заблокированного счета: " + transferResult4);
        account1.unblockAccount();

        // 7. Тестирование перевода самому себе
        System.out.println("\n7. Тестирование перевода самому себе:");
        boolean transferResult5 = account1.transfer(account1, 100);
        System.out.println("Результат перевода самому себе: " + transferResult5);

        // 8. Итоговая информация о счетах
        System.out.println("\n8. Итоговая информация о счетах:");
        account1.displayAccountInfo();
        account2.displayAccountInfo();

        // 9. Использование toString()
        System.out.println("\n9. Использование метода toString():");
        System.out.println(account1);
        System.out.println(account2);
    }
}