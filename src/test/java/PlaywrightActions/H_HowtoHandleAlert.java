package PlaywrightActions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class H_HowtoHandleAlert {
	
	public static void main(String[] args) {
		
		//A. Launch Browser
		Playwright playwright=Playwright.create();
		
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
		//Maximize Browser
		BrowserContext context=browser.newContext(new Browser.NewContextOptions().setViewportSize(1000,607));
		
		Page page=context.newPage();
		
		page.navigate("https://mail.rediff.com/cgi-bin/login.cgi");



		page.onDialog(dialog -> {



		try {

		Thread.sleep(2000);

		} catch (InterruptedException e) {

		// TODO Auto-generated catch block

		e.printStackTrace();

		}


		dialog.accept();



		System.out.println(dialog.message());

		});




		page.locator("[type='submit']").click();


		try {

		Thread.sleep(2000);

		} catch (InterruptedException e) {

		// TODO Auto-generated catch block

		e.printStackTrace();

		}


		page.close();

		browser.close();

		playwright.close();
				
	}
	

}
