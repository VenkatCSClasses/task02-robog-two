# Kotlin Best Practices and Style Guide

This document outlines the best practices and coding style for this Kotlin project.

## Naming Conventions
- **Classes and Interfaces**: Use PascalCase (e.g., `BankAccount`, `Balance`)
- **Functions and Variables**: Use camelCase (e.g., `getBalance()`, `currentBalance`)
- **Constants**: Use UPPER_SNAKE_CASE (e.g., `MAX_BALANCE`)
- **Packages**: Use lowercase, avoid underscores (e.g., `com.example.bankaccount`)

## Code Organization
- **One class per file**: Each public class should be in its own file
- **File naming**: File name should match the class name (e.g., `BankAccount.kt`)
- **Package structure**: Organize code into logical packages (e.g., `model`, `util`, `test`)

## Kotlin-Specific Best Practices

### Immutability
- Prefer `val` over `var` for immutable properties
- Use immutable data structures when possible
- Use data classes for simple data holders

### Null Safety
- Leverage Kotlin's null safety features
- Use non-nullable types by default
- Use safe call operator `?.` and elvis operator `?:` when dealing with nullables
- Avoid using `!!` (null assertion) unless absolutely certain the value is non-null

### Type System
- Use data classes for classes that primarily hold data
- Use `require()` and `check()` for input validation and state checking
- Use sealed classes for representing restricted class hierarchies
- Leverage type inference - omit type declarations when compiler can infer them

### Functions
- Keep functions small and focused (single responsibility principle)
- Use expression body for simple functions (e.g., `fun double(x: Int) = x * 2`)
- Use named arguments for better readability when calling functions with multiple parameters
- Use default parameter values instead of overloading

### String Handling
- Use string templates instead of concatenation (e.g., `"Balance: $balance"`)
- Use raw strings (triple quotes) for multi-line strings

### Error Handling
- Use exceptions for exceptional conditions
- Throw `IllegalArgumentException` for invalid arguments
- Throw `IllegalStateException` for invalid state
- Document exceptions in KDoc comments

### Testing
- Use JUnit 5 (Jupiter) as the testing framework
- Use descriptive test names that explain the scenario
- Follow Given-When-Then or Arrange-Act-Assert pattern
- Use `@Test` annotation for test methods
- Group related tests in nested test classes using `@Nested`
- Use `@BeforeEach` and `@AfterEach` for setup and teardown

## Project Structure
```
src/
  main/
    kotlin/
      BankAccount.kt
      Balance.kt
  test/
    kotlin/
      BankAccountTest.kt
      BalanceTest.kt
```

## Code Style
- Use 4 spaces for indentation
- Maximum line length: 120 characters
- Place opening braces at the end of the line
- Use blank lines to separate logical blocks
- Add KDoc comments for public APIs

## TDD Workflow
1. Write a failing test first
2. Write minimal code to make the test pass
3. Refactor if necessary while keeping tests green
4. Commit only when tests pass
5. Repeat for the next requirement
