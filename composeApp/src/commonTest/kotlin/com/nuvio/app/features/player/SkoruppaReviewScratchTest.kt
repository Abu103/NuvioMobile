package com.nuvio.app.features.player

import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

// Scratch verification for skoruppa's review notes on PR #2812 (local only, not committed).
class SkoruppaReviewScratchTest {

    @Test
    fun regionAfterDashIsNotALanguageAudio() {
        assertTrue(languageMatchesPreference("es-arg", "es"))
        assertFalse(languageMatchesPreference("es-arg", "an"))
        assertTrue(languageMatchesPreference("fr-bel", "fr"))
        assertFalse(languageMatchesPreference("fr-bel", "be"))
        assertTrue(languageMatchesPreference("en-ind", "en"))
        assertFalse(languageMatchesPreference("en-ind", "id"))
        assertTrue(languageMatchesPreference("es-per", "es"))
        assertFalse(languageMatchesPreference("es-per", "fa"))
    }

    @Test
    fun regionAfterDashIsNotALanguageSubtitles() {
        assertTrue(SubtitleLanguageMatching.matchesLanguageCode("fr-bel", "fr"))
        assertFalse(SubtitleLanguageMatching.matchesLanguageCode("fr-bel", "be"))
        assertTrue(SubtitleLanguageMatching.matchesLanguageCode("es-arg", "es"))
        assertFalse(SubtitleLanguageMatching.matchesLanguageCode("es-arg", "an"))
    }

    @Test
    fun varietiesStillMatch() {
        assertTrue(languageMatchesPreference("no-nob", "no"))
        assertTrue(languageMatchesPreference("hbs-srp", "sr"))
        assertTrue(languageMatchesPreference("ms-ind", "id"))
        assertTrue(SubtitleLanguageMatching.matchesLanguageCode("nb-NO", "no"))
    }
}
