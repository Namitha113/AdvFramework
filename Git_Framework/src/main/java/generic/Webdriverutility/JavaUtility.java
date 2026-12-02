package generic.Webdriverutility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
	public int getRandomNumber() {
		Random r=new Random();
		int randomNumber=r.nextInt(5000);
		return randomNumber;
	}
    
	public String getSystemDateYYYYDDMM() {
		Date d=new Date();
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		String date=sdf.format(d);
		return date;
	}
	
	public String getRequiredDateYYYYDDMM(int days) {
		Date d=new Date();
		SimpleDateFormat sdf=new SimpleDateFormat("yyyy-MM-dd");
		
		Calendar cal=Calendar.getInstance();
		cal.setTime(d);
		cal.add(Calendar.DAY_OF_MONTH, days);
		String reqdate=sdf.format(cal.getTime());
		return reqdate;
	}
	
	
	
	
	
}
