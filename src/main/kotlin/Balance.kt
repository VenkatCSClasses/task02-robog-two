/**
 * Represents a monetary balance with dollars and cents.
 * Ensures no floating point errors by storing dollars and cents as integers.
 */
class Balance(val dollars: Int, val cents: Int) {

    init {
        require(dollars >= 0) { "Dollars cannot be negative" }
        require(cents >= 0 && cents < 100) { "Cents must be between 0 and 99" }
    }

    /**
     * Adds another balance to this balance.
     */
    fun add(other: Balance): Balance {
        val totalCents = this.cents + other.cents
        val carryDollars = totalCents / 100
        val remainingCents = totalCents % 100
        val totalDollars = this.dollars + other.dollars + carryDollars
        return Balance(totalDollars, remainingCents)
    }

    /**
     * Subtracts another balance from this balance.
     * Throws IllegalArgumentException if the result would be negative.
     */
    fun subtract(other: Balance): Balance {
        val thisTotalCents = this.dollars * 100 + this.cents
        val otherTotalCents = other.dollars * 100 + other.cents
        val resultTotalCents = thisTotalCents - otherTotalCents
        
        require(resultTotalCents >= 0) { "Cannot subtract - result would be negative" }
        
        val resultDollars = resultTotalCents / 100
        val resultCents = resultTotalCents % 100
        return Balance(resultDollars, resultCents)
    }

    override fun toString(): String {
        return "$${dollars}.${cents.toString().padStart(2, '0')}"
    }

    companion object {
        /**
         * Creates a Balance from a string in the format "$20.00"
         * Throws IllegalArgumentException for invalid formats.
         */
        fun fromString(value: String?): Balance {
            require(value != null) { "Balance string cannot be null" }
            require(value.startsWith("$")) { "Balance must start with $" }
            
            val amountStr = value.substring(1)
            val parts = amountStr.split(".")
            
            require(parts.size == 2) { "Balance must have exactly one decimal point" }
            require(parts[1].length <= 2) { "Balance cannot have more than 2 decimal places" }
            
            val dollars = parts[0].toIntOrNull() 
                ?: throw IllegalArgumentException("Invalid dollar amount")
            val cents = parts[1].padEnd(2, '0').toIntOrNull()
                ?: throw IllegalArgumentException("Invalid cents amount")
            
            require(dollars >= 0) { "Balance cannot be negative" }
            
            return Balance(dollars, cents)
        }
    }
}
