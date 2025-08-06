package task9;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Q2_Chrome_Demoblaze {

	public static void main(String[] args) {


		WebDriver driver=new ChromeDriver();

		driver.manage().window().maximize();

		//We can launch the url using get method as it is mentioned to use navigate mentod to launch the url using navigate mentod
		driver.navigate().to("https://www.demoblaze.com/");
		
		String expectedTitle= "STORE";
		String actualTitle= driver.getTitle();
		
		//Equal ignore case is not sued as it specifically mentioned to check the title as STORE
		if(expectedTitle.equals(actualTitle))
		{
			System.out.println("Page landed on correct website");
		}
		else 
		{
			System.out.println("Page landed on correct website");
		}
		
		driver.close();

	}

}
