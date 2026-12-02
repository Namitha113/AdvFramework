package generic.Webdriverutility;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriverUtility {

	public void waitForPageToLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}
	
	public void WaitForElementPresent(WebDriver driver,WebElement element) {
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
	}
	
	//public void switchNewBrowserTab(WebDriver driver,String partialUrl) {
	//	Set<String>set=driver.getWindowHandles();
//		Iterator <String> it=set.iterator();
//		
//		while(it.hasNext()) {
//		String windowID=it.next();
//			driver.switchTo().window(windowID);
//			
//			String actUr=driver.getCurrentUrl();
//			if(actUrl.contains(partialURL)) {
//				break;
//				
//			}
//		}
	public void switchToChildWindow(WebDriver driver) {
	    String parentWindow = driver.getWindowHandle();

	    for (String window : driver.getWindowHandles()) {
	        if (!window.equals(parentWindow)) {
	            driver.switchTo().window(window);
	            break;
	        }
	    }
	}
	
    public void switchToParentWindow(WebDriver driver,String parentWindow) {
    	
		driver.switchTo().window(parentWindow);
    }

	
	public void switchtoFrame(WebDriver driver,int index) {
		driver.switchTo().frame(index);
		}
	public void switchtoFrame(WebDriver driver,String nameID) {
		driver.switchTo().frame(nameID);
		}
	public void switchtoFrame(WebDriver driver,WebElement element) {
		driver.switchTo().frame(element);
		}
	
	public void switchtoAlertAndAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
		}
	public void switchtoAlertAndDismiss(WebDriver driver) {
		driver.switchTo().alert().dismiss();
		}
	public void Select(WebElement element,String text) {
		Select s=new Select(element);
		s.selectByVisibleText(text);
		}
	public void Select(WebElement element,int index) {
		Select s=new Select(element);
		s.selectByIndex(index);
		}
	
	public void moousemoveOnElement(WebDriver driver,WebElement element) {
		Actions a=new Actions(driver);
		a.moveToElement(element).perform();
		}
	public void doubleclick(WebDriver driver,WebElement element) {
		Actions a=new Actions(driver);
		a.doubleClick(element).perform();
		}
}
