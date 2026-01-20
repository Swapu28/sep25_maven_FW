package utility;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class TimeDateUtility {
	public static String getTimeStamp() {
		String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMyyyy_HH:mm:ss"));
		String finalTimeStamp = timeStamp + "_" + getRandomLowerChar() + getRandomUpperChar();
		System.out.println(finalTimeStamp);
		return finalTimeStamp;
	}
	
	private static char getRandomLowerChar() {
		Random random = new Random();
		char ch = (char)(random.nextInt(26)+'a');
		return ch;
	}
	
	private static char getRandomUpperChar() {
		Random random = new Random();
		char ch = (char)(random.nextInt(26)+'A');
		return ch;
	}
	
	public static void main(String[] args) {
		//LocalDateTime now = LocalDateTime.now();
		//System.out.println(now);
		
		//String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("ddMMyyyy_HH:mm:ss"));
		//System.out.println(date);
		
//		Random random = new Random();
//		char ch = (char)(random.nextInt(26)+97);
//		System.out.println(ch);
//		System.out.println(random.nextInt(26));
//		System.out.println(random.nextInt(26));
//		System.out.println(random.nextInt(26));
//		System.out.println(random.nextInt(26));
//		System.out.println(random.nextInt(26));
		
		getTimeStamp();
		getTimeStamp();
		getTimeStamp();
		getTimeStamp();
		getTimeStamp();
		getTimeStamp();
		
	}

}
