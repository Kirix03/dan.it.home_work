package java_hm_10.Task_4;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static String formatDateTime(LocalDateTime dateTime,String pattern){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return dateTime.format(formatter);
    }

    public static void main(String[] args) {
        LocalDateTime dateTime = LocalDateTime.now();
        String result = formatDateTime(dateTime, "dd-MM-yyyy HH:mm");
        System.out.println(result);
    }
}
