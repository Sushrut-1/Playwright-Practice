package PlaywrightActions;

import java.util.ArrayList;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class D_Locator {
	
	public static void main(String[] args) {
		
		
		Playwright playwright = Playwright.create();
		ArrayList<String> arguments = new ArrayList<>();
		arguments.add("--start-maximized");
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false).setArgs(arguments));
		BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
		
		Page page = context.newPage();
		
		page.navigate("https://www.automationexercise.com/");
		System.out.println(page.title());
		
		Locator HomePg_Signuplink=page.locator("//a[contains(text(), 'Signup / Login')]");
		HomePg_Signuplink.click();
		
		page.close();
		
		playwright.close();
		
	}

}
