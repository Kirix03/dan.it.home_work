package java_hm_10.Task_5;
import java.time.LocalDateTime;
import java.time.Duration;

public class main {
    public static String calculateDifference(LocalDateTime start, LocalDateTime end){
        Duration duration = Duration.between(start, end);

        long days = duration.toDays();
        long hours = duration.toHours() %24;
        long minutes = duration.toMinutes() %60;

        return days + " days," + hours + " hours," + minutes + " minutes";
    }

    public static void main(String[] args) {
        LocalDateTime start = LocalDateTime.of(2026,12,14,15,35);
        LocalDateTime end = LocalDateTime.of(2026,12,17,19,54);

        System.out.println(calculateDifference(start, end));
}
}


