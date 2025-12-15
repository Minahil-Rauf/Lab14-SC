import java.util.concurrent.atomic.AtomicInteger;

class BankAccount {
    private AtomicInteger balance = new AtomicInteger(1000);

    public void deposit(int amount) {
        balance.addAndGet(amount);
        System.out.println("Deposited: " + amount + " | Balance: " + balance.get());
    }

    public void withdraw(int amount) {
        if (balance.get() >= amount) {
            balance.addAndGet(-amount);
            System.out.println("Withdrawn: " + amount + " | Balance: " + balance.get());
        } else {
            System.out.println("Insufficient balance for withdrawal: " + amount);
        }
    }

    public int getBalance() {
        return balance.get();
    }
}

class Client extends Thread {
    private BankAccount account;

    Client(BankAccount account) {
        this.account = account;
    }

    @Override
    public void run() {
        for (int i = 0; i < 5; i++) {
            account.deposit(100);
            account.withdraw(50);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

public class Task4 {
    public static void main(String[] args) throws InterruptedException {
        BankAccount account = new BankAccount();

        Thread c1 = new Client(account);
        Thread c2 = new Client(account);
        Thread c3 = new Client(account);

        c1.start();
        c2.start();
        c3.start();

        c1.join();
        c2.join();
        c3.join();

        System.out.println("Final Account Balance: " + account.getBalance());
    }
}
