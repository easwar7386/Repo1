package qsp;

import org.openqa.selenium.chrome.ChromeDriver;

public class Demo {
	public static void main(String[] args) {
		
		ChromeDriver driver=new ChromeDriver();
		
		//EdgeDriver driver=new EdgeDriver();
		driver.get("https://www.instagram.com");
		String tittle=driver.getTitle();
		System.out.println(tittle);
		driver.close();
		
	}

}
