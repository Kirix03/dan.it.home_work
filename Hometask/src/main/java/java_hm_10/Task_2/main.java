package java_hm_10.Task_2;
import java.time.LocalDateTime;

public class main {
    public static LocalDateTime calcelateFutureDataTime(LocalDateTime dateTime, int days, int hours){
        return dateTime.plusDays(days).plusHours(hours);
    }

    public static void main(String[] args) {
        LocalDateTime dateTime = LocalDateTime.of(2026, 12, 14, 15,22);
        LocalDateTime result = calcelateFutureDataTime(dateTime,19,7);
        System.out.println(result);
    }
}
