package utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtils {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public static String calculateDeliveryDate(String dateOption) {
        LocalDate currentDate = LocalDate.now();

        switch (dateOption) {
            case "завтра":
                return currentDate.plusDays(1).format(FORMATTER);
            case "через неделю":
                return currentDate.plusWeeks(1).format(FORMATTER);
            default:
                return currentDate.format(FORMATTER);
        }
    }
}