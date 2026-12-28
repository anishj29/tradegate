package tradegate.engine;
public class UnsafeAccount {
    private final long limitAmount;
    private long usedAmount;

    public UnsafeAccount(long limitAmount, long usedAmount) {
        this.limitAmount = limitAmount;
        this.usedAmount = usedAmount;
    }

    public long getLimitAmount() {
        return limitAmount;
    }
    
    public long getUsedAmount() {
        return usedAmount;
    }

    public boolean wasApproved(long amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        if (usedAmount + amount > limitAmount) {
            return false;
        }

        try{
            Thread.sleep(10);
        } catch (InterruptedException e) {
        }

        usedAmount += amount;
        return true;
    }
}
