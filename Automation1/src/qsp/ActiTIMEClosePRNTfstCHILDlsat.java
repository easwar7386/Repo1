package qsp;

import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActiTIMEClosePRNTfstCHILDlsat {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver=new ChromeDriver();
		driver.get("http://localhost/login.do");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.findElement(By.id("username")).sendKeys("admin");
		driver.findElement(By.name("pwd")).sendKeys("manager");
		driver.findElement(By.xpath("//div[text()='Login ']")).click();


		driver.findElement(By.xpath("(//div[contains(@class,'popup_menu_label')])[3]")).click();
		driver.findElement(By.linkText("About your actiTIME")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Read License Agreement")).click();

		Thread.sleep(1000);

		Set<String> wh = driver.getWindowHandles();

 
		Iterator<String> i=wh.iterator();
		String prt=i.next();
		// String ch=i.next();

		driver.switchTo().window(prt);
		//Thread.sleep(1000);
		driver.close();

		while(i.hasNext())
		{
			String ch=i.next();
			driver.switchTo().window(ch);
			//Thread.sleep(2000);
			List<WebElement> e = driver.findElements(By.xpath("//h2"));

			Iterator<WebElement> i1=e.listIterator();

			while(i1.hasNext())
			{
				String hd = i1.next().getText();
				System.out.println(hd);
			} 
			driver.close();
		}
	}
}

