class InsufficientFundsException extends Exception {
    private final double shortBy;

    InsufficientFundsException(String message, double shortBy) {
        super(message);
        this.shortBy = shortBy;
    }

    double getShortBy() {
        return shortBy;
    }
}

class InvalidAmountException extends RuntimeException {
    InvalidAmountException(String message) {
        super(message);
    }
}

class Account {
    private double balance;

    Account(double balance) {
        this.balance = balance;
    }

    void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be positive");
        }
        if (amount > balance) {
            throw new InsufficientFundsException("Not enough balance", amount - balance);
        }
        balance -= amount;
        System.out.println("Withdrawn " + amount);
    }

    double getBalance() {
        return balance;
    }
}

public class J0151 {
    public static void main(String[] args) {
        Account acc = new Account(1000);

        try {                                                  // T1 No error will be showed. Aount will be withdraw successfully
            acc.withdraw(300);                         // T1 ok
            System.out.println("T1 ok");
        } catch (InsufficientFundsException e) {
            System.out.println("T1 " + e.getMessage());
        }

        try {                                                  // T2 Not enough balance short by 200
            acc.withdraw(900);
            System.out.println("T2 ok");
        } catch (InsufficientFundsException e) {
            System.out.println("T2 " + e.getMessage() + " " + e.getShortBy());
        }

        try {                                                  // T3 Amount must be positive
            acc.withdraw(-5);
            System.out.println("T3 ok");
        } catch (InsufficientFundsException e) {
            System.out.println("T3 checked");
        } catch (InvalidAmountException e) {
            System.out.println("T3 " + e.getMessage());
        }

        System.out.println("T4 " + acc.getBalance());         // T4 700
    }
}
//PREDICTIONS:
//P2:
//P3: runtime cause when it run then it will be check that line 55
//P4: For withdraw throws exception so it need try/catch to look for any exception
//P5: extends RuntimeException does not need try/catch
//P6: catch(exception e) will execute first so the catch(InsufficientFundsException e) will not be executed so compiler give error.
//P7: checked exceptions : checked during compile time 
//    unchecked exceptions : checked during run time
//
//Output : 
// T1 ok
// T2 Not enough balance 200.0
// T3 Amount must be positive
// T4 700.0