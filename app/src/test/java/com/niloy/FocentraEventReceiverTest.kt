package com.niloy

import android.content.Intent
import com.niloy.ui.receivers.readFocentraSessionId
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [34])
class FocentraEventReceiverTest {

    @Test
    fun readFocentraSessionId_convertsNumericIdToString() {
        val intent = Intent().putExtra("sessionId", 42L)

        assertEquals("42", readFocentraSessionId(intent))
    }

    @Test
    fun readFocentraSessionId_preservesStringId() {
        val intent = Intent().putExtra("sessionId", "foc_42")

        assertEquals("foc_42", readFocentraSessionId(intent))
    }

    @Test
    fun readFocentraSessionId_rejectsMissingOrBlankId() {
        assertNull(readFocentraSessionId(Intent()))
        assertNull(readFocentraSessionId(Intent().putExtra("sessionId", " ")))
    }
}
