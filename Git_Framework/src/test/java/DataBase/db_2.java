package DataBase;
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.sql.ResultSet;
	import java.sql.Statement;
	import java.time.Duration;
	import java.util.HashMap;
	import java.util.Map;
	import java.util.Random;

	import org.openqa.selenium.By;
	import org.openqa.selenium.Keys;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.chrome.ChromeOptions;
	import org.openqa.selenium.support.ui.Select;

	import com.mysql.cj.jdbc.Driver;
	public class db_2 {
//	public class VerifyProjectInBackend_NinzaHrm {
		public static void main(String[] args) throws Exception {
			// 0. Launched browser
			final Map<String, Object> chromePrefs = new HashMap<>();
			chromePrefs.put("credentials_enable_service", false);
			chromePrefs.put("profile.password_manager_enabled", false);
			chromePrefs.put("profile.password_manager_leak_detection", false); // <======== This is the important one

			final ChromeOptions chromeOptions = new ChromeOptions();
			chromeOptions.setExperimentalOption("prefs", chromePrefs);

			WebDriver driver = new ChromeDriver(chromeOptions);
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

			// 1. Navigate to application
			driver.get("http://49.249.29.4:8091/");

			// 2. Login to application
			driver.findElement(By.id("username")).clear();
			driver.findElement(By.id("username")).sendKeys("rmgyantra");

			driver.findElement(By.id("inputPassword")).clear();
			driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999", Keys.ENTER);

			// 3. Adding project
			driver.findElement(By.linkText("Projects")).click();

			driver.findElement(By.xpath("//button[@class='btn btn-success']")).click();

			driver.findElement(By.name("projectName")).clear();
			Random r = new Random();
			String pname = "asda" + r.nextInt();
			driver.findElement(By.name("projectName")).sendKeys(pname);
			driver.findElement(By.name("createdBy")).clear();
			driver.findElement(By.name("createdBy")).sendKeys("Malli");

			Select status = new Select(driver
					.findElement(By.xpath("//label[text()='Project Status* ']/following-sibling::select[@name='status']")));
			status.selectByIndex(2);

			driver.findElement(By.xpath("//input[@value='Add Project']")).click();

			// 0. Closing browser
			Thread.sleep(10000);
			driver.quit();

			// 4. database connection
			Driver d = new Driver();

			DriverManager.registerDriver(d);
			Connection con = DriverManager.getConnection("jdbc:mysql://49.249.29.4:3307/ninza_hrm", "root@%", "root");

			Statement statement = con.createStatement();
			String q = "select * from project;";
			ResultSet data = statement.executeQuery(q);
			// System.out.println("Row size:" + data.getFetchSize());
			boolean flag = false;
			while (data.next()) {
				if (data.getString("project_name").equals(pname)) {
					System.out.println("Project with " + pname + " is created successfully🙌🙌");
					flag = true;
					break;
				}
			}
			if (flag == false)
				System.out.println("Project with " + pname + " is not created 😑😑");
		}
	}


