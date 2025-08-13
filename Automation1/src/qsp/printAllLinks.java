package qsp;

import java.util.List;
import java.util.Scanner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class printAllLinks {

	public static void main(String[] args) {
		System.out.println("Enter Url ");
		Scanner s=new Scanner(System.in);
		String url=s.nextLine();
		
		WebDriver d=new ChromeDriver();
		d.get(url);
		List<WebElement> allinks = d.findElements(By.xpath("//a"));
		
		int count=allinks.size();
		System.out.println(count);
		for(int i=0;i<count;i++)
		{
			String link = allinks.get(i).getText();
			System.out.println(link);
		}
		d.quit();

	}

}
