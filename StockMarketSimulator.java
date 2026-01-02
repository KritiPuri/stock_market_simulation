/**
 * StockMarketSimulator.java
 * Main entry point for the Stock Market Simulator application.
 * 
 * This application demonstrates all 5 SOLID principles:
 * 
 * 1. SRP (Single Responsibility Principle):
 *    - Each class has one responsibility (Stock, User, Transaction, each service)
 *    - Services are separated: AuthenticationService, TradingService, PortfolioService, etc.
 * 
 * 2. OCP (Open/Closed Principle):
 *    - Repositories and services can be extended without modifying existing code
 *    - New stock types or user types can be added by extending base classes
 * 
 * 3. LSP (Liskov Substitution Principle):
 *    - All implementations of interfaces can be substituted for their interfaces
 *    - UserRepository implements IUserRepository, can be replaced with other implementations
 * 
 * 4. ISP (Interface Segregation Principle):
 *    - Interfaces are segregated by functionality (ITradingService, IPortfolioService, etc.)
 *    - Clients only depend on methods they use
 * 
 * 5. DIP (Dependency Inversion Principle):
 *    - High-level modules (MenuController) depend on abstractions (interfaces)
 *    - Low-level modules (concrete services) implement these abstractions
 *    - Dependencies are injected through constructors
 */
public class StockMarketSimulator {
    public static void main(String[] args) {
        // Create repositories (data layer)
        IUserRepository userRepository = new UserRepository();
        IStockRepository stockRepository = new StockRepository();

        // Create services (business logic layer) - Dependency Injection
        IAuthenticationService authService = new AuthenticationService(userRepository);
        ITradingService tradingService = new TradingService(userRepository, stockRepository);
        IPortfolioService portfolioService = new PortfolioService(userRepository, stockRepository);
        IAccountService accountService = new AccountService(userRepository);
        IMarketService marketService = new MarketService(stockRepository);

        // Create UI components
        MenuDisplay menuDisplay = new MenuDisplay();
        MenuController menuController = new MenuController(
            menuDisplay,
            authService,
            tradingService,
            portfolioService,
            accountService,
            marketService
        );

        // Start the application
        menuController.handleMainMenu();
    }
}
