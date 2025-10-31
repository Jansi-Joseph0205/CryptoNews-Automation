package Tests;

import java.util.List;

import cryptonews.PageObjectModel.HeaderPage;
import TestComponents.BaseClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import TestComponents.BaseClass;
import cryptonews.PageObjectModel.HeaderPage;

public class TC03_verify_header_links extends BaseClass {

	  @Test(groups = {"smoke"})
	  public void verifyHeaderLinksAreValid() {
	        HeaderPage headerPage = new HeaderPage(driver);
	        List<String> urls = headerPage.getHeaderLinkURLs();

	        SoftAssert softAssert = new SoftAssert();

	        for (String url : urls) {
	            boolean valid = headerPage.isLinkValid(url);
	            if (!valid) {
	                System.out.println(url + " -> Broken");
	            } else {
	                System.out.println(url + " -> OK");
	            }
	            // Soft assertion: collects all failures
	            softAssert.assertTrue(valid, "Link is broken: " + url);
	        }

	        // Assert all collected failures
	        softAssert.assertAll();
	    }
	}
	
	

