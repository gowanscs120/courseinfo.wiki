# UML Tutorial

## Objectives

This is a tutorial to introduce you to [Genmymodel](http://www.genmymodel.com/), the design of UML Class diagrams, and code generation from those class diagrams.

## Steps

* Create an account on [Genmymodel](http://www.genmymodel.com/).
* Once you have created an account and are logged in you will be presented with a dash board.
* Click on the green `+New Project` button:

  ![New Project Button](newProject.png)

* Enter a project name like `adgowans-umltutorial`
* Make sure Model Type says `UML`.
* Make sure Default Diagram says `Class Diagram`.
* Click the green `Create` button.
* Click the green `Edit in editor` button.
* Drag the class icon out into the working area:

  ![New Class](newClass.png)

* Set the new class name to `Company`.
* Add the following properties (attributes) and method (operation):
  * Properties (right-click on the Company class in the diagram, then select Add | Attribute)
    * name
    * location

  * Public Method(right-click, then Add | Operation)
    * payEmployees
* Edit the `name` property
  * click on `name`
  * in the `properties` section on the left:
    * set `Type` to `String`
    * set `Visibility` to `private`
    * repeat for `location`

  ![Properties](editProperties.png)

* Add an Employee class that has three properties:
  * lastName - type String
  * firstName - type String
  * jobTitle - type String

* Create a dependency that indicates that Company depends on Employee.
  * Click on the create new dependency button:

  ![New Dependency](newDependency.png)

  * Click and drag from Company to Employee

* Add a property to Company called `employees`.
  * Click on employees property you just added
  * In the properties window on the left:
    * set `Type` to `Employee`
    * set `Visibility` to `private`
    * set `Multiplicity` to `1..*` indicating that a company can have 1 or more employees.

* Your Diagram should look like:

  ![Diagram](currentDiagram.png)

* Generate Source Code:

  * Click on Tools | Direct generation | Java

  ![Code Generation](codeGeneration.png)

  * Click on the zip file icon to download it.

  * You can unzip the downloaded file and view the generated java files in any text editor.
    * The java files will be located in src/main/java/model folder of the unzipped project

* Auto Generate Constructors, Setters and Getters

  * Create a new eclipse Java project
  * Create a package named `model`
  * Drag and drop the two generated .java files into the package named `model`
  * Create setters and getters
    * Open Company.java in the editor, right-click inside of the class | Source | Generate getters and setters....
    * Check all of the variables.
    * Click OK.
    * Notice that getters and setters have been added to Company.
  * Create constructor
    * In Company.java, right-click inside of the class | Source | Generate Constructor Using Fields....
    * Check all of the variables.
    * Click OK.
    * Notice that a constructor has been added that allows a caller to construct a Company and initialize its attributes.
  * Create setters and getters for Employee.java
  * Create constructor for Employee.java

Created by David Gowans
