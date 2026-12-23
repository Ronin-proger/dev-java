package bank;

public class CreditAccount extends Account {

    public CreditAccount(int balance) {
        super(balance);
    }

    public void pay(int amount) {
        if (amount <= ZERO) {
            System.out.println("Сумма платежа должна быть больше 0");
            return;
        }
        balance -= amount;
        System.out.println("Оплата с кредитного счета: " + amount
                + ", баланс: " + balance);
    }

    public void transfer(Account account, int amount) {
        if (amount <= ZERO) {
            System.out.println("Сумма перевода должна быть больше 0");
            return;
        }
//        balance -= amount;
//        account.addMoney(amount);
        int before = balance;
        balance -= amount;
        int receiverBefore = account.getBalance();
        account.addMoney(amount);
        if (account.getBalance() == receiverBefore) {
            balance = before;
            System.out.println("Перевод с кредитного счета не выполнен");
            return;
        }
        System.out.println("Перевод с кредитного счета: " + amount
                + ", баланс: " + balance);
    }

    public void addMoney(int amount) {
        if (amount <= ZERO) {
            System.out.println("Сумма пополнения должна быть больше 0");
            return;
        }
        if (balance + amount > ZERO) {
            System.out.println("Кредитный счет не может уходить в плюс");
            return;
        }
        balance += amount;
        System.out.println("Кредитный счет пополнен на " + amount
                + ", баланс: " + balance);
    }
}
