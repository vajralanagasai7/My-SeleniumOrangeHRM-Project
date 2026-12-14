package Testingpack;

import java.awt.AWTException;
import java.io.IOException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import Basepack.Baseclass;


public class ExecuteTestcases extends Baseclass {

  @Test
  public void OrangeHRMTestCases() throws InterruptedException, AWTException, IOException {
	  Scriptingclass s=new Scriptingclass();//here i create the object to the child of Scriptingclass to access  the methods 
	  s.Test1();
	 // s.AddEmp();
   // s.AddEmployeeExcel1();
//s.AddMultipleEmployeeExcel1();
//s.EditMultipleEmployeesExcel();
	//  s.DeletingEmployees();
}
}