package stepDefs;

import java.util.List;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;

import base.TestBase;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ArticleactionsPage;
import pages.CreateUpdateArticlePage;
import pages.LoginPage2;

public class ArticleStepDefs {
	
	
WebDriver driver;
ArticleactionsPage articleactionspage ;
CreateUpdateArticlePage createupdatearticlepage;
LoginPage2 loginPage2;



public ArticleStepDefs() {
	
	driver=TestBase.getDriver();
	articleactionspage=new ArticleactionsPage(driver);
	createupdatearticlepage=new CreateUpdateArticlePage(driver);
	loginPage2=new LoginPage2(driver);
	
	
	
	
}
	
	

@Given("User is on login page")
public void user_is_on_login_page() {
   
	TestBase.openUrl("https://conduit-realworld-example-app.fly.dev/#/");
	
	
}


@When("User enters credentials")
public void user_enters_credentials()

{
	loginPage2.LogintoApp2("test1@test1.com","Tester123");
	
}


@Then("Login success")
public void login_success() 

{
Assert.assertTrue(createupdatearticlepage.Loginconfirmation());
	
}	
	

	

@Given("User is on New Article page")
public void user_is_on_new_article_page()

{
	createupdatearticlepage.Newclick();
}


@When("User enters {string} , {string} , {string} and {string}")
public void user_enters_and(String title, String description, String body, String tag) 

{
createupdatearticlepage.NewArticle(title, description, body, tag);

	
}



@When("User clicks on publish")
public void user_clicks_on_publish() {
	createupdatearticlepage.publishclick();
}


@Then("Article is created with title {string}")

public void article_is_created_with_title(String title) {
  
	Assert.assertEquals(articleactionspage.articlename(),title);
	


}


@Given ("User navigates to Global feed")

public void user_navigates_to_global_feed() 
{
	articleactionspage.navigatetohome();
	createupdatearticlepage.navigatetoGlobalFeed();
	
}

@Given("Article with title {string} is displayed in Global feed")
public void article_with_title_is_displayed_in_global_feed(String title) {
	
	Assert.assertTrue(createupdatearticlepage.verifyarticleexistsinglobalfeed(title));  
	
}


//@When("User selects the article {string}")
//public void user_selects_the_article(String title) {
    
	//articleactionspage.navigatetohome();
	//createupdatearticlepage.selectarticle(title);
	
//}


@Given("User selects the article")
public void user_selects_the_article(DataTable dataTable) {

	//articleactionspage.navigatetohome();
	List<Map<String,String>> titles =dataTable.asMaps();
	String title = titles.get(0).get("Title");
	createupdatearticlepage.selectarticle(title);
	
}



@Given("User is on Edit Article page")
public void user_is_on_edit_article_page()
{
  articleactionspage.editclick();
}



@Given("updates the details")
public void updates_the_details(DataTable dataTable) 

{
	List<Map<String,String>> titles= dataTable.asMaps();
	
	String title=titles.get(0).get("Updated Title");
	createupdatearticlepage.NewArticle(title, "description", "body", "tag");

}

//@When("updates the details {string}")
//public void updates_the_details(String title) 

//{
	//createupdatearticlepage.NewArticle(title, "description", "body", "tag");
	
  
//}


@When("User clicks on Update")
public void user_clicks_on_update() {
   createupdatearticlepage.UpdateArticle();
}



@Given("User clicks on Delete icon")
public void user_clicks_on_delete_icon() {
	
	articleactionspage.deleteclick();
    
}

@Then("Article is deleted")
public void article_is_deleted() {
	Assert.assertTrue(createupdatearticlepage.DeleteConfirmation());
   
}

}
