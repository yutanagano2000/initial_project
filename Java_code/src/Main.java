import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class Main{
    public static void main(String[] args) {
        System.out.println("Hello, I'm BOTAN!");
        
        // 今日の日付を表示
        String today = getTodayDate();
        System.out.println("今日の日付: " + today);
    }
    public static String getTodayDate(){
        LocalDate today = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");
        return today.format(formatter);
    }
}
