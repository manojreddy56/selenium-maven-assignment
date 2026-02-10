package Day1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FirstTestCase {
	
	public static void main(String[] args) {
		
		
		WebDriverManager.chromedriver().setup();
		
		//launch web browser
		ChromeDriver driver = new ChromeDriver();
		//WebDriver driver = new ChromeDriver();
		
		//Open URL https://demo.opencart.com/
		driver.get("https://www.netflix.com/in/");
		
		//Validate title should be "Your Store"
		String actualTitle = driver.getTitle();
		if (actualTitle.equals("Netflix India – Watch Shows Online, Watch Movies Online")) {
			System.out.println("Test Passed");
		} else {
			System.out.println("Test Failed");
		}
		
		//Close Browser
		//driver.quit();
		driver.close();
		
	}

}
