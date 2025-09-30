import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class DataFunctions {

	public static void main(String[] args) {
//		Date date=new Date();
//		System.out.println(date);
//		System.out.println(date.getDay());
//		System.out.println(date.getMonth());
//		System.out.println(date.getYear());
		
//		LocalDate date=LocalDate.now();
//		System.out.println(date);
//		DayOfWeek dayOfWeek=date.getDayOfWeek();
//		System.out.println("Day of Week :- "+dayOfWeek);
//		System.out.println("Day Number :- "+dayOfWeek.getValue());
//		System.out.println("Month :- "+date.getMonth());
//		System.out.println("Month Number :- "+date.getMonthValue());
//		System.out.println("Year :- "+date.getYear());
		
//		LocalTime time=LocalTime.now();
//		System.out.println("Hour :- "+time.getHour());
//		System.out.println("Minute :- "+time.getMinute());
//		System.out.println("Second :- "+time.getSecond());
//		String formatted=time.format(DateTimeFormatter.ofPattern("HH-mm-ss"));
//		System.out.println(formatted);
		
		LocalDateTime ldt=LocalDateTime.now();
		System.out.println("Month :- "+ldt.getDayOfWeek());
		System.out.println("Month :- "+ldt.getMonth());
		System.out.println("Month :- "+ldt.getYear());		
		
	}

}
