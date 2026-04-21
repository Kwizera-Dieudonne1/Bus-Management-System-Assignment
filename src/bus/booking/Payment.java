package bus.booking;

public class Payment {

    private String paymentId;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;

    public Payment() {
        paymentId = "PAY000";
        amount = 0.0;
        paymentMethod = "CASH";
        paymentStatus = "PENDING";
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(String paymentId) {
        this.paymentId = paymentId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than 0");
        } else {
            this.amount = amount;
        }
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        if (paymentMethod.equals("CASH") || paymentMethod.equals("CARD") || paymentMethod.equals("MOBILE")) {
            this.paymentMethod = paymentMethod;
        } else {
            System.out.println("Invalid payment method");
        }
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public boolean processPayment() {
        if (amount > 0) {
            paymentStatus = "SUCCESS";
            System.out.println("Payment of $" + amount + " via " + paymentMethod + " was successful!");
            return true;
        } else {
            paymentStatus = "FAILED";
            System.out.println("Payment failed. Amount must be more than $0.");
            return false;
        }
    }
}
