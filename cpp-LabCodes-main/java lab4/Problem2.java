interface Payment {
    void makePayment(double amount);
    void generateReceipt();
}

class CreditCardPayment implements Payment {
    double lastAmount;

    @Override
    public void makePayment(double amount) {
        this.lastAmount = amount;
        System.out.println("Processing Credit Card payment of " + amount);
    }

    @Override
    public void generateReceipt() {
        System.out.println("Credit Card Receipt: Paid " + lastAmount + " via Card.");
    }
}

class UPIPayment implements Payment {
    double lastAmount;

    @Override
    public void makePayment(double amount) {
        this.lastAmount = amount;
        System.out.println("Processing UPI transfer of " + amount);
    }

    @Override
    public void generateReceipt() {
        System.out.println("UPI Receipt: Transferred " + lastAmount + " via UPI ID.");
    }
}

class CashPayment implements Payment {
    double lastAmount;

    @Override
    public void makePayment(double amount) {
        this.lastAmount = amount;
        System.out.println("Accepting Cash payment of " + amount);
    }

    @Override
    public void generateReceipt() {
        System.out.println("Cash Receipt: Received " + lastAmount + " in cash.");
    }
}

public class Problem2 {
    public static void main(String[] args) {
        Payment p;

        p = new CreditCardPayment();
        p.makePayment(2500.0);
        p.generateReceipt();

        p = new UPIPayment();
        p.makePayment(850.0);
        p.generateReceipt();

        p = new CashPayment();
        p.makePayment(400.0);
        p.generateReceipt();
    }
}
