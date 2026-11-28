package org.goodcompany.app.feature.settings

import org.goodcompany.app.feature.settings.ui.screens.CHILD_SAFETY_EMAIL
import org.goodcompany.app.feature.settings.ui.screens.childSafetyReportUri
import kotlin.test.Test
import kotlin.test.assertEquals

class ChildSafetyReportTest {
    @Test
    fun encodesSubjectAndBody() {
        assertEquals(
            "mailto:$CHILD_SAFETY_EMAIL?subject=a%20b%26c&body=%C3%A7%0A",
            childSafetyReportUri("a b&c", "ç\n"),
        )
    }
}
