import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class DateTime {
    public static void main(String[] args) {
        LocalDateTime d=LocalDateTime.of(2015,5,10,9,22,33);
        LocalDateTime now=LocalDateTime.now();

        Period p=Period.of(3,0,2);
        System.out.println(p);
        d=d.minus(p);
        DateTimeFormatter f=DateTimeFormatter.ofPattern("YYYY/MMMM/dd HH:mm");
        System.out.println(f.format(d));
    }
}
