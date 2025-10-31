package cryptonews.AbstractClass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AbstractClass {
	
	WebDriver driver;

	public AbstractClass(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
		
	}
	
	/*
	 * public void WaitforWebElementToAppear(WebElement FindBy) { WebDriverWait
	 * wait= new WebDriverWait(driver,Duration.ofSeconds(10));
	 * wait.until(ExpectedConditions.visibilityOf(FindBy)); }
	 */
	
	public void WaitforWebElementToAppear(WebElement element, int timeoutSeconds) {
	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutSeconds));
	    wait.until(ExpectedConditions.visibilityOf(element));
	}
	


}
