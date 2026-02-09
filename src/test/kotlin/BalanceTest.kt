import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.assertThrows
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

class BalanceTest {

    @Nested
    inner class BalanceCreationTests {

        @Test
        fun `Border case - Balance rejects dollars with more than 2 decimal places`() {
            assertThrows<IllegalArgumentException> {
                Balance.fromString("$10.123")
            }
        }

        @Test
        fun `Border case - Balance rejects negative dollars`() {
            assertThrows<IllegalArgumentException> {
                Balance.fromString("$-10.00")
            }
        }

        @Test
        fun `Border case - Balance accepts zero dollars`() {
            val balance = Balance.fromString("$0.00")
            assertNotNull(balance)
            assertEquals(0, balance.dollars)
            assertEquals(0, balance.cents)
        }

        @Test
        fun `Valid case - Balance accepts a valid dollar value`() {
            val balance = Balance.fromString("$20.50")
            assertNotNull(balance)
            assertEquals(20, balance.dollars)
            assertEquals(50, balance.cents)
        }
    }

    @Nested
    inner class BalanceOperationTests {

        @Test
        fun `Valid case - Balance is able to add an amount from another Balance`() {
            val balance1 = Balance(10, 50)
            val balance2 = Balance(5, 75)
            val result = balance1.add(balance2)
            assertEquals(16, result.dollars)
            assertEquals(25, result.cents)
        }

        @Test
        fun `Valid case - Balance is able to subtract by the amount of another balance`() {
            val balance1 = Balance(20, 50)
            val balance2 = Balance(5, 25)
            val result = balance1.subtract(balance2)
            assertEquals(15, result.dollars)
            assertEquals(25, result.cents)
        }

        @Test
        fun `Invalid case - Balance rejects subtraction if it produces a negative balance`() {
            val balance1 = Balance(5, 25)
            val balance2 = Balance(10, 50)
            assertThrows<IllegalArgumentException> {
                balance1.subtract(balance2)
            }
        }
    }

    @Nested
    inner class NullabilityTests {

        @Test
        fun `Balance rejects null values in fromString`() {
            assertThrows<IllegalArgumentException> {
                Balance.fromString(null)
            }
        }
    }
}
