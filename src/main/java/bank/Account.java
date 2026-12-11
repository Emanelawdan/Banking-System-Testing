package bank;

public class Account {
    private double balance;
    private String status; // "Unverified", "Verified", "Suspended", "Closed"

    public Account(double initialBalance, String initialStatus) {
        this.balance = initialBalance;
        this.status = initialStatus;
    }

    public boolean deposit(double amount) {
        if ("Unverified".equals(status) || "Suspended".equals(status) || "Closed".equals(status) || amount <= 0) {
            return false;
        }
        balance += amount;
        return true;
    }

    public boolean withdraw(double amount) {
        if ("Unverified".equals(status) || "Closed".equals(status) || "Suspended".equals(status)) {
            return false;
        }
        if (amount > balance || amount <= 0) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public boolean transfer(Account target, double amount) {
        if (target == null || amount <= 0) {
            return false;
        }
        if (!"Verified".equals(status) ) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        if (!target.deposit(amount)) {
            return false;
        }
        balance -= amount;
        return true;
    }

    public String viewStatement() {
        return "Status: " + status + " | Balance: " + balance;
    }

    public boolean verify() {
        if ("Unverified".equals(status)) {
            status = "Verified";
            return true;
        }
        return false;
    }

    public boolean violation() {
        if ("Unverified".equals(status)) {
            status = "Suspended";
            return true;
        }
        return false;
    }

    public boolean adminAction() {
        if ("Suspended".equals(status)) {
            status = "Closed";
            return true;
        }
        return false;
    }

    public boolean appeal() {
        if ("Suspended".equals(status)) {
            status = "Verified";
            return true;
        }
        if ("Closed".equals(status)) {
            status = "Suspended";
            return true;
        }
        return false;
    }

    public double getBalance() {
        return balance;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
