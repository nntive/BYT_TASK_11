# Assignment 11 - Refactoring

In Exercise 1 (Matcher), the main issues were a long method, comments explaining code blocks, and modifying the input array directly. I used Extract Method to split value clipping and delta checking into separate methods, moved the array length check to the beginning as a guard clause, and created a new array instead of mutating the original one.

In Exercise 2 (Configuration), property reading, null checks, and number validation were duplicated three times inside a single long method. I applied Extract Method to create helper methods for parsing positive integers and checking divisibility by the interval, and removed reused temporary variables.

In Exercise 3 (Expression), the class used a primitive char field to switch between different operations and left unused fields depending on the constructor. I used Replace Type Code with Subclasses and Replace Conditional with Polymorphism to separate constant expressions and binary operations into their own subclasses while keeping the original constructors for tests.

In Exercise 4 (Person and Clients), Person was a Data Class with no behavior, while all four client classes showed Feature Envy and duplicated the same name formatting logic. I used Move Method and Extract Method to move the formatting methods into Person and simplified the client classes to just call those methods.

In Exercise 5 (CsvWriter), the class had Divergent Change because it handled both CSV formatting rules and printing to the console, along with hardcoded characters. I used Extract Class to move formatting into a new CsvFormatter class with named constants, and updated CsvWriter to focus only on writing the output.

In Exercise 6 (TicTacToe), the code had duplicated line checks in winner, repeated loops in suggestMove, comments separating sections, and magic numbers. I replaced magic numbers with constants, used Extract Method to create clean helper methods for checking lines and finding moves, and chained the constructors.