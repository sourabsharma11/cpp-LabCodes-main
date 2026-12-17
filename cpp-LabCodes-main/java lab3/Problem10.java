import java.util.ArrayList;
import java.util.List;

abstract class Payment {
    String orderId;

    Payment(String orderId) {
        this.orderId = orderId;
    }

    boolean validateAmount(double amount) {
        if (amount <= 0) {
            System.out.println("Order " + orderId + ": Invalid payment amount (" + amount + ")");
            return false;
        }
        return true;
    }

    abstract void processPayment(double amount);

    void processPayment(double amount, String transactionRef) {
        if (validateAmount(amount)) {
            processPayment(amount);
            System.out.println("Transaction Ref: " + transactionRef);
        }
    }
}

class CreditCardPayment extends Payment {
    String cardNumber;

    CreditCardPayment(String orderId, String cardNumber) {
        super(orderId);
        this.cardNumber = cardNumber;
    }

    @Override
    void processPayment(double amount) {
        if (validateAmount(amount)) {
            System.out.println("Order " + orderId + ": Charged " + amount + " to Credit Card ending in " + cardNumber.substring(cardNumber.length() - 4));
        }
    }
}

class UPIPayment extends Payment {
    String upiId;

    UPIPayment(String orderId, String upiId) {
        super(orderId);
        this.upiId = upiId;
    }

    @Override
    void processPayment(double amount) {
        if (validateAmount(amount)) {
            System.out.println("Order " + orderId + ": Transferred " + amount + " via UPI (" + upiId + ")");
        }
    }
}

class NetBankingPayment extends Payment {
    String bankName;

    NetBankingPayment(String orderId, String bankName) {
        super(orderId);
        this.bankName = bankName;
    }

    @Override
    void processPayment(double amount) {
        if (validateAmount(amount)) {
            System.out.println("Order " + orderId + ": Debited " + amount + " via " + bankName + " NetBanking");
        }
    }
}

public class Problem10 {
    public static void main(String[] args) {
        List<Payment> payments = new ArrayList<>();
        payments.add(new CreditCardPayment("ORD-01", "4111222233334444"));
        payments.add(new UPIPayment("ORD-02", "user@okicici"));
        payments.add(new NetBankingPayment("ORD-03", "HDFC Bank"));

        double[] amounts = {1500.0, 450.0, -100.0};

        for (int i = 0; i < payments.size(); i++) {
            Payment p = payments.get(i);
            p.processPayment(amounts[i], "TXN9876" + i);
            System.out.println("-------------------------");
        }
    }
}
