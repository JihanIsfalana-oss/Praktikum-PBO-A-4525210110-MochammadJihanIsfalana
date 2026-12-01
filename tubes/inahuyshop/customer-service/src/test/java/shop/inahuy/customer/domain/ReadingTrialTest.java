package shop.inahuy.customer.domain;

import static org.junit.jupiter.api.Assertions.*;

import java.time.Instant;
import org.junit.jupiter.api.Test;

class ReadingTrialTest {

    private static final Instant START = Instant.parse("2026-11-26T00:00:00Z");

    @Test
    void trialIsActiveOnDayTwo() {
        ReadingTrial trial = new ReadingTrial(1L, 2L, START);
        assertTrue(trial.isActiveAt(Instant.parse("2026-11-28T00:00:00Z")));
    }

    @Test
    void trialExpiresAfterThreeDays() {
        ReadingTrial trial = new ReadingTrial(1L, 2L, START);
        assertFalse(trial.isActiveAt(Instant.parse("2026-11-29T00:00:00Z")));
        assertEquals(Instant.parse("2026-11-29T00:00:00Z"), trial.getExpiresAt());
    }
}