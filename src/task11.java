
import java.util.*;
import java.time.*;
import java.time.temporal.ChronoUnit;

class Date implements Comparable<Date> {
    int day, month, year;

    Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    boolean isValidDate() {
        try {
            LocalDate.of(year, month, day);
            return true;
        } catch (DateTimeException e) {
            return false;
        }
    }

    boolean updateDate(int d, int m, int y) {
        Date temp = new Date(d, m, y);

        if (temp.isValidDate()) {
            day = d;
            month = m;
            year = y;
            return true;
        }

        return false;
    }

    String getDayOfWeek() {
        if (!isValidDate()) {
            return "Invalid date";
        }

        return LocalDate.of(year, month, day)
                .getDayOfWeek().toString();
    }

    long calculateDifference(Date otherDate) {
        if (!isValidDate() || !otherDate.isValidDate()) {
            throw new IllegalArgumentException("Invalid date");
        }

        LocalDate d1 = LocalDate.of(year, month, day);
        LocalDate d2 = LocalDate.of(
                otherDate.year,
                otherDate.month,
                otherDate.day
        );

        return Math.abs(ChronoUnit.DAYS.between(d1, d2));
    }

    void printDate() {
        if (!isValidDate()) {
            System.out.println("Invalid date");
            return;
        }

        System.out.println(
                LocalDate.of(year, month, day)
                        .format(java.time.format.DateTimeFormatter
                                .ofPattern("MMMM d, yyyy",
                                        Locale.ENGLISH))
        );
    }

    @Override
    public int compareTo(Date other) {
        if (year != other.year) {
            return Integer.compare(year, other.year);
        }

        if (month != other.month) {
            return Integer.compare(month, other.month);
        }

        return Integer.compare(day, other.day);
    }
}

public class Main {
    public static void main(String[] args) {

        Date d1 = new Date(1, 1, 2023);
        Date d2 = new Date(29, 2, 2024);
        Date d3 = new Date(31, 2, 2023);

        System.out.println("Date 1:");
        d1.printDate();

        System.out.println("Date 2:");
        d2.printDate();

        System.out.println("Date 3:");
        d3.printDate();

        System.out.println("Day of week: " +
                d1.getDayOfWeek());

        System.out.println("Difference: " +
                d1.calculateDifference(d2) + " days");

        System.out.println("Updating date:");

        if (d1.updateDate(15, 5, 2025)) {
            d1.printDate();
        } else {
            System.out.println("Invalid date!");
        }

        ArrayList<Date> dates = new ArrayList<>();

        dates.add(new Date(10, 5, 2024));
        dates.add(new Date(1, 1, 2022));
        dates.add(new Date(15, 8, 2023));
        dates.add(new Date(20, 3, 2021));

        Collections.sort(dates);

        System.out.println("Sorted dates:");

        for (Date d : dates) {
            d.printDate();
        }
    }
}
