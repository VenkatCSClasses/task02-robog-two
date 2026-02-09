The agent MUST implement each line of this file (excluding this one and headings, of course) as a separate line of code within a test, grouping them according to the language's best practices (for example, by behavior, by class, or by function depending on the standard)

## Email validation tests in BankAccount
- Local part contains invalid characters
- Local part contains only valid characters
- Invalid case: Local part starts with a period
- Invalid case: Local part ends with a period
- Invalid case: Local part contains consecutive periods
- Valid, local part contains periods as separators
- Invalid case, string contains an unescaped backslash or quote
- Valid case, no special characters in string
- Border case, string contains escaped quotes/backslashes
- Domain contains many parts (border case)
- Domain contains a single part like 'localhost' (border case)
- Domain starts with a period - Invalid case
- Domain ends with a period - Invalid case
- Domain contains consecutive periods - Invalid case
- Domain contains periods as separators - valid case
- Domain contains invalid characters
- Domain contains no invalid characters
- Invalid case: Missing a domain entirely
- Invalid case: Only containing a domain

## BankAccount withdraw & deposit tests (separate to test each function!)
- Border case: Account balance is zero
- Border case: Balance being deposited/withdrawn is zero (no effect)
- Valid case: Balance is normal and would not be overdrawn
- Invalid case: Balance would become overdrawn/negative (only for withdraw)

## BankAccount transfer tests
- Border case: Transfer amount is zero (no effect)
- Border case: Transfer is from an account to itself (no effect)
- Valid case: Transfer is from one account to another and would not overdraw the From: account
- Invalid case: Transfer is larger than the balance of the From: account

# Balance tests
- Border case: Balance rejects dollars with >2 decimal places (i.e. smaller than one cent)
- Border case: Balance rejects dollars that are negative
- Border case: Balance accepts zero dollars
- Valid case: Balance accepts a valid dollar value
- Valid case: Balance is able to add an amount from another Balance
- Valid case: Balance is able to subtract by the amount of another balance
- Invalid case: Balance rejects subtraction if it produces a negative balance

## Other tests
- If the language supports nullability or has weak typing system, check that all classes & functions reject null values with no effect on state
- Test that BankAccount throws an error when given an invalid email or balance (errors from those validators should propogate)