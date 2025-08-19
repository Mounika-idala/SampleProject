package basicselenium.framework.readdatafromexcel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.time.Duration;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pom_pages.HomePage;
import pom_pages.RegisterPage;

public class RegisterTest 
{
	@DataProvider(name="RegisterTestData")
	public Object[][] testData() throws Exception
	{
		FileInputStream fis=new FileInputStream("./TestData/RegisterTestData.xlsx");
		Workbook workbook = WorkbookFactory.create(fis);
		Sheet sheet = workbook.getSheet("Register");
		int row_count = sheet.getPhysicalNumberOfRows();
		int cell_count = 5;
		//int cell_count = sheet.getRow(0).getPhysicalNumberOfCells();
		System.out.println(row_count);
		System.out.println(cell_count);
		Object[][] data=new Object[row_count-1][cell_count];
		for(int i=1;i<row_count;i++)
		{
			for(int j=0;j<cell_count;j++)
			{
				data[i-1][j]=sheet.getRow(i).getCell(j).toString();
			}
		}
     	return data;
		
		
	}
	
	
	@Test(dataProvider = "RegisterTestData")
	public void register(String firstName, String lastName,String email,String password,String confirmPassword)
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://demowebshop.tricentis.com/");
		HomePage hpage=new HomePage(driver);
		hpage.registerlink();
		RegisterPage reg=new RegisterPage(driver);
		reg.gender_radio();
		reg.firstName(firstName);
		reg.lastName(lastName);
		reg.email(email);
		reg.password(password);
		reg.confirmPassword(confirmPassword);
		reg.registerbutton();
		
		
	}

}
