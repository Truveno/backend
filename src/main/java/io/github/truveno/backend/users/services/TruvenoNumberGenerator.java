package io.github.truveno.backend.users.services;

import java.security.SecureRandom;

import org.springframework.stereotype.Component;

@Component
class TruvenoNumberGenerator {

    private static final int[][] DAMM = {
        {0, 3, 1, 7, 5, 9, 8, 6, 4, 2},
        {7, 0, 9, 2, 1, 5, 4, 8, 6, 3},
        {4, 2, 0, 6, 8, 7, 1, 3, 5, 9},
        {1, 7, 5, 0, 9, 8, 3, 4, 2, 6},
        {6, 1, 2, 3, 0, 4, 5, 9, 7, 8},
        {3, 6, 7, 4, 2, 0, 9, 5, 8, 1},
        {5, 8, 6, 9, 7, 2, 0, 1, 3, 4},
        {8, 9, 4, 5, 3, 6, 2, 0, 1, 7},
        {9, 4, 3, 8, 6, 1, 7, 2, 0, 5},
        {2, 5, 8, 1, 4, 3, 6, 7, 9, 0}
    };

    private final SecureRandom random = new SecureRandom();

    String generate() {
        String base = String.format("%09d", random.nextInt(1_000_000_000));
        return base + checkDigit(base);
    }

    boolean isValid(String number) {
        return number != null && number.matches("[0-9]{10}") && checkDigit(number) == 0;
    }

    private int checkDigit(String digits) {
        int current = 0;
        for (char digit : digits.toCharArray()) {
            current = DAMM[current][digit - '0'];
        }
        return current;
    }
}