package PlaywrightActions;

import java.util.Arrays;
import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class G_CheckboxInputFeilds {
	
	public static void main(String[] args) {
		
		//A. Launch Browser
				Playwright playwright=Playwright.create();
				
				Browser browser=playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
				
				//Maximize Browser
				BrowserContext context=browser.newContext(new Browser.NewContextOptions().setViewportSize(1000,607));
				
				Page page=context.newPage();
				
				page.navigate("https://testautomationpractice.blogspot.com/");
				
				Locator checkbox=page.locator("//input[@type='checkbox']/following-sibling::label");
				
				List<String> itemsToSelect = Arrays.asList("Sunday", "Monday", "Friday");
				
				selectMultipleOptions(checkbox, itemsToSelect);
				
				
	}
	
	public static void selectMultipleOptions(Locator drp, List<String> optionsToSelect) {
	    int count = drp.count();
	    System.out.println("Total available options: " + count);

	    for (int i = 0; i < count; i++) {
	        String text = drp.nth(i).innerText().trim();

	        for (String option : optionsToSelect) {
	            if (text.equalsIgnoreCase(option)) {
	                drp.nth(i).check();;
	                System.out.println("✅ Selected option: " + option);
	                break; // move to next dropdown element
	            }
	        }
	    }
	}


}
