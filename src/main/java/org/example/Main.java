package org.example;

public class FcGoaFixtures {
    public static void main(String[] args) {
        // Simple array of upcoming fixtures (date vs opponent)
        String[][] fixtures = {
                {"2026-02-26", "vs Sporting Club Delhi"},
                {"2026-03-05", "at SC East Bengal"},
                {"2026-03-16", "at Punjab FC"},
                {"2026-03-22", "at Chennaiyin FC"},
                {"2026-04-04", "vs Bengaluru FC"},
                {"2026-04-10", "vs Odisha FC"},
                {"2026-04-18", "vs Mumbai City FC"},
                {"2026-04-24", "at NorthEast United FC"},
                {"2026-05-01", "at Jamshedpur FC"},
                {"2026-05-09", "vs Mohun Bagan SG"}
        };

        // Print title
        System.out.println("📅 FC Goa Upcoming Fixtures:");

        // Loop through and print each fixture
        for (String[] match : fixtures) {
            String date = match[0];
            String opponent = match[1];
            System.out.println(date + " — " + opponent);
        }
    }
}