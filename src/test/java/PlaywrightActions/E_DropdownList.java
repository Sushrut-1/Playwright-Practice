package PlaywrightActions;

import java.util.ArrayList;
import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.ElementHandle;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.SelectOption;

public class E_DropdownList

{
	public static void main(String[] args) throws InterruptedException {
		
		Playwright playwright = Playwright.create();
		ArrayList<String> arguments = new ArrayList<>();
		arguments.add("--start-maximized");
		Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setChannel("chrome").setHeadless(false).setArgs(arguments));
		BrowserContext context = browser.newContext(new Browser.NewContextOptions().setViewportSize(null));
		
		Page page = context.newPage();
		
		page.navigate("https://www.facebook.com/");
		System.out.println(page.title());
		
		Locator createAccBtn = page.locator("//a[@aria-label='Create new account' or contains(text(),'Create new account')]");

		createAccBtn.click();
		
		
		
		page.waitForLoadState(LoadState.NETWORKIDLE);
		
		//Select by value or Text
		Locator daydrp=page.locator("#day");
		daydrp.selectOption("21");
		
		//Select by value
		Locator monthdrp=page.locator("#month");
		monthdrp.selectOption(new SelectOption().setValue("5"));
		
		//Select By Text
		Locator yeardrp=page.locator("#year");
		yeardrp.selectOption(new SelectOption().setLabel("2006"));
		
		page.navigate("https://www.hdfcbank.com/");
		
		//Without Select Tag
		Locator selectproductdrp= page.locator("//a[contains(text(),'Select Product Type')]");
		selectproductdrp.click();
		Locator selectprddrpoptions=page.locator("//ul[contains(@class,'dropdown1')]//li");
		for(int i=0;i<selectprddrpoptions.count();i++)
		{
			String opttxt=selectprddrpoptions.nth(i).innerText().trim();
			if(opttxt.equalsIgnoreCase("Loans"))
			{
				selectprddrpoptions.nth(i).click();
			}
		}
		
		
		List<ElementHandle> values=page.querySelectorAll("//ul[contains(@class,'dropdown2')]//li");
		Locator selprtdrp=page.locator("//a[text()=\"Select Product\"]");
		selprtdrp.click();
		int count=values.size();
		
		System.out.println(count);
		
		for(ElementHandle value: values)
		{
			String val=value.innerText().trim();
			if(val.equalsIgnoreCase("Home Loan"))
			{
				value.click();
			}
			
		}
		
		
		Thread.sleep(2000);

	}
}
