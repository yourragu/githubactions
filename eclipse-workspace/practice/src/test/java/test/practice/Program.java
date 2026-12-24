package test.practice;

import org.testng.annotations.Test;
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
		
		WebDriverManager.chromedriver().setup();
		
		ChromeOptions options = new ChromeOptions();
		
		options.addArguments("--start-maximized");

		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://testautomationpractice.blogspot.com/");

		driver.findElement(By.xpath("//input[@id='name']")).sendKeys("Vinay");
		
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("vinay.rajesh@gmail.com");
		
		driver.findElement(By.xpath("//input[@id='phone']")).sendKeys("9085643109");
		
		driver.findElement(By.xpath("//textarea[@id='textarea']")).sendKeys("India");
		
		driver.findElement(By.xpath("//input[@id='male']")).click();
		
		for(int i=1;i<=7;i++) {
			
			driver.findElement(By.xpath("//label[text()='Days:']/following-sibling::div["+i+"]/input")).click();
			
			i=i+1;
			
			if(i==7) {
			
				break;
			
			}
			
		}
		driver.close();
		
	}
	
	

}
