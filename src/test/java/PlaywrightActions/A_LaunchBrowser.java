package PlaywrightActions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class A_LaunchBrowser 

{
	public static void main(String[] args) 
	{
		//A. Launch Browser
		Playwright playwright=Playwright.create();
		
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
		//Maximize Browser
		BrowserContext context=browser.newContext(new Browser.NewContextOptions().setViewportSize(1000,607));
		
		Page page=context.newPage();
		
		page.navigate("https://www.automationexercise.com/");
		
		
		
		System.out.println(page.title());
		
		page.close();
		
		playwright.close();
		
	}

}
