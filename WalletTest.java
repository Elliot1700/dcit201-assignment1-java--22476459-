public class WalletTest {
    public static void main(String[] args) {
        // Create two wallets
        MoMoWallet wallet1 =
         new MoMoWallet("Alice", "1234567890", "1234");
       
         MoMoWallet wallet2 =
         new MoMoWallet("Bob", "0987654321", "5678");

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
            System.out.println("Wallet2 ");

            System.out.println("Wallet1 Transactions: " + wallet1.getTransactionCount());
            System.out.println("Wallet2 Transactions: " + wallet2.getTransactionCount()); 
   
   
        }
}
