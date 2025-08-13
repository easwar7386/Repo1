package qsp;

import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DropDownDOBFB {

	public static void main(String[] args) {
     
		Scanner s=new Scanner(System.in);
		String d1=s.nextLine();
		String m1=s.nextLine();
		int y1=s.nextInt();
		
		 WebDriver driver=new ChromeDriver();
		 driver.get("https://m.facebook.com/");
	     driver.findElement(By.linkText("Create new account")).click();
	     WebElement day = driver.findElement(By.id("day"));
	     WebElement month = driver.findElement(By.id("month"));
	     WebElement year = driver.findElement(By.id("year"));
	      
	     Select d=new Select(day);
	    	d.selectByVisibleText(d1);
	    	System.out.print(d.getFirstSelectedOption().getText()+" / ");
	    	
	    Select m=new Select(month);
	    m.selectByVisibleText(m1);
	    System.out.print(m.getFirstSelectedOption().getText()+" / ");
	    		
	    Select y=new Select(year);
	    y.selectByIndex(y1+1);
	    System.out.print(y.getFirstSelectedOption().getText());
	  	
	    driver.quit();
	}

}
