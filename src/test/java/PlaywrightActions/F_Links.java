package PlaywrightActions;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class F_Links {
	
	public static void main(String[] args) {
		
		 try (Playwright playwright = Playwright.create()) {
		      Browser browser = playwright.chromium().launch();
		      Page page = browser.newPage();
		      page.navigate("https://www.facebook.com/");

		      List<String> links = (List<String>) page.locator("a").evaluateAll("els => els.map(e => e.href)");
		      System.out.println("Total links: " + links.size());

		      for (String link : links) {
		        if (link == null || link.isEmpty()) continue;

		        try {
		          HttpURLConnection conn = (HttpURLConnection) new URL(link).openConnection();
		          conn.setRequestMethod("HEAD");
		          conn.connect();
		          int responseCode = conn.getResponseCode();

		          if (responseCode >= 400) {
		            System.out.println("❌ Broken Link: " + link + " → " + responseCode);
		          } else {
		            System.out.println("✅ Active Link: " + link + " → " + responseCode);
		          }
		        } catch (Exception e) {
		          System.out.println("⚠️ Error checking link: " + link);
		        }
		      }

		      browser.close();
	}

}}
