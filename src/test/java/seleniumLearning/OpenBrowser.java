package seleniumLearning;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class OpenBrowser {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.redbus.in/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		driver.findElement(By.xpath("//input[@id = 'srcinput']")).sendKeys("New Delhi");
		driver.findElement(By.xpath("//div[@role = 'heading'][text() = 'New Delhi']")).click();
		
		driver.findElement(By.xpath("//input[@id = 'destinput']")).sendKeys("Jaipur (Rajasthan)");
		driver.findElement(By.xpath("//div[@role = 'heading'][text() = 'Jaipur (Rajasthan)']")).click();
		
		
		driver.findElement(By.xpath("//button[@aria-label='Search for Tomorrow']")).click();
		
		driver.findElement(By.xpath("//div[contains(text() , 'Primo Bus')]")).click();
		
		driver.findElement(By.xpath("//button[text() = 'View seats']")).click();
		
		Thread.sleep(5000L);
		
		WebElement Lowerdeckseats = driver.findElement(By.xpath("//div[@aria-label='Lower deck seats']"));
		List<WebElement> seats = Lowerdeckseats.findElements(By.xpath("//span[@role = 'button']"));
		System.out.println(seats.size());
		
		for(WebElement seat: seats) {
			
			if(!seat.getText().equalsIgnoreCase("Sold")) {
				seat.click();
				break;
			}
			
			
		}
		
		
		
		
	
		
		
		
		
		
		
	
		
	}

}
