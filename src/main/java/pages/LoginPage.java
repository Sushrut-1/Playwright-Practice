package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage {
	
	private Page page;
	
	private Locator username;
	private Locator password;
	private Locator Loginbutton;
	private Locator Logo;
	
	public LoginPage(Page page)
	{
		this.page=page;
		
		username=page.locator("//input[@id=\"user-name\"]");
		password=page.locator("//input[@id=\"password\"]");
		Loginbutton=page.locator("//input[@id=\"login-button\"]");
		Logo=page.locator("//div[@class=\"app_logo\"]");
	}
	
	public void EnterUsername(String u_name)
	{
		assertThat(username).hasAttribute("placeholder", "Username");
		username.fill(u_name);
	}
	
	public void EnterPassword(String password)
	{
		this.password.fill(password);
	}

	public void ClickonLogin()
	{
		Loginbutton.click();
	}
	
	public void verify_logo_present()
	{
		assertThat(Logo).isVisible();
	}
	
	
}
