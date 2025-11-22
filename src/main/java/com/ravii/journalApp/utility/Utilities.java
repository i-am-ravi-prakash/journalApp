package com.ravii.journalApp.utility;

import java.util.UUID;

public class Utilities {

    public static long generateLongID(){
        return UUID.randomUUID().getLeastSignificantBits() & Long.MAX_VALUE;
    }
}
