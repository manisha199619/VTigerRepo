package genericutillity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	/**
	 * This is generic method to fetch calendar details for the given pattern
	 * @param pattern
	 * @return 
	 * @return
	 */
	public String getCalendarDetails(String pattern)
	{
	Calendar cal=Calendar.getInstance();
	Date d=cal.getTime();
	SimpleDateFormat sdf=new SimpleDateFormat(pattern);
	String value=sdf.format(d);
	return value ;
	}
	/**
	 * This is generic method to generate random number for the given boundry
	 * @param bound
	 * @return
	 */
	public int generateRandomNumbers(int bound)
	{
		Random r=new Random();
		int number=r.nextInt(bound);
		return number;
		
	}

}
