# extra-communication

This project is a mini demonstration on the testing possiblities that I can provide for an application. 
If you a familiar with using IntelliJ, then running this should be easy to do. If you are not, you should follow the instructions shown in the this link here https://www.jetbrains.com/help/idea/running-cucumber-tests.html#run-cucumber-with-junit
If you prefer to run this via the command prompt, follow the instructions provided in this link here https://www.toolsqa.com/selenium-cucumber-framework/run-cucumber-test-from-command-line-terminal/

Requirements for running:
Command Prompt
Java JDK 11+
Internet connection (for any dependencies that you need to download to properly compile and run)

You are entitled to add your own test cases with the following requirements/assumptions:
1. The test case must include a csv. The test itself will store the values in a file (Please view an example of the test cases currently available).
2. The expected largest communication value cannot be pre-determined and should be included you.
3. In order to get a result, you must allow the test to trigger the application for largest connection evaluation.
4. Assumptions of the csv is that the first value is the name of the unit in question and the following values (within the same line) are the units it can communicate to.
5. Units can be described in any order and their connections can be in any order as well.
6. Satellite units start with "SAT" and continues with a numerical value
7. Unit names are twenty characters or less.
