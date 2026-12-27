public class WalletTest {
    private static class MoMoWallet {
        private final String ownerName;
        private final String phoneNumber;
        private String pin;
        private double balance;
        private double dailyWithdrawals;
        private int transactionCount;

        public MoMoWallet(String ownerName, String phoneNumber, String pin) {
            this.ownerName = ownerName;
            this.phoneNumber = phoneNumber;
            this.pin = pin;
        }

        public boolean deposit(double amount) {
            if (!Double.isFinite(amount) || amount <= 0) {
                return false;
            }
            balance += amount;
            transactionCount++;
            return true;
        }

        public boolean withdraw(double amount, String enteredPin) {
            if (!Double.isFinite(amount) || amount <= 0
                    || !pin.equals(enteredPin)
                    || amount > balance
                    || dailyWithdrawals + amount > 5000.0) {
                return false;
            }
            balance -= amount;
            dailyWithdrawals += amount;
            transactionCount++;
            return true;
        }

        public boolean transfer(MoMoWallet recipient, double amount, String enteredPin) {
            if (recipient == null || recipient == this
                    || !Double.isFinite(amount) || amount <= 0
                    || !pin.equals(enteredPin)
                    || amount > balance
                    || dailyWithdrawals + amount > 5000.0) {
                return false;
            }
            balance -= amount;
            recipient.balance += amount;
            dailyWithdrawals += amount;
            transactionCount++;
            recipient.transactionCount++;
            return true;
        }

        public boolean changePin(String oldPin, String newPin) {
            if (!pin.equals(oldPin) || newPin == null || !newPin.matches("\\d{4}")) {
                return false;
            }
            pin = newPin;
            transactionCount++;
            return true;
        }

        public double getBalance() {
            return balance;
        }

        public String getOwnerName() {
            return ownerName;
        }

        public String getPhoneNumber() {
            return phoneNumber;
        }

        public int getTransactionCount() {
            return transactionCount;
        }
    }

    public static void main(String[] args) {
        // Create two wallets
        MoMoWallet wallet1 =
         new MoMoWallet("Alice", "0234567890", "1234");
       
         MoMoWallet wallet2 =
         new MoMoWallet("Bob", "0287654321", "5678");

        System.out.println("======== DEPOSIT TESTS ========");

            // Test deposit with valid amount
             System.out.println("Deposit 100 to wallet1: " + wallet1.deposit(4000.0)); // Expected: true
    
            // Test deposit with invalid amount (negative)
             System.out.println("Deposit -50 to wallet1: " + wallet1.deposit(-50.0)); // Expected: false
    
        System.out.println("======== WITHDRAWAL TESTS ========");  
        
            // Test withdrawal with valid amount and correct PIN
             System.out.println("WITHDRAWAL SUCCESSFUL: " + wallet1.withdraw(200.0, "5678")); // Expected: false

             // Test withdrawal with invalid amount (greater than balance)
             System.out.println("Insufficient funds: " + wallet1.withdraw(5000.0, "1234")); // Expected: false

            // Test withdrawal with incorrect PIN
             System.out.println("Incorrect PIN: " + wallet1.withdraw(100.0, "0000")); // Expected: false

             // Test withdrawal exceeding daily limit
                System.out.println("Breaks daily limit: " + wallet1.withdraw(6000.0, "1234")); // Expected: false
    
        System.out.println("======== TRANSFER TEST ========");  
            
            //Successful Transfer
            System.out.println("Successful Transfer: " + wallet1.transfer(wallet2, 100.0, "1234")); // Expected: true
    
        System.out.println("======== CHANGE PIN TEST ========");  
            
            //Successful Change PIN
            System.out.println("Successful Change PIN: " + wallet1.changePin("1234", "4321")); // Expected: true

            //Unsuccessful Change PIN
            System.out.println("Withdraw with new PIN: " + wallet1.changePin("0000", "1111")); // Expected: false
        
        System.out.println("======== INVALID PHONE TESTS ========");  
            
            //Invalid Transfer (to self)
            System.out.println("Transfer to self: " + wallet1.transfer(wallet1, 50.0, "4321")); // Expected: false

            //Invalid Transfer (to null)
            System.out.println("Transfer to null: " + wallet1.transfer(null, 50.0, "4321")); // Expected: false

            //Invalid Withdrawal (non-finite amount)
            System.out.println("Withdraw Infinity: " + wallet1.withdraw(Double.POSITIVE_INFINITY, "4321")); // Expected: false
        System.out.println("======== FINAL WALLET DETAILS ========");
        
            System.out.println("Wallet1 ");
            System.out.println("Owner: " + wallet1.getOwnerName());
            System.out.println("Phone: " + wallet1.getPhoneNumber());
            System.out.println("Balance: " + wallet1.getBalance());
            System.out.println("Wallet2 ");
            System.out.println("Owner: " + wallet2.getOwnerName());
            System.out.println("Phone: " + wallet2.getPhoneNumber());
            System.out.println("Balance: " + wallet2.getBalance());

            System.out.println("Wallet1 Transactions: " + wallet1.getTransactionCount());
            System.out.println("Wallet2 Transactions: " + wallet2.getTransactionCount()); 
   
   
        }
}
