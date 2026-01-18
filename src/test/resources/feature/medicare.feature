Feature: UI Test

Scenario:Verify Most viewed medicines section is displayed
 
 Given The user opens Medicare home page
 Then Most viewed Medicines section should be visible
 
Scenario:Verify Categories are clickable
 
 When  user clicks on any Category
 Then user should be navigated to the respective products page
 
Scenario:Insert product via database and verify in UI
 
 Given product is inserted into database
 When user opens product listing page
 Then inserted product should be visible