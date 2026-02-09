/**
 * Represents a bank account with email and balance.
 * Supports deposit, withdraw, and transfer operations.
 */
class BankAccount(private val email: String, private var balance: Balance) {

    init {
        validateEmail(email)
        // Balance validation is already done in Balance class constructor
    }

    /**
     * Returns the email associated with this account.
     */
    fun getEmail(): String = email

    /**
     * Returns the current balance of this account.
     */
    fun getBalance(): Balance = balance

    /**
     * Deposits an amount into this account.
     */
    fun deposit(amount: Balance) {
        balance = balance.add(amount)
    }

    /**
     * Withdraws an amount from this account.
     * Throws IllegalArgumentException if withdrawal would overdraw the account.
     */
    fun withdraw(amount: Balance) {
        balance = balance.subtract(amount)
    }

    /**
     * Transfers an amount from this account to another account.
     * No effect if transferring to the same account.
     * Throws IllegalArgumentException if transfer would overdraw the account.
     */
    fun transfer(other: BankAccount, amount: Balance) {
        if (this === other) {
            // Transfer to self has no effect
            return
        }
        this.withdraw(amount)
        other.deposit(amount)
    }

    companion object {
        /**
         * Validates an email address according to simplified rules:
         * - Must contain exactly one @ symbol
         * - Local part (before @) must not be empty
         * - Local part cannot start or end with a period
         * - Local part cannot contain consecutive periods
         * - Local part can only contain alphanumeric, period, hyphen, underscore
         * - Domain part (after @) must not be empty
         * - Domain cannot start or end with a period
         * - Domain cannot contain consecutive periods
         * - Domain can only contain alphanumeric, period, hyphen
         */
        private fun validateEmail(email: String) {
            require(email.isNotEmpty()) { "Email cannot be empty" }
            
            val parts = email.split("@")
            require(parts.size == 2) { "Email must contain exactly one @ symbol" }
            
            val localPart = parts[0]
            val domain = parts[1]
            
            // Validate local part
            require(localPart.isNotEmpty()) { "Local part cannot be empty" }
            require(!localPart.startsWith(".")) { "Local part cannot start with a period" }
            require(!localPart.endsWith(".")) { "Local part cannot end with a period" }
            require(!localPart.contains("..")) { "Local part cannot contain consecutive periods" }
            require(!localPart.contains("\\")) { "Local part cannot contain backslash" }
            require(!localPart.contains("\"")) { "Local part cannot contain quotes" }
            
            // Validate local part characters (alphanumeric, period, hyphen, underscore, plus)
            val validLocalChars = Regex("^[a-zA-Z0-9._+-]+$")
            require(localPart.matches(validLocalChars)) { 
                "Local part contains invalid characters" 
            }
            
            // Validate domain
            require(domain.isNotEmpty()) { "Domain cannot be empty" }
            require(!domain.startsWith(".")) { "Domain cannot start with a period" }
            require(!domain.endsWith(".")) { "Domain cannot end with a period" }
            require(!domain.contains("..")) { "Domain cannot contain consecutive periods" }
            
            // Validate domain characters (alphanumeric, period, hyphen)
            val validDomainChars = Regex("^[a-zA-Z0-9.-]+$")
            require(domain.matches(validDomainChars)) { 
                "Domain contains invalid characters" 
            }
        }
    }
}
