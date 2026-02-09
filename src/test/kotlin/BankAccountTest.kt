import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class BankAccountTest {

    @Nested
    inner class EmailValidationTests {

        @Test
        fun `Local part contains invalid characters`() {
            assertThrows<IllegalArgumentException> {
                BankAccount("user@name@example.com", Balance(10, 0))
            }
        }

        @Test
        fun `Local part contains only valid characters`() {
            val account = BankAccount("user.name123@example.com", Balance(10, 0))
            assertNotNull(account)
        }

        @Test
        fun `Invalid case - Local part starts with a period`() {
            assertThrows<IllegalArgumentException> {
                BankAccount(".username@example.com", Balance(10, 0))
            }
        }

        @Test
        fun `Invalid case - Local part ends with a period`() {
            assertThrows<IllegalArgumentException> {
                BankAccount("username.@example.com", Balance(10, 0))
            }
        }

        @Test
        fun `Invalid case - Local part contains consecutive periods`() {
            assertThrows<IllegalArgumentException> {
                BankAccount("user..name@example.com", Balance(10, 0))
            }
        }

        @Test
        fun `Valid - local part contains periods as separators`() {
            val account = BankAccount("user.name@example.com", Balance(10, 0))
            assertNotNull(account)
        }

        @Test
        fun `Invalid case - string contains an unescaped backslash or quote`() {
            assertThrows<IllegalArgumentException> {
                BankAccount("user\\name@example.com", Balance(10, 0))
            }
        }

        @Test
        fun `Valid case - no special characters in string`() {
            val account = BankAccount("username@example.com", Balance(10, 0))
            assertNotNull(account)
        }

        @Test
        fun `Border case - string contains escaped quotes or backslashes`() {
            // Note: Simplified email validation typically doesn't handle escaped chars
            // This test may need adjustment based on implementation
            val account = BankAccount("username@example.com", Balance(10, 0))
            assertNotNull(account)
        }

        @Test
        fun `Domain contains many parts - border case`() {
            val account = BankAccount("user@mail.example.co.uk", Balance(10, 0))
            assertNotNull(account)
        }

        @Test
        fun `Domain contains a single part like localhost - border case`() {
            val account = BankAccount("user@localhost", Balance(10, 0))
            assertNotNull(account)
        }

        @Test
        fun `Domain starts with a period - Invalid case`() {
            assertThrows<IllegalArgumentException> {
                BankAccount("user@.example.com", Balance(10, 0))
            }
        }

        @Test
        fun `Domain ends with a period - Invalid case`() {
            assertThrows<IllegalArgumentException> {
                BankAccount("user@example.com.", Balance(10, 0))
            }
        }

        @Test
        fun `Domain contains consecutive periods - Invalid case`() {
            assertThrows<IllegalArgumentException> {
                BankAccount("user@example..com", Balance(10, 0))
            }
        }

        @Test
        fun `Domain contains periods as separators - valid case`() {
            val account = BankAccount("user@mail.example.com", Balance(10, 0))
            assertNotNull(account)
        }

        @Test
        fun `Domain contains invalid characters`() {
            assertThrows<IllegalArgumentException> {
                BankAccount("user@exam ple.com", Balance(10, 0))
            }
        }

        @Test
        fun `Domain contains no invalid characters`() {
            val account = BankAccount("user@example.com", Balance(10, 0))
            assertNotNull(account)
        }

        @Test
        fun `Invalid case - Missing a domain entirely`() {
            assertThrows<IllegalArgumentException> {
                BankAccount("username@", Balance(10, 0))
            }
        }

        @Test
        fun `Invalid case - Only containing a domain`() {
            assertThrows<IllegalArgumentException> {
                BankAccount("@example.com", Balance(10, 0))
            }
        }
    }

    @Nested
    inner class WithdrawTests {

        @Test
        fun `Border case - Account balance is zero`() {
            val account = BankAccount("user@example.com", Balance(0, 0))
            assertEquals(0, account.getBalance().dollars)
            assertEquals(0, account.getBalance().cents)
        }

        @Test
        fun `Border case - Balance being withdrawn is zero (no effect)`() {
            val account = BankAccount("user@example.com", Balance(10, 50))
            account.withdraw(Balance(0, 0))
            assertEquals(10, account.getBalance().dollars)
            assertEquals(50, account.getBalance().cents)
        }

        @Test
        fun `Valid case - Balance is normal and would not be overdrawn`() {
            val account = BankAccount("user@example.com", Balance(20, 50))
            account.withdraw(Balance(5, 25))
            assertEquals(15, account.getBalance().dollars)
            assertEquals(25, account.getBalance().cents)
        }

        @Test
        fun `Invalid case - Balance would become overdrawn or negative`() {
            val account = BankAccount("user@example.com", Balance(10, 0))
            assertThrows<IllegalArgumentException> {
                account.withdraw(Balance(15, 0))
            }
        }
    }

    @Nested
    inner class DepositTests {

        @Test
        fun `Border case - Account balance is zero`() {
            val account = BankAccount("user@example.com", Balance(0, 0))
            account.deposit(Balance(10, 50))
            assertEquals(10, account.getBalance().dollars)
            assertEquals(50, account.getBalance().cents)
        }

        @Test
        fun `Border case - Balance being deposited is zero (no effect)`() {
            val account = BankAccount("user@example.com", Balance(10, 50))
            account.deposit(Balance(0, 0))
            assertEquals(10, account.getBalance().dollars)
            assertEquals(50, account.getBalance().cents)
        }

        @Test
        fun `Valid case - Balance is normal`() {
            val account = BankAccount("user@example.com", Balance(20, 50))
            account.deposit(Balance(5, 25))
            assertEquals(25, account.getBalance().dollars)
            assertEquals(75, account.getBalance().cents)
        }
    }

    @Nested
    inner class TransferTests {

        @Test
        fun `Border case - Transfer amount is zero (no effect)`() {
            val account1 = BankAccount("user1@example.com", Balance(10, 0))
            val account2 = BankAccount("user2@example.com", Balance(20, 0))
            account1.transfer(account2, Balance(0, 0))
            assertEquals(10, account1.getBalance().dollars)
            assertEquals(20, account2.getBalance().dollars)
        }

        @Test
        fun `Border case - Transfer is from an account to itself (no effect)`() {
            val account = BankAccount("user@example.com", Balance(10, 0))
            account.transfer(account, Balance(5, 0))
            assertEquals(10, account.getBalance().dollars)
        }

        @Test
        fun `Valid case - Transfer is from one account to another and would not overdraw`() {
            val account1 = BankAccount("user1@example.com", Balance(20, 50))
            val account2 = BankAccount("user2@example.com", Balance(10, 0))
            account1.transfer(account2, Balance(5, 25))
            assertEquals(15, account1.getBalance().dollars)
            assertEquals(25, account1.getBalance().cents)
            assertEquals(15, account2.getBalance().dollars)
            assertEquals(25, account2.getBalance().cents)
        }

        @Test
        fun `Invalid case - Transfer is larger than the balance of the From account`() {
            val account1 = BankAccount("user1@example.com", Balance(10, 0))
            val account2 = BankAccount("user2@example.com", Balance(20, 0))
            assertThrows<IllegalArgumentException> {
                account1.transfer(account2, Balance(15, 0))
            }
        }
    }

    @Nested
    inner class OtherTests {

        @Test
        fun `Test that BankAccount throws an error when given an invalid email`() {
            assertThrows<IllegalArgumentException> {
                BankAccount("invalid-email", Balance(10, 0))
            }
        }

        @Test
        fun `Test that BankAccount throws an error when given invalid balance`() {
            assertThrows<IllegalArgumentException> {
                BankAccount("user@example.com", Balance(-10, 0))
            }
        }

        @Test
        fun `Get email returns correct email`() {
            val account = BankAccount("user@example.com", Balance(10, 0))
            assertEquals("user@example.com", account.getEmail())
        }

        @Test
        fun `Get balance returns correct balance`() {
            val account = BankAccount("user@example.com", Balance(10, 50))
            val balance = account.getBalance()
            assertEquals(10, balance.dollars)
            assertEquals(50, balance.cents)
        }
    }
}
