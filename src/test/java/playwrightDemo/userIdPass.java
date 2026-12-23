package playwrightDemo;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class userIdPass {
	
	public static void add() {
		Playwright play = Playwright.create();
		
		Browser browser = play.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		
		BrowserContext context=browser.newContext();
		
		Page page = context.newPage();
		
		page.navigate("https://automation-practice-theta.vercel.app/");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		add();

	}

}
