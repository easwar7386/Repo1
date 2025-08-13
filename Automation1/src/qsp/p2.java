package qsp;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class p2 {
	public static void main(String[] args) throws InterruptedException
	{
		
		ChromeDriver driver=new ChromeDriver();
		P1.testA(driver);
		
		EdgeDriver driver1=new EdgeDriver();
		P1.testA(driver);
	}

}
