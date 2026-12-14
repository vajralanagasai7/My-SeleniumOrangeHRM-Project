package Basepack;

import org.testng.annotations.Test;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

public class Baseclass {
	public static WebDriver driver;
	public static Properties Obj;
	
	 @BeforeClass
	  public void Openbro() throws IOException {
		 
		 System.setProperty("webdriver, chrome.driver","C:\\Users\\HP\\eclipse-workspace\\MyOrangeHRM_PJ\\Webdrivers\\chromedriver.exe");
		  driver=new ChromeDriver();
		 driver.manage().window().maximize();
		 
		 FileInputStream fil= new FileInputStream("C:\\Users\\HP\\eclipse-workspace\\MyOrangeHRM_PJ\\src\\data\\java\\MyData\\Mydatainfo");
		 Obj = new Properties();
		 Obj.load(fil);
	//	System.out.println(Obj.getProperty("R"));
	 }	

  @AfterMethod
  public void Af() {
	 // driver.quit();
  }

 
}
