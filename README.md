# Real-Time Portfolio Simulator
## Overview
This project shows the real-time portfolio which consist of stocks and European options.

## Features
1. Read portfolio positions from a mock CSV file (tickers and quantities)
2. Get security definitions from an embedded H2 DB
    - Stock
    - Option (Call/Put)
3. Mock market data provider
    - Prices move according to **discrete-time Geometric Brownian Motion** randomly **between 0.5s and 2s**
4. Real-time option pricing based on underlying stock prices
    - Price calculated by **European Option Pricing Formula**
5. Publisher
    - Market data
    - Each position's market value & Total portfolio’s NAV
6. Subscriber
    - Listener to above publishers
    - Pretty Print to console

## Project Structure
 ```
src/
├── main
     ├── java
     │   └── com
     │       └── portfolio
     │           └── tracker
     │               ├── PortfolioTrackerApplication.java   # Main application entry point
     │               ├── common
     │               │   ├── config       # Configuration classes (e.g. database, event config)
     │               │   ├── constant     # Application-wide constants
     │               │   ├── enums        # Enumerations used across the project (e.g. option type, security type, stock static params)
     │               │   ├── helper       # Helper classes for option calculations and cdf estimate
     │               │   ├── logging      # Logging (DIY logging)
     │               │   └── util         # General utility classes
     │               ├── domain
     │               │   ├── bo           # Business objects (e.g. portfolio, position, position value)
     │               │   ├── dto          # Data transfer objects
     │               │   └── entity       # Entity classes mapped to database tables (e.g. option, stock)
     │               ├── infra
     │               │   ├── event        # Event definitions (e.g. portfolio update pub & sub, market data update pub & sub)
     │               │   └── marketdata   # Market data provider and simulation logic
     │               ├── persistence      # Using H2 DB
     │               │   ├── OptionRepository.java    # Repository for option data
     │               │   └── StockRepository.java     # Repository for stock data
     │               └── service
     │                   ├── AppService.java          # Core application services
     │                   ├── CsvService.java          # Reading CSV files
     │                   ├── MarketDataService.java   # Getting Market Data
     │                   ├── PortfolioService.java   # Portfolio calculations
     │                   ├── PositionService.java    # Position management
     │                   ├── PrettyPrintService.java # Console output formatting
     │                   ├── SecurityService.java    # Security definitions management
     │                   └── impl                     # Service implementations
     └── resources
         ├── application.properties       # Application configuration
         ├── csv
         │   └── positions.csv            # Mock portfolio positions file
         └── db
             ├── data.sql                 # Initial database data
             └── schema.sql
```
## Dependencies
- JDK: 1.8
- Build Tool: Gradle
```
ext {
    // Dependency versions
    springVersion = '5.3.30'
    h2Version = '2.2.224'
}


dependencies {
    // Spring
    implementation "org.springframework:spring-context:${springVersion}"
    implementation "org.springframework:spring-core:${springVersion}"
    implementation "org.springframework:spring-beans:${springVersion}"
    implementation "org.springframework:spring-jdbc:${springVersion}"

    // H2
    implementation "com.h2database:h2:${h2Version}"
}
```
## Adding new Data (Stock & Options)
1. Add stock to `src/main/resources/db/data.sql`
2. Add options for the stock to `src/main/resources/db/data.sql`
3. Add initial stock parameters in `SimulatedStaticStockParams`
4. Add positions in `src/main/resources/csv/positions.csv`

