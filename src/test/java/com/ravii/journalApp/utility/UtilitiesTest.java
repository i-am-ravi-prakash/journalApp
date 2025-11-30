package com.ravii.journalApp.utility;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class UtilitiesTest {

    @Test
    public void testGetCurrentDateTime() {
        Utilities utilities = new Utilities();
        assertNotNull(utilities.getCurrentDateTime());
    }
}