package test;

import java.io.IOException;

import org.testng.annotations.Test;

import base.Base;
import page.Npage;
import util.ExcelUtilities;

public class Ntest extends Base {
	@Test
	public void setup() throws IOException, InterruptedException {
		Npage ob=new Npage(driver);
		
		String xl = "D:\\SOFTWARE TESTING\\Book1.xlsx";
		String Sheet="Sheet1";
		int rowCount = ExcelUtilities.getRowCount(xl, Sheet);
		for(int i=1;i<=rowCount;i++)
		{
			String UserName = ExcelUtilities.getCellValue(xl, Sheet, i, 0);
			System.out.println("User name-----------"+UserName);
			String pwd=ExcelUtilities.getCellValue(xl, Sheet, i, 1);
			System.out.println("Password-----------"+pwd);
			
			ob.title();
			ob.logo();
			ob.login();
			ob.values(UserName, pwd);
			ob.returnhome();
			ob.product();
			ob.addcart();
			ob.hover();
			ob.anime();
			ob.sort();
			ob.nez();
			ob.addtocart();
			ob.crt();
			
		

}}}
