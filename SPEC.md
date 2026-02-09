# Bank Account OOP exercise

You must write code that:
- Is object oriented
- Consists of two classes and their associated tests
- Uses best practices for the language (you MUST perform an internet search and write some bullet points about best practices into STYLE.md for the language you are using)
- Follow the style that you outline in STYLE.md for best practices in the language you are assigned
- Use a TDD workflow where you commit tests, then write code until they pass, then commit the working code
  - You MUST wait until tests pass before committing non-test code.
  - Ensure that you use an appropriate test framework for the language you are writing in
  - The tests that outline the behavior are defined in TESTS.md
- As a final step before completing and showing the user, the assistant/agent should re-check all of the items in this list for compliance and reformat code accordingly (again ensuring that tests pass)

The program:
A `BankAccount` class which holds data
- User's email
- Current balance
and supports the following operations
- Withdraw
- Deposit
- Transfer (to `BankAccount other`)
- get email
- get balance

A `Balance` class which holds data
- Dollars (integer)
- Cents (integer)
and supports the following operations
- Addition/subtraction
- Creating from a string, i.e. "$20.00"
- NO floating point errors should be possible

Use this outline generally but follow TESTS.md closely during your TDD-cycle.
TESTS.md and a strict test driven workflow will ensure that your software works in the desired manner.