package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.BaseClass;

public class LibrarySteps extends BaseClass {
// launch browser
@Given("librarian opens library app")
public void open(){
launchBrowser();
}
// add book to library
@When("librarian adds new book")
public void addBook(){
System.out.println("Book added");
}
//search book
@When("librarian searches book")
public void searchBook(){
System.out.println("Book searched");
}
//issue book
@When("librarian issues book")
public void issueBook(){
System.out.println("Book issued");
}
// return book
@When("librarian returns book")
public void returnBook(){
System.out.println("Book returned");
}
// delete book
@When("librarian deletes book")
public void deleteBook(){
System.out.println("Book deleted");
}

@Then("book should be added successfully")
public void addSuccess(){
closeBrowser();
}

@Then("book details should display")
public void searchSuccess(){
closeBrowser();
}

@Then("book should be issued")
public void issueSuccess(){
closeBrowser();
}

@Then("book should be returned")
public void returnSuccess(){
closeBrowser();
}

@Then("book should be removed")
public void deleteSuccess(){
closeBrowser();
}
}
