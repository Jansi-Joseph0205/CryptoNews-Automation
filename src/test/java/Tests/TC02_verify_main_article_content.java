package Tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import org.testng.Assert;

import org.testng.annotations.Test;

import TestComponents.BaseClass;
import cryptonews.PageObjectModel.ArticlePage;

public class TC02_verify_main_article_content  extends BaseClass{
	
	
	
	  @Test(groups = {"smoke"})
	    public void verify_main_article_content_is_displayed() {
		  System.out.println("Starting test: Verify Main Article Content");
		    boolean isDisplayed = articlePage.isArticleBodyDisplayed();
		    Assert.assertTrue(isDisplayed, "Article content is not displayed");
		    System.out.println("Test passed: Article content is displayed successfully");
	    }
	
	
	

}
