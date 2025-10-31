package cryptonews.PageObjectModel;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import cryptonews.AbstractClass.AbstractClass;

public class ArticlePage extends AbstractClass{

	WebDriver driver;
	public ArticlePage(WebDriver driver){
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
	/*
	 * @FindBy(css = "h1[class*='title']") WebElement Title;
	 */
	
	  // Robust XPath locator by text
    @FindBy(xpath = "//h1[contains(text(),'Virginia Senate Committee')]")
    WebElement Title;
    
    @FindBy(css = ".article-single__content.category_contents_details") 
	 WebElement articleBody;

		 
	 public void goTo() {
			driver.get("https://cryptonews.com/news/virginia-senate-committee-proposes-annual-funding-for-crypto-commission.htm");
		}
	 
	 
	   // Wait for the page to fully load (JS + DOM)
	    public void waitForPageToLoad() {
	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
	                .executeScript("return document.readyState").equals("complete"));
	    }
	    
	    
	    
	 
	 public boolean isArticleTitleDisplayed() {
		 WaitforWebElementToAppear(Title,20);
		 return Title.isDisplayed();
	 }
	 
	

	 public boolean isArticleBodyDisplayed() {
	     WaitforWebElementToAppear(articleBody, 10);
	     return articleBody.isDisplayed();
	 }
	
}
