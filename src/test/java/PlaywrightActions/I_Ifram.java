package PlaywrightActions;



import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Frame;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class I_Ifram {

	public static void main(String[] args) 
	{
		//A. Launch Browser
		Playwright playwright=Playwright.create();
		
		Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
		//Maximize Browser
		BrowserContext context=browser.newContext(new Browser.NewContextOptions().setViewportSize(1080,607));
		
		Page page=context.newPage();
		
		page.navigate("https://demo.automationtesting.in/Frames.html");
		
		// Switch to Single Iframe tab
        page.click("//a[contains(text(),'Single Iframe')]");

        // Get the iframe locator
        page.frameLocator("//iframe[@id='singleframe']")
        .locator("//input[@type='text']")
        .fill("Hello from Playwright - frameLocator!");

     // Nested iframe example (Iframe within an Iframe tab)
        page.click("//a[contains(text(),'Iframe with in an Iframe')]");

        // Outer iframe has src 'MultipleFrames.html' — then inner iframe inside it
        page.frameLocator("//iframe[@src='MultipleFrames.html']")
            .frameLocator("iframe") // inner iframe
            .locator("//input[@type='text']")
            .fill("Hello from nested iframe!");

        System.out.println("✅ Typed inside nested iframe using chained frameLocator.");

        System.out.println("✅ Successfully typed inside single iframe.");
		
	}
}
