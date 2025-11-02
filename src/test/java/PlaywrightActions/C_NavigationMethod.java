package PlaywrightActions;

import java.util.ArrayList;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class C_NavigationMethod {
	
	public static void main(String[] args) throws InterruptedException {
		
		Playwright playwright = Playwright.create();
		ArrayList<String> arguments = new ArrayList<>();
		arguments.add("--start-maximized");
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false).setArgs(arguments));
		BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
		
		Page page = context.newPage();
		
		page.navigate("https://whatismyviewport.com/");
		System.out.println(page.title());
		
		page.navigate("https://www.automationexercise.com/");
		System.out.println(page.title());
		
		page.goBack();
		Thread.sleep(2000);
		
		page.reload();
		
		page.goForward();
		Thread.sleep(2000);
		page.close();
		
		playwright.close();
	}

}
