package task9;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Q3_Chrome_Wiki {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver=new ChromeDriver();
		//Actions actions = new Actions(driver);

		driver.manage().window().maximize();

		//We can launch the url using get method as it is mentioned to use navigate method to launch the url using navigate method
		driver.navigate().to("https://www.wikipedia.org/");
		
		WebElement searchbox= driver.findElement(By.xpath("//input[@name='search']"));
		searchbox.sendKeys("Artificial intelligence"+ Keys.ENTER);
		
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait for History link to be visible and type text
        WebElement HistoryLink = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.linkText("History"))
        );
        
        
        HistoryLink.click();
        
		
		//Printing the title
		System.out.println("Title is "+driver.getTitle());
		
		//driver.close() is not used as it is not mentioned to close
		

	}

}
