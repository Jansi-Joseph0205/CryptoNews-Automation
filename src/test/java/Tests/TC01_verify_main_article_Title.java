package Tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import org.testng.Assert;

import org.testng.annotations.Test;

import TestComponents.BaseClass;
import cryptonews.PageObjectModel.ArticlePage;

public class TC01_verify_main_article_Title  extends BaseClass{
	
	@Test(groups = {"smoke"})
	public void verify_main_article_Title() {
		 boolean titleDisplayed = articlePage.isArticleTitleDisplayed();
	       // System.out.println("Title displayed: " + titleDisplayed);
	        Assert.assertTrue(titleDisplayed, "Article title is not displayed!");

		
		
	}
	
	 
	
	

}
