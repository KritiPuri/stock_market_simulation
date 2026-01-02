# Stock Market Simulator - Java Implementation

## Overview
This is a fully functional Stock Market Simulator converted from C++ to Java with all 5 SOLID principles applied.

## SOLID Principles Implementation

### 1. Single Responsibility Principle (SRP)
Each class has one clear responsibility:
- `Stock.java` - Manages stock data only
- `User.java` - Manages user data only
- `Transaction.java` - Manages transaction records only
- `AuthenticationService.java` - Handles authentication only
- `TradingService.java` - Handles trading operations only
- `PortfolioService.java` - Handles portfolio management only
- `AccountService.java` - Handles account balance operations only
- `MarketService.java` - Handles market simulation only
- `MenuDisplay.java` - Handles UI display only
- `MenuController.java` - Coordinates menu interactions only

### 2. Open/Closed Principle (OCP)
- All repository and service classes are open for extension but closed for modification
- New implementations can be added without changing existing code
- Example: New stock types or trading strategies can be added by extending existing classes

### 3. Liskov Substitution Principle (LSP)
- All interface implementations can be substituted for their interfaces without breaking functionality
- `UserRepository` implements `IUserRepository` and can be replaced with any other implementation
- All services can be replaced with different implementations as long as they implement the same interface

### 4. Interface Segregation Principle (ISP)
- Interfaces are segregated by specific functionality:
  - `IAuthenticationService` - Authentication only
  - `ITradingService` - Trading only
  - `IPortfolioService` - Portfolio management only
  - `IAccountService` - Account operations only
  - `IMarketService` - Market operations only
- Clients only depend on the methods they actually use

### 5. Dependency Inversion Principle (DIP)
- High-level modules (MenuController) depend on abstractions (interfaces), not concrete implementations
- Dependencies are injected through constructors
- All services depend on repository interfaces, not concrete repository classes

## Project Structure

```
Stock.java                      - Stock entity class
Transaction.java                - Transaction entity class
User.java                       - User entity class
IUserRepository.java            - User repository interface
IStockRepository.java           - Stock repository interface
UserRepository.java             - User repository implementation
StockRepository.java            - Stock repository implementation
IAuthenticationService.java    - Authentication service interface
ITradingService.java            - Trading service interface
IPortfolioService.java          - Portfolio service interface
IAccountService.java            - Account service interface
IMarketService.java             - Market service interface
AuthenticationService.java     - Authentication service implementation
TradingService.java            - Trading service implementation
PortfolioService.java          - Portfolio service implementation
AccountService.java            - Account service implementation
MarketService.java             - Market service implementation
MenuDisplay.java               - UI display handler
MenuController.java            - Menu coordination controller
StockMarketSimulator.java      - Main application class
```

## How to Compile and Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher installed
- Add Java to your system PATH

### Compilation
```bash
javac *.java
```

### Running the Application
```bash
java StockMarketSimulator
```

## Features

1. **User Registration and Login**
   - Create new user accounts with initial balance
   - Secure login authentication

2. **Stock Trading**
   - Buy stocks with available cash balance
   - Sell stocks from portfolio
   - Real-time balance updates

3. **Portfolio Management**
   - View current portfolio holdings
   - Check stock quantities and values
   - Track cash balance

4. **Transaction History**
   - View complete transaction history
   - Track buy/sell operations with timestamps

5. **Market Simulation**
   - Simulate random price changes (±10%)
   - Display all available stocks
   - Check individual stock prices

6. **Account Management**
   - Add cash to account
   - Check cash balance
   - Calculate profit/loss

## Available Stocks
The simulator includes 200+ real stocks from major companies including:
- Technology: AAPL, GOOGL, MSFT, NVDA, TSLA
- Finance: JPM, BAC, V, MA
- Consumer: WMT, DIS, SBUX, NKE
- Healthcare: JNJ, PFE, UNH
- And many more!

## Usage Example

1. Start the application
2. Register a new user with username, password, and initial balance
3. Login with your credentials
4. Choose from trading menu options:
   - Buy stocks by entering symbol and quantity
   - Sell stocks from your portfolio
   - View portfolio to see holdings
   - Simulate price changes to see market fluctuations
   - Calculate profit/loss on your investments

## Architecture Highlights

- **Layered Architecture**: Clear separation between data layer (repositories), business logic (services), and presentation (menu/UI)
- **Dependency Injection**: All dependencies are injected through constructors
- **Interface-Based Design**: All services depend on abstractions, enabling easy testing and maintenance
- **Extensibility**: Easy to add new features without modifying existing code

## Future Extensions (Examples of OCP in action)

Thanks to SOLID principles, you can easily extend this application:
- Add new stock types (crypto, bonds) by extending Stock class
- Implement database persistence by creating new repository implementations
- Add advanced trading features (limit orders, stop-loss) by extending TradingService
- Create different UI implementations (GUI, web) by implementing new controllers
- Add new analysis features without modifying existing services
