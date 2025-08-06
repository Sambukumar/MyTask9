package task9;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Q1_Firefox {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver=new FirefoxDriver();

		//driver.get("https://www.google.com/");

		driver.manage().window().maximize();
		
		//We can launch the url using get method as it is mentioned to use navigate mentod to launch the url using navigate mentod
		driver.navigate().to("https://www.google.com/");
		
		System.out.println("The URL is "+ driver.getCurrentUrl());
		
		//refreshing the page
		
		driver.navigate().refresh();
		
		//closing the browser
		driver.close();
		

	}

}
