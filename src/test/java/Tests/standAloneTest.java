package Tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class standAloneTest {

	public static void main(String[] args) {
		
		
		WebDriver driver = new ChromeDriver();	
		driver.get("https://cryptonews.com/news/virginia-senate-committee-proposes-annual-funding-for-crypto-co\r\n"
				+ "mmission.htm");	
		
		
	WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(5));
		
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1[class='aside-news-top-list__title']")));
		String title = driver.findElement(By.cssSelector("h1[class='aside-news-top-list__title']")).getText();
		System.out.println(title);

	}

}
