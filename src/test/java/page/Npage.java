package page;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Npage {
	ChromeDriver driver;
	
	@FindBy(xpath="//*[@id=\"menu-item-69\"]/a")//home my account
	WebElement myaccount;
	
	@FindBy(id="username")
	WebElement email;
	@FindBy(id="password")
	WebElement pass;
	@FindBy(xpath="//*[@id=\"customer_login\"]/div[1]/form/p[3]/button")
	WebElement login;
	
	@FindBy(xpath="//*[@id=\"site-logo-inner\"]/a")//home
	WebElement home;
	
	@FindBy(xpath="//*[@id=\"content\"]/article/ul/li[11]/div[1]/ul/li[1]/div/a[1]/img")//product select
	WebElement product;
	
	@FindBy(xpath="//*[@id=\"product-1878\"]/div[2]/form/button")//add to cart
	WebElement cart;
	
	@FindBy(xpath="//*[@id=\"menu-primary\"]/li[9]/a")//cartlog
	WebElement cartlogo;
	@FindBy(xpath="//*[@id=\"menu-primary\"]/li[9]/div/div/div/div/p[2]/a[1]")//viewcart
	WebElement viewcart;
	
	//dropdown
	@FindBy(xpath="//*[@id=\"content\"]/article/div[2]/form/select")
	WebElement sort;
	
	
	
	@FindBy(xpath="//*[@id=\"menu-item-1000\"]/a")//wall frames
	WebElement anime;
	@FindBy(xpath="//*[@id=\"menu-item-4022\"]/a")//anime
	WebElement selectanime;
	
	
	//add anime fram
	@FindBy(xpath="//*[@id=\"content\"]/article/ul/li[4]/div[1]/ul/li[1]/div/a[1]/img")
	WebElement nez;
	@FindBy(css="a[name='add-to-wishlist'][data-tinv-wl-product='982']")
	WebElement wishlist;
	
	@FindBy(xpath="/html/body/div[9]/div/div[2]/div/div/div[2]/button[1]")
	WebElement view;
	
	@FindBy(xpath="//*[@id=\"content\"]/article/div/div/div[2]/div[2]/form/table/tbody/tr/td[8]/button/span")//profileadd tocart button
	WebElement buttonadd;
	
	@FindBy(xpath="//*[@id=\"menu-item-71\"]/a")
	WebElement cartt;
	
	@FindBy(xpath="/html/body/div[1]/div/header/div[1]/div[2]/div/a")
	WebElement logo;
	
	
	
	
	
	
	
	public Npage(ChromeDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}

	
	public void login() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		
		myaccount.click();
		
		
	}
	
	public void values(String emaill , String passwrd) {
		email.sendKeys(emaill);
		pass.sendKeys(passwrd);
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,800)");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		login.click();
		
		
		}
	public void returnhome() {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		home.click();
	}
	
	public void product() {//select product
	
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,800)");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		product.click();
	
	

}
	
	public void addcart() {
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(cart));
		cart.click();
		
		
	}
	
	public void hover() throws InterruptedException {
		Actions ob=new Actions(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(50));
		ob.moveToElement(cartlogo).perform();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		viewcart.click();
		Thread.sleep(8000);
		home.click();
		
		
		
	}
	
	
	public void anime() {
		Actions ob=new Actions(driver);
		ob.moveToElement(anime).perform();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		
		selectanime.click();
		
		
	}
	public void sort() {
		Select ob=new Select(sort);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		ob.selectByValue("popularity");
}
	
	public void nez() {
		nez.click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80));
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(80000));
//		Actions actions = new Actions(driver);
		

			// Scroll into view
			((JavascriptExecutor) driver).executeScript(
			        "arguments[0].scrollIntoView({block: 'center'});", wishlist);

			// Hover the parent product card (important!)
			Actions actions = new Actions(driver);
			actions.moveToElement(wishlist).perform();

			// Wait for the button to become clickable
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(wishlist));

			// Use JS click because overlays are common
			((JavascriptExecutor) driver).executeScript("arguments[0].click();", wishlist);
			view.click();
	}
	public void addtocart() {
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,1000)");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		wait.until(ExpectedConditions.elementToBeClickable(buttonadd));
		buttonadd.click();
	}
		
	
	public void crt() throws IOException, InterruptedException {
		Thread.sleep(8000);
		WebDriverWait waits = new WebDriverWait(driver, Duration.ofSeconds(100));
		cartt.click();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(100));
		File c=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(c, new File("./Screenshot/cartscreenshot.png"));
		
	}

	
	public void title() {//title verification

	String exp="Blue Nexus – “Frame Your World with Art, Imagination & Style!”";
	String act=driver.getTitle();
	System.out.println(act);
	Assert.assertEquals(exp, act,"title is proper");
	System.out.println("title is not proper");
	}
	public void logo() {//logo verification
		
		
	
		Assert.assertTrue(logo.isDisplayed(), "Logo is NOT displayed!");
		System.out.println(" Logo is displayed!");

	}
	
}