package testCases;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LoginPageTest {
	
	public static void main(String[] args) {
		
		// Server Start
		
		Playwright playwright =  Playwright.create();
		
		LaunchOptions lp = new LaunchOptions();
	//	lp.setChannel("chrome");
		lp.setHeadless(false);
		
		// to run on safari browser
		Browser browser = playwright.webkit().launch(lp); // we need to delete  lp.setChannel("chrome");
		
	//	Browser browser = playwright.chromium().launch(lp);
		BrowserContext browser_Context1 =  browser.newContext();
		Page page = browser_Context1.newPage();
		page.setDefaultTimeout(60000);
		page.navigate("https://atcat-test-eu.accenture.com/");
		System.out.println("Page Title: " + page.title());
		playwright.close();
		
	}

}
