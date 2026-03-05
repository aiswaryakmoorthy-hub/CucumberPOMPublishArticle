Feature: Article actions  

Scenario:  User login

Given User is on login page 
When  User enters credentials 
Then Login success


Scenario Outline: Create Article 

Given Login success
And User is on New Article page
When  User enters "<Title>" , "<Description>" , "<Body>" and "<Tag>"
And User clicks on publish
Then Article is created with title "<Title>"
#And User navigates to Global feed 
#And Article with title "<Title>" is displayed in Global feed

Examples:

|Title     |Description |Body     |Tag     |
|Messi53  |TestDes2    |TestBody2|TestTag1|
|Messi54  |TestDes2    |TestBody2|TestTag2|


Scenario: Update Article



#Given User selects the article "Messi24"

#Given Article is created with title "Messi38"

Given User navigates to Global feed 

And Article with title "Messi54" is displayed in Global feed

And User selects the article 
|Title  |
|Messi54|

And User is on Edit Article page
#And updates the details "Messi34update"

And updates the details 

|Updated Title|
|Messi54update|


And User clicks on Update

Then Article is created with title "Messi54update"


Scenario: Delete Article

#Given Article is created with title "Messi40update"


Given User navigates to Global feed 

And Article with title "Messi54" is displayed in Global feed

And User selects the article
 
|Title  |
|Messi54|

And User clicks on Delete icon
Then Article is deleted 

