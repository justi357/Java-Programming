import java.time.LocalTime;
public class Q24{
    public static void main(String[] args){
        LocalTime time=LocalTime.now();
        System.out.printf("%02d:%02d:%02d", time.getHour(), time.getMinute(), time.getSecond());
    }
}