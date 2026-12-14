package java_hm_10.Task_3;
import java.time.LocalDateTime;
import java.time.DayOfWeek;

public class main {
    public static boolean isWeekend(LocalDateTime dateTime){
        DayOfWeek day = dateTime.getDayOfWeek();
        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }

    public static void main(String[] args) {
        LocalDateTime dateTime = LocalDateTime.of(2026, 12,14,15,40);
        System.out.println(isWeekend(dateTime));
    }
}
