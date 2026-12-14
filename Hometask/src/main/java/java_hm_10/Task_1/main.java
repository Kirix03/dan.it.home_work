package java_hm_10.Task_1;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class main {
    public static  void printCurrentDateTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println(now.format(formatter));
    }


    public static void main(String[] args) {
        printCurrentDateTime();
    }
}
