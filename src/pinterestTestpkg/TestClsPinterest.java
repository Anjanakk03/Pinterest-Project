package pinterestTestpkg;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

import basepkg.BaseClass;
import pinterestPagePkg.PntrstPageCLass;

public class TestClsPinterest extends BaseClass
{
@Test
public void pinTest()
{
	PntrstPageCLass pg=new PntrstPageCLass(driver);
	pg.signupClick();
	pg.setval("abcd@gmail.com", "123456");
	pg.click();
}
@AfterTest
public void close() 
{
  driver.quit();	
}
}
