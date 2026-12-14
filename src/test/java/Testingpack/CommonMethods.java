package Testingpack;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

//in this common class we only write the reuse method 
public class CommonMethods extends ExecuteTestcases{
	//here WebElement i return the web element in xp methods to access the data 
	public WebElement xp (String k ) {
		
		return driver.findElement(By.xpath(Obj.getProperty(k)));//returning the web element K is the parameter 
		//if whenever i see the find element i use this  XP methods again and again to replace by find element to XP
		
	}
	
	//sleep method
	public void t (int a) throws InterruptedException {
		int j= a*1000;
		Thread.sleep(j);
		
		
	}
	public void ss(String a) throws IOException {
	//screenshot method
	File s1= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	File t1=new File("C:\\Users\\HP\\eclipse-workspace\\MyOrangeHRM_PJ\\TestPoors\\"+a +".jpg");
	FileHandler.copy(s1, t1);

}
}
