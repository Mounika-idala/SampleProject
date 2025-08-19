package DWS_obj;

import java.sql.Driver;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import DWS_cons.Home_page;
import DWS_cons.RegisterPage_constructor;

public class RegisterPage {
	@Test
	
	public void registerpage() {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		
	Home_page homepage = new Home_page(driver);
	homepage.Registerlink();

	RegisterPage_constructor regi = new RegisterPage_constructor(driver);
	regi.genderbox();
	regi.firstname("Nik");
	regi.lastname("Darade");
	regi.email("nik96@gmail.com");
	regi.password("nik@123");
	regi.cofirmpassword("nik@123");
	regi.register();
	driver.close();
	}
}
