Feature: Article actions  

Scenario:  User login

Given User is on login page 
When  User enters credentials 
Then Login success


Scenario Outline: Create Article 
Given User is on New Article page
When  User enters "<Title>" , "<Description>" , "<Body>" and "<Tag>"
And User clicks on publish
Then Article is created with title "<Title>"

Examples:

|Title     |Description |Body     |Tag     |
|Messi29  |TestDes2    |TestBody2|TestTag1|
|Messi30 |TestDes2    |TestBody2|TestTag2|


Scenario: Update Article



#Given User selects the article "Messi24"
Given User selects the article 
|Title  |
|Messi30|
And User is on Edit Article page
And updates the details "Messi30update"
And User clicks on Update
Then Article is created with title "Messi3update"


Scenario: Delete Article


Given  User selects the article
 
|Title  |
|Messi30|

And User clicks on Delete icon
Then Article is deleted 

