package cryptonews.PageObjectModel;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import cryptonews.AbstractClass.AbstractClass;

public class HeaderPage extends AbstractClass {

    public HeaderPage(WebDriver driver) {
        super(driver);
    }

    // Locate all header links
    @FindBy(css = "header a")  // adjust selector according to actual header links
    private List<WebElement> headerLinks;

    // Method to get URLs from WebElements
    public List<String> getHeaderLinkURLs() {
        return headerLinks.stream()
                .map(e -> e.getAttribute("href"))
                .filter(href -> href != null && !href.isEmpty())
                .collect(Collectors.toList());
    }

    // Method to check if a URL returns HTTP 200
    public boolean isLinkValid(String urlString) {
        try {
            HttpURLConnection connection = (HttpURLConnection) new URL(urlString).openConnection();
            connection.setRequestMethod("HEAD");
            connection.connect();
            int responseCode = connection.getResponseCode();
            return responseCode == 200;
        } catch (Exception e) {
            return false;
        }
    }

}