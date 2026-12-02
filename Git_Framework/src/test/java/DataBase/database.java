package DataBase;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.mysql.cj.jdbc.Driver;
import com.mysql.cj.protocol.Resultset;


public class database {

	public static void main(String[] args) throws Throwable {
		
		final Map<String, Object> chromePrefs = new HashMap<>();
		chromePrefs.put("credentials_enable_service", false);
		chromePrefs.put("profile.password_manager_enabled", false);
		chromePrefs.put("profile.password_manager_leak_detection", false); // <======== This is the important one

		final ChromeOptions chromeOptions = new ChromeOptions();
		chromeOptions.setExperimentalOption("prefs", chromePrefs);

		WebDriver driver = new ChromeDriver(chromeOptions);

		driver.manage().window().maximize();
		driver.get("http://49.249.29.4:8091/dashboard/projects");
		
		driver.findElement(By.id("username")).sendKeys("rmgyantra");
		driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
		driver.findElement(By.xpath("//button[text()='Sign in']")).click();
		
		
		
		
		Driver d=new Driver();
		//register connection
		DriverManager.registerDriver(d);
		Connection con=DriverManager.getConnection("jbc:mysql://49.249.29.4.3307/ninza-hrm","root@%","root");
		//execute the statement
	
	}
			
		}
		
		
		
	


