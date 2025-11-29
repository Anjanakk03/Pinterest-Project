package pinterestPagePkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PntrstPageCLass 
{
 WebDriver driver;
 @FindBy(xpath="//*[@id=\"__PWS_ROOT__\"]/div[1]/header/div[1]/nav/div[2]/div[2]/button")
 WebElement login;
 @FindBy(id="email")
 WebElement user;
 @FindBy(id="password")
 WebElement pw;
 @FindBy(xpath="//*[@id=\"__PWS_ROOT__\"]/div[1]/div[2]/div/div/div/div/div/div[4]/div[1]/form/div[7]/button")
 WebElement bt;
 public PntrstPageCLass(WebDriver driver)
 {
	 this.driver=driver;
	 PageFactory.initElements(driver,this);
 }
 public void signupClick()
 {
	 login.click();
	 System.out.println(login.getText());
 }
 public void setval(String Email,String Pass)
 {
     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	 user.sendKeys(Email);
	 pw.sendKeys(Pass);
	 System.out.println(driver.getTitle());
 }
 public void click()
 {
	 bt.click();
	 System.out.println(bt.getText());
 }
}
