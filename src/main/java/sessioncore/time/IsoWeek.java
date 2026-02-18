package sessioncore.time;

import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.temporal.WeekFields;
import java.util.regex.Pattern;

public class IsoWeek {

    private static final Pattern ISO_WEEK_PATTERN = Pattern.compile("\\d{4}-W(0[1-9]|[1-4][0-9]|5[0-3])");

    private final int year;
    private final int week;

    public IsoWeek(int year_, int week_){
        this.week = week_;
        this.year = year_;
    }

    public int getWeek(){ return this.week; }
    public int getYear(){ return this.year; }

    public static @NotNull IsoWeek now() {
        ZonedDateTime now = ZonedDateTime.now(ZoneId.of("America/Bogota"));
        WeekFields iso = WeekFields.ISO;

        int week = now.get(iso.weekOfWeekBasedYear());
        int year = now.get(iso.weekBasedYear());

        return new IsoWeek(year, week);
    }

    @Contract("_ -> new")
    public static @NotNull IsoWeek from(LocalDate date){

        WeekFields iso = WeekFields.ISO;

        int week = date.get(iso.weekOfWeekBasedYear());
        int year = date.get(iso.weekBasedYear());

        return new IsoWeek(year, week);

    }

    @Override
    public String toString(){
        return String.format("%d-W%02d", year, week);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof IsoWeek other)) return false;
        return year == other.year && week == other.week;
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(year, week);
    }

    public static boolean isValid(String s) {
        return s != null && ISO_WEEK_PATTERN.matcher(s).matches();
    }

    public static IsoWeek parse(String s) {
        if (!isValid(s)) {
            throw new IllegalArgumentException("Invalid ISO week: " + s);
        }

        int year = Integer.parseInt(s.substring(0, 4));
        int week = Integer.parseInt(s.substring(6, 8));

        return new IsoWeek(year, week);
    }


}
