package Mock_1;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import genericutility.FileUtility;
import genericutility.LoginPage;

public class Facebook {
	
	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.facebook.com/");
		
//		WebElement email=driver.findElement(By.id("email"));
//		WebElement pass=driver.findElement(By.id("pass"));
//		email.sendKeys("dipu@123");
//		pass.sendKeys("qwer123");
//		
//		driver.findElement(By.name("login")).click();
		
		FileUtility futil=new FileUtility();
		String username=futil.getStringDataFromExcelFile("facebook", 1, 0);
		String password=futil.getStringDataFromExcelFile("facebook", 1, 1);
		
		LoginPage lp=new LoginPage(driver);
		WebElement un=lp.getEmail();
		WebElement pass=lp.getPass();
		un.sendKeys(username);
		pass.sendKeys(password);
		lp.getLoginBtn().click();
		
		
		driver.quit();
	}
}
