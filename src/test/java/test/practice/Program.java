package test.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Program {

	@Test
	public void automationpgm() throws InterruptedException {
		System.setProperty("webdriver.chrome.verboseLogging", "true");
		WebDriverManager.chromedriver().setup();
		
		ChromeOptions options = new ChromeOptions();
		
		options.addArguments("--start-maximized");
		options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--disable-gpu");
        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-extensions");

		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://testautomationpractice.blogspot.com/");

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));

WebElement name = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//input[@id='name']")
    )
);

		name.sendKeys("Vinay");


	WebElement email = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//input[@id='email']")
    )
);
		email.sendKeys("vinay.rajesh@gmail.com");

	
		WebElement ph = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//input[@id='phone']")
    )
);
		ph.sendKeys("9085643109");

		
			WebElement area = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//textarea[@id='textarea']")
    )
);
		area.sendKeys("India");

		
		
				WebElement gender = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//input[@id='male']")
    )
);
		gender.click();

		
		
		
		
		for(int i=1;i<=7;i++) {
			
			WebElement day = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//label[text()='Days:']/following-sibling::div["+i+"]/input")
    )
);
			day.click();
			
			i=i+1;
			
			if(i==7) {
			
				break;
			
			}
			
		}
		driver.close();
		
	}
	
	

}
