import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
public class Main {
    public static void main(String[] args){

        //How to work with DATES & TIMES using Java
        //(LocalDate, LocalTime, LocalDateTime, UTC timestamp)

        //date
        LocalDate date = LocalDate.now();
        System.out.println(date);

        //time
        LocalTime time = LocalTime.now();
        System.out.println(time);

        //datetime
        LocalDateTime dateTime = LocalDateTime.now();
        System.out.println(dateTime);

        //utctimestamp
        Instant instant = Instant.now();
        System.out.println(instant);

        //custom format
        LocalDateTime dateTimeCustom = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy HH:mm:ss");
        String newDateTime = dateTimeCustom.format(formatter);
        System.out.println(newDateTime);

        //customDateTimeObject
        LocalDateTime dateTime1 = LocalDateTime.of(2024, 12, 25, 12, 0, 0);
        LocalDateTime dateTime2 = LocalDateTime.of(2025, 1, 1, 0, 0, 0);
        System.out.println(dateTime1);
        System.out.println(dateTime2);

        //compare dates
        if(dateTime1.isBefore(dateTime2)){
            System.out.println(dateTime1 + " is earlier than " + dateTime2);
        }else if (dateTime1.isAfter(dateTime2)){
            System.out.println(dateTime1 + " is after " + dateTime2);
        }else if(dateTime1.isEqual(dateTime2)){
            System.out.println(dateTime1 + " is equal to " + dateTime2); //good for alarm clocks
        }


    }
}