package Testingpack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Scriptingclass extends CommonMethods {
	
//Adding the single employee
	public void Test1() throws InterruptedException, IOException {
	driver.get(Obj.getProperty("URL"));

	//xp is the method with return and parameters we use to access the methods with different parameters 
	xp("XUN").sendKeys(Obj.getProperty("UN"));
    xp("XPW").sendKeys(Obj.getProperty("PW"));
   
    ss("Before_Login");
	xp("XSBM").click();
	
	
	System.out.println(driver.getTitle());
	 ss("After_Login");
   t(3);
	}

	public void AddEmp () throws InterruptedException, AWTException {
		Actions a= new  Actions(driver);
		
		a.moveToElement(xp("XPIM")).perform();
		t(1);
		
		xp("XAEM").click();
		
		t(2);
		driver.switchTo().frame(xp("XIF"));
		
		xp("XINP").clear();
		t(2);
		
		xp("XINP").sendKeys("4567");
		

		xp("XLSN").sendKeys("Sai");
	
		xp("XFSN").sendKeys("Vajrala");
	
		xp("XMDN").sendKeys("Naga");
		
		xp("XNCN").sendKeys("hero");
		
		
		a.moveToElement(xp("XPHOTO")).click().perform();
		t(1);
		
	StringSelection ss = new StringSelection("C:\\Users\\HP\\eclipse-workspace\\MyOrangeHRM_PJ\\EmpPhotos\\Home_page.jpg");
	
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
t(1);

Robot r=  new Robot();

r.keyPress(KeyEvent.VK_CONTROL);
r.keyPress(KeyEvent.VK_V);
r.keyRelease(KeyEvent.VK_CONTROL);
r.keyRelease(KeyEvent.VK_V);
t(1);
r.keyPress(KeyEvent.VK_ENTER);
r.keyRelease(KeyEvent.VK_ENTER);

t(1);

xp("XSV").click();
t(1);

xp("XBB").click();

t(1);
xp("XCLB").click();
t(1);
xp("XDTB").click();
		
	}
	
	
	//creating the multiple employees data thought excel 
	public void AddEmployeeExcel1 () throws InterruptedException, AWTException, IOException {
		
		FileInputStream fil= new FileInputStream("C:\\Users\\HP\\eclipse-workspace\\MyOrangeHRM_PJ\\src\\data\\java\\AddEmployee.xlsx");
		
		XSSFWorkbook W= new XSSFWorkbook(fil);
		
		XSSFSheet sht= W.getSheet("Add Employee data");
		
		int eid=(int)sht.getRow(1).getCell(0).getNumericCellValue();//here convert the integer into string 
		String elast=sht.getRow(1).getCell(1).getStringCellValue();
		String efrst=sht.getRow(1).getCell(2).getStringCellValue();
		String emid=sht.getRow(1).getCell(3).getStringCellValue();
		String enic=sht.getRow(1).getCell(4).getStringCellValue();
		
		Actions a= new  Actions(driver);

		
		a.moveToElement(xp("XPIM")).perform();
		t(1);
		
		xp("XAEM").click();
		
		t(2);
		driver.switchTo().frame(xp("XIF"));
		
		
		
		
		xp("XINP").clear();
		t(2);
		
		
		
		
		xp("XINP").sendKeys(String.valueOf(eid));//here the id is in the int the sendkey only read string so we convert the int ino string
		

		xp("XLSN").sendKeys(elast);
	
		xp("XFSN").sendKeys(efrst);
	
		xp("XMDN").sendKeys(emid);
		
		xp("XNCN").sendKeys(enic);
		
		
		a.moveToElement(xp("XPHOTO")).click().perform();
		t(1);
		
	StringSelection ss = new StringSelection("C:\\Users\\HP\\eclipse-workspace\\MyOrangeHRM_PJ\\EmpPhotos\\Home_page.jpg");
	
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
t(1);

Robot r=  new Robot();

r.keyPress(KeyEvent.VK_CONTROL);
r.keyPress(KeyEvent.VK_V);
r.keyRelease(KeyEvent.VK_CONTROL);
r.keyRelease(KeyEvent.VK_V);
t(1);
r.keyPress(KeyEvent.VK_ENTER);
r.keyRelease(KeyEvent.VK_ENTER);

t(1);

xp("XSV").click();
t(1);

xp("XBB").click();

t(1);
	}

	
	//Adding the multiple Employees 
public void AddMultipleEmployeeExcel1 () throws InterruptedException, AWTException, IOException {
		
		FileInputStream fil= new FileInputStream("C:\\Users\\HP\\eclipse-workspace\\MyOrangeHRM_PJ\\src\\data\\java\\AddEmployee.xlsx");
		
		XSSFWorkbook W= new XSSFWorkbook(fil);
		
		XSSFSheet sht= W.getSheet("Add Employee data");
		
		
		for(int e=1; e <= sht.getLastRowNum();e++) {//here i use the for loop for the multiple employees adding thought the excel sheet 
			
		int eid=(int)sht.getRow(e).getCell(0).getNumericCellValue();//here convert the integer into string 
		String elast=sht.getRow(e).getCell(1).getStringCellValue();
		String efrst=sht.getRow(e).getCell(2).getStringCellValue();
		String emid=sht.getRow(e).getCell(3).getStringCellValue();
		String enic=sht.getRow(e).getCell(4).getStringCellValue();
		
		Actions a= new  Actions(driver);

		
		a.moveToElement(xp("XPIM")).perform();
		t(1);
		
		xp("XAEM").click();
		
		t(2);
		driver.switchTo().frame(xp("XIF"));
		
		
		
		
		xp("XINP").clear();
		t(2);
		
		
		
		
		xp("XINP").sendKeys(String.valueOf(eid));//here the id is in the int the sendkey only read string so we convert the int ino string
		

		xp("XLSN").sendKeys(elast);
	
		xp("XFSN").sendKeys(efrst);
	
		xp("XMDN").sendKeys(emid);
		
		xp("XNCN").sendKeys(enic);
		
		
		
		
		a.moveToElement(xp("XPHOTO")).click().perform();
		t(1);
	
																										//here i adding multiple images
	StringSelection ss = new StringSelection("C:\\Users\\HP\\eclipse-workspace\\MyOrangeHRM_PJ\\emppics\\ "+efrst +".jpg");
	
	Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
t(1);

Robot r=  new Robot();

r.keyPress(KeyEvent.VK_CONTROL);
r.keyPress(KeyEvent.VK_V);
r.keyRelease(KeyEvent.VK_CONTROL);
r.keyRelease(KeyEvent.VK_V);
t(1);
r.keyPress(KeyEvent.VK_ENTER);
r.keyRelease(KeyEvent.VK_ENTER);

ss(efrst +"_Before_Adding");
t(1);


xp("XSV").click();
ss(efrst +"_After_Adding");
t(1);



xp("XBB").click();

t(1);
driver.switchTo().defaultContent();
t(1);
ss(efrst +"After_Saving");
System.out.println("The Employee with name "  +efrst +" , is added successfully");
		}//for look ends
		t(1);
		//driver.switchTo().frame(xp("XIF"));
		//xp("XCLB").click();
		//t(1);
		//xp("XDTB").click();
	}
	
 

//Editing the Employees middle name 

	public void EditMultipleEmployeesExcel() throws InterruptedException, IOException {

		// Same Excel file lo kotha sheet ni read cheyali
		FileInputStream fil = new FileInputStream("C:\\Users\\HP\\eclipse-workspace\\MyOrangeHRM_PJ\\src\\data\\java\\AddEmployee.xlsx");
		XSSFWorkbook W = new XSSFWorkbook(fil);
		XSSFSheet sht = W.getSheet("Edit Employee");//kotha sheet name

		// Employee table unna iframe loki switch kavali
		driver.switchTo().frame(xp("XIF"));
		t(1);

		// Row 1 nundi anni employees ki loop run chestam ikada
		for (int e = 1; e <= sht.getLastRowNum(); e++) {

			// Excel Column 0 = Employee ID, Column 1 = Kotha Middle Name read chesi add chesta
			int eid = (int) sht.getRow(e).getCell(0).getNumericCellValue();
			String newMidName = sht.getRow(e).getCell(1).getStringCellValue();

			// Mundu  Employee ID unna Name meeda CLICK cheyali 
			String dynamicXpath = Obj.getProperty("XEMP").replace("{id}", String.valueOf(eid));
			driver.findElement(By.xpath(dynamicXpath)).click();
			t(2);

			// Edit page open ayyaka EDIT button click cheyali
			xp("XEDTBTTN").click();
			t(1);

			//Old Middle Name CLEAR chesi, Excel nundi kothadi enter cheyali
		xp("XMDN").clear();
		xp("XMDN").sendKeys(newMidName);
			t(1);

			ss(eid + "_Before_Save");

			//  SAVE button click cheyali ikada
	
			xp("XEDITSAV").click();
			t(2);

			ss(eid + "_After_Save");

			//BACK button click chesi malli Employee List ki vacheyali
			xp("XBB").click();
			t(2);

			System.out.println("Employee ID " + eid + " Middle Name updated to: " + newMidName);
		}

		//Anni ayipoyaka main page ki vacheyandi & workbook excel ni close cheyali
		driver.switchTo().defaultContent();
		W.close();
		fil.close();
	}
//Deleting the Employees one by one 
	//OWN
//	public void DeletingEmployees() throws InterruptedException, IOException {
//		driver.switchTo().frame(xp("XIF"));
//		t(1);
//		
//		driver.findElement(By.xpath("//input[contains(@value,'0136')]")).click();
//	
//		String efrst = null;
//		ss( "_Before_Deleting");
//				t(1);
//				xp("XDTB").click();
//				ss("_After_Deleting");
//	}
	
	
	//YouTube
	//Deleting the Employees one by one 
	public void DeletingEmployees() throws InterruptedException, IOException {
		driver.switchTo().frame(xp("XIF"));
		t(1);

		// Table lo motham entha mandi employees unnaro count teesundam
		
		//e line Doubt undi flat file lo ela rayali ani
		int totalEmployees = driver.findElements(By.xpath("//table[@class='data-table']/tbody/tr/td[1]/input")).size();
		System.out.println("Total Employees to delete: " + totalEmployees);

		// Anni employees ayipoyedaka loop run cheyali 
		for (int i = 1; i <= totalEmployees; i++) {

			// Screenshot peru kosam 1st row lo unna Employee ID teesunna
			String empId = driver.findElement(By.xpath("//table[@class='data-table']/tbody/tr[1]/td[2]")).getText().trim();

			// 1st row lo unna checkbox ni click chestam
			xp("XDELTROW").click();
			t(1);

			// Delete chese mundu Screenshot
			ss(empId + "_Before_Deleting");

			// Delete button click cheyandi
			xp("XDTB").click();
			t(2);

			// Delete ayina tarvata Screenshot
			ss(empId + "_After_Deleting");

			System.out.println("Employee ID " + empId + " deleted successfully.");
		}

		//Andaru delete ayyaka main page ki vachastam
		driver.switchTo().defaultContent();
		driver.quit();
		
	}

}