package testCases;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

public class TestPage {

	public static void main(String[] args) {
		

		try (Playwright playwright = Playwright.create()) {
		      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions()
		        .setHeadless(false));
		      BrowserContext context = browser.newContext();
		      Page page = context.newPage();
		      page.navigate("https://atcat-test-eu.accenture.com/");
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login Type NON-SSO")).click();
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Login Type SSO")).click();
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter client name")).click();
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter client name")).press("CapsLock");
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter client name")).fill("ATCAT");
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Enterprise Login")).click();
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your email, phone, or")).click();
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your email, phone, or")).fill("PRIYANSHU.C.KUMAR@");
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your email, phone, or")).press("CapsLock");
		      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your email, phone, or")).fill("PRIYANSHU.C.KUMAR@accenture.com");
		      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
		      
		      
		    }
		
		
		
	}

}
