package com.sheconnect.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class ReferenceIdGenerator {

    public static String generateReferenceId() {
        String prefix = "SCF";

        String datePart = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));

        int randomNumber = new Random().nextInt(900) + 100;

        return prefix + datePart + randomNumber;
    }
}