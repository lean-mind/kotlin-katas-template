package dev.kata.stringcalculator

import org.assertj.core.api.Assertions.*
import io.mockk.every
import io.mockk.mockk
import org.junit.jupiter.api.Test

internal class StringCalculatorShould {
    @Test
    fun `throw not implemented`() {

        val dependencyMock = mockk<StringCalculatorDependency>()
        every { dependencyMock.doSomething() } throws NotImplementedError("Time to do some TDD...")

        assertThatExceptionOfType(NotImplementedError::class.java)
            .isThrownBy {
                StringCalculator(dependencyMock).execute()
            }.withMessage("Time to do some TDD...")
    }
}
