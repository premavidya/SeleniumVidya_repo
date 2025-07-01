package genericUtility;

import java.time.LocalDateTime;
import java.util.Random;
/**
 * @author Vidya
 */
public class JaveUtility {

	/**
	 * This method is used to capture current system date and time
	 * @return String
	 */
	public String getSystemTime()
	{
		return LocalDateTime.now().toString().replace(":","-");
	}
	
	/**
	 * This method returns random number within 1000
	 * @return int
	 */
	public int getRandomNumber()
	{
		Random ran = new Random();
		return ran.nextInt(1000);
	}
}
