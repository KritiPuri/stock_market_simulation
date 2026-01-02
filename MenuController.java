/**
 * MenuController.java
 * Controls the flow of menu interactions.
 * Follows SRP - single responsibility for coordinating menu actions.
 * Follows DIP - depends on service interfaces, not concrete implementations.
 */
public class MenuController {
    private final MenuDisplay menuDisplay;
    private final IAuthenticationService authService;
    private final ITradingService tradingService;
    private final IPortfolioService portfolioService;
    private final IAccountService accountService;
    private final IMarketService marketService;

    public MenuController(MenuDisplay menuDisplay,
                         IAuthenticationService authService,
                         ITradingService tradingService,
                         IPortfolioService portfolioService,
                         IAccountService accountService,
                         IMarketService marketService) {
        this.menuDisplay = menuDisplay;
        this.authService = authService;
        this.tradingService = tradingService;
        this.portfolioService = portfolioService;
        this.accountService = accountService;
        this.marketService = marketService;
    }

    public void handleMainMenu() {
        boolean exitProgram = false;
        
        while (!exitProgram) {
            menuDisplay.showMainMenu();
            int choice = menuDisplay.getIntInput();
            
            switch (choice) {
                case 1:
                    handleRegistration();
                    break;
                case 2:
                    handleLogin();
                    break;
                case 3:
                    exitProgram = true;
                    System.out.println("Thank you for using Stock Market Simulator!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
        
        menuDisplay.closeScanner();
    }

    private void handleRegistration() {
        String username = menuDisplay.getStringInput("Enter username: ");
        String password = menuDisplay.getStringInput("Enter password: ");
        double initialBalance = menuDisplay.getDoubleInput("Enter initial balance: $");
        
        authService.register(username, password, initialBalance);
    }

    private void handleLogin() {
        String username = menuDisplay.getStringInput("Enter username: ");
        String password = menuDisplay.getStringInput("Enter password: ");
        
        if (authService.authenticate(username, password)) {
            handleTradingMenu(username);
        }
    }

    private void handleTradingMenu(String username) {
        boolean exitTrading = false;
        
        while (!exitTrading) {
            menuDisplay.showTradingMenu();
            int choice = menuDisplay.getIntInput();
            
            switch (choice) {
                case 1:
                    handleBuyStock(username);
                    break;
                case 2:
                    handleSellStock(username);
                    break;
                case 3:
                    portfolioService.displayPortfolio(username);
                    break;
                case 4:
                    portfolioService.displayTransactionHistory(username);
                    break;
                case 5:
                    marketService.simulatePriceChanges();
                    break;
                case 6:
                    exitTrading = true;
                    System.out.println("Logged out successfully.");
                    break;
                case 7:
                    handleAddCash(username);
                    break;
                case 8:
                    accountService.checkCashBalance(username);
                    break;
                case 9:
                    portfolioService.calculateProfitLoss(username);
                    break;
                case 10:
                    handleShowStockPrice();
                    break;
                case 11:
                    marketService.displayAllStocks();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }

    private void handleBuyStock(String username) {
        String symbol = menuDisplay.getStringInput("Enter stock symbol: ");
        int quantity = (int) menuDisplay.getDoubleInput("Enter quantity: ");
        
        tradingService.buyStock(username, symbol, quantity);
    }

    private void handleSellStock(String username) {
        String symbol = menuDisplay.getStringInput("Enter stock symbol: ");
        int quantity = (int) menuDisplay.getDoubleInput("Enter quantity: ");
        
        tradingService.sellStock(username, symbol, quantity);
    }

    private void handleAddCash(String username) {
        double amount = menuDisplay.getDoubleInput("Enter amount to add: $");
        accountService.addCashBalance(username, amount);
    }

    private void handleShowStockPrice() {
        String symbol = menuDisplay.getStringInput("Enter stock symbol: ");
        marketService.showStockPrice(symbol);
    }
}
