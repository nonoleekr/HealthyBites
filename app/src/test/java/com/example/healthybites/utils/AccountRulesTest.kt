package com.example.healthybites.utils

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Test

class AccountRulesTest {
    @Test
    fun signInNeedsBothFields() {
        assertNull(AccountRules.signInError("a@example.com", "secret"))
        assertNotNull(AccountRules.signInError("", "secret"))
        assertNotNull(AccountRules.signInError("a@example.com", ""))
    }

    @Test
    fun registrationNeedsEveryFieldAndALongEnoughPassword() {
        assertNull(AccountRules.registrationError("Aina", "0123", "a@example.com", "123456"))
        assertEquals("Please fill all fields", AccountRules.registrationError("Aina", "", "a@example.com", "123456"))
        assertEquals(
            "Password must be at least 6 characters",
            AccountRules.registrationError("Aina", "0123", "a@example.com", "12345"),
        )
    }

    @Test
    fun passwordsAreCleanedTheSameWayEverywhere() {
        assertEquals("pass word", AccountRules.cleanPassword(" pass word \n"))
    }

    @Test
    fun spacesDoNotCountTowardsPasswordLength() {
        assertNotNull(AccountRules.passwordError(AccountRules.cleanPassword("12345 ")))
        assertNull(AccountRules.passwordError(AccountRules.cleanPassword(" 123456 ")))
    }
}
