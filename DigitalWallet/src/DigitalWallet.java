
import java.math.BigDecimal;

import com.digital.wallet.repository.AccountRepository;
import com.digital.wallet.service.BalanceService;
import com.digital.wallet.service.TransferMoneyService;
import com.digital.wallet.service.WalletService;
import com.digital.wallet.service.OfferService;

public class DigitalWallet {
    public static void main(String[] args) throws Exception {
        System.out.println("\n<--------------- Welcome to Flipkart's Digital Wallet Application --------------->\n");

        AccountRepository accountRepository = new AccountRepository();

        WalletService walletService = new WalletService(accountRepository);
        TransferMoneyService transferMoneyService = new TransferMoneyService(accountRepository);
        BalanceService balanceService = new BalanceService(accountRepository);
        OfferService offerService = new OfferService(accountRepository);

        // Create Wallets
        walletService.CreateWallet("Harry", BigDecimal.valueOf(150.0));
        walletService.CreateWallet("Draco", BigDecimal.valueOf(500.0));
        walletService.CreateWallet("Hermione", BigDecimal.valueOf(104.0));
        walletService.CreateWallet("Albus", BigDecimal.valueOf(80.0));
        walletService.CreateWallet("Ron", BigDecimal.valueOf(95.7));
        
        
        // Overview
        balanceService.getOverview();
        
        // Transfer Money
        System.out.println("\n--- Transferring Money ---\n");
        transferMoneyService.transferAmount("xyz", "Draco", BigDecimal.valueOf(30.0));
        transferMoneyService.transferAmount("Hermione", "Ron", BigDecimal.valueOf(10));
        transferMoneyService.transferAmount("Draco", "Ron", BigDecimal.valueOf(51111.0));
        transferMoneyService.transferAmount("Harry", "Albus", BigDecimal.valueOf(50.0));
        
        // Overview after transfer
        balanceService.getOverview();
        
        // Statements
        balanceService.getStatement("Harry");
        
        balanceService.getStatement("Albus");

        // Offer for Top 3 Users
        offerService.addOfferForThreeUsers();

        transferMoneyService.transferAmount("Draco", "Ron", BigDecimal.valueOf(0.0001));

        balanceService.getOverview();

    }
}
