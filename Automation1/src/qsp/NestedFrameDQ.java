package qsp;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NestedFrameDQ {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
//		driver.get("https://demoapps.qspiders.com/");
		driver.get("https://demoapps.qspiders.com/ui/frames/nested?sublist=1");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(0));
		String mail_id = driver.findElement(By.xpath("(//p[@class='para'])[1]")).getText();
		//System.out.println(mail_id);
		
		//WebElement prnt = driver.findElement(By.tagName("iframe"));
	     driver.switchTo().frame(0);
	     
	   //  driver.switchTo().frame(0);
	     driver.findElement(By.id("email")).sendKeys(mail_id);
	    
	       
	     driver.switchTo().parentFrame();
	     String pwd = driver.findElement(By.xpath("(//p[@class='para'])[2]")).getText();
	    // System.out.println(pwd);
	     
	     driver.switchTo().frame(0);
	     driver.findElement(By.id("password")).sendKeys(pwd);
	     
	     driver.switchTo().parentFrame();
	    String crm= driver.findElement(By.xpath("(//p[@class='para'])[3]")).getText();
	    //System.out.println(crm);
	    
	    driver.switchTo().frame(0);
	    driver.findElement(By.id("confirm-password")).sendKeys(crm);
	    
	    driver.findElement(By.id("submitButton")).click();
	   // Thread.sleep(1000);
	    
	    driver.switchTo().defaultContent();
	    
	    wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[text()='Sign up successful!']")));
	    
	   boolean msg = driver.findElement(By.xpath("//div[text()='Sign up successful!']")).isDisplayed();
	     
	   //Thread.sleep(5000);
	    if(msg)
	    {
	    	System.out.println("mgs is displayed");
	    }
	    else
	    {
	    	System.out.println("mgs is not displayed");
	    }   
	    driver.quit();
	}

}
