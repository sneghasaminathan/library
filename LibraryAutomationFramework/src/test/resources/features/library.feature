Feature: Library Management

Scenario: Add Book
Given librarian opens library app
When librarian adds new book
Then book should be added successfully

Scenario: Search Book
Given librarian opens library app
When librarian searches book
Then book details should display

Scenario: Issue Book
Given librarian opens library app
When librarian issues book
Then book should be issued

Scenario: Return Book
Given librarian opens library app
When librarian returns book
Then book should be returned

Scenario: Delete Book
Given librarian opens library app
When librarian deletes book
Then book should be removed
