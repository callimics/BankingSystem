-- FIRST REVIEW -- 

FIXED ISSUES: 
AccountRepo.java
- Proper naming for amount in deposit() and withdraw ()
- Name and balance are private
- From double to BigDecimal for currency storage
- Blocks/Declines zero, null, and negative deposit/withdraw

ISSUES:
AccountRepo.java
- Invalid number crashes the program, it must return to menu
- In withdraw, it is >= 0, which prints "insufficient funds" when checking out entire balance
- In constructor for balance, the balance can be initialized with null or negative

BankingSystem.java
- Typing a letter or non-number crashes program
- No pin for security
- account1 should be private, and have list to support multiple accounts 

-- SECOND REVIEW -- 

FIXED ISSUES:
AccountRepo.java
- Fixed withdraw(), allowing full-balance withdraw
- Added pin field for security
- Added constructor to reject null or negative balances

BankingSystem.java
- Added checks for deposit and withdrawal to avoid crashing
- Added pin field for security

ISSUES: 
AccountRepo.java
- constructor allows name and pin to be null/blank

BankingSystem.java
- Typing letter or non-number in "Enter choice:" still crash
