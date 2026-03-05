package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CreateUpdateArticlePage {
	
	WebDriver driver;
	WebDriverWait wait;
	Actions act;

@FindBy(xpath="//div[text()='TestAis']")
WebElement usernameheader;

@FindBy(linkText="New Article")
WebElement lnkNewArticle;	

@FindBy(xpath="//button[text()='Global Feed']")
WebElement btnGlobalFeed;


	

@FindBy(xpath="//input[@name='title']")
WebElement inpArticleTitle;

@FindBy(xpath="//input[@name='description']")
WebElement inpArticledescription;


@FindBy(xpath="//textarea[@name='body']")
WebElement inpArticleBody;

@FindBy(xpath="//input[@name='tags']")
WebElement inpArticleTags;

@FindBy(xpath="//button[text()='Publish Article']")
WebElement btnPublishArticle;

@FindBy(xpath="//div[text()='Articles not available.']")
WebElement deleteconfirm;

@FindBy(xpath="//button[text()='Update Article']")
WebElement Updatearticle;




public  CreateUpdateArticlePage(WebDriver driver) {
	
	this.driver=driver;	
	PageFactory.initElements(driver,this);
	 wait=new WebDriverWait(driver,Duration.ofSeconds(18));
	 act=new Actions(driver);
	}

public void Newclick() {
	
	lnkNewArticle.click();
}

public void NewArticle(String Title,String Description,String Body,String Tags) {
	
	
	inpArticleTitle.clear();
	inpArticleTitle.sendKeys(Title);
	
	inpArticledescription.clear();
	inpArticledescription.sendKeys(Description);
	
	inpArticleBody.clear();
	inpArticleBody.sendKeys(Body);
	
	inpArticleTags.clear();
	inpArticleTags.sendKeys(Tags);
	
	
	
}

public void publishclick() {
	btnPublishArticle.click();
	
}

public void UpdateArticle()
{
	
	
	wait.until(ExpectedConditions.visibilityOf(Updatearticle));
	Updatearticle.click();
	
	
}





public boolean DeleteConfirmation()
{
	
	wait.until(ExpectedConditions.visibilityOf(deleteconfirm));
	return deleteconfirm.isDisplayed();
	
	
}

public boolean Loginconfirmation()
{
	wait.until(ExpectedConditions.visibilityOf(usernameheader));
	return usernameheader.isDisplayed();
	
}


public void navigatetoGlobalFeed() {

	wait.until(ExpectedConditions.elementToBeClickable(btnGlobalFeed)).click();
	
}

public boolean verifyarticleexistsinglobalfeed(String title) {
	
	
	WebElement articletitle=driver.findElement(By.xpath("//div//h1[contains(text(), '"+title+"')]"));
	
	return articletitle.isDisplayed();

}


public void selectarticle(String title)

{
	
	//wait.until(ExpectedConditions.elementToBeClickable(btnGlobalFeed)).click();
	
	
	wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//div/a/h1[contains(text(), '"+title+"')]"))));
	
	act.scrollToElement(driver.findElement(By.xpath("//div/a/h1[contains(text(), '"+title+"')]"))).perform();
	driver.findElement(By.xpath("//div/a/h1[contains(text(), '"+title+"')]")).click();
	
	 
	
}

}


