# Lab 1

## Goals

* Become familiar with the lab environment.
* Get used to Eclipse, the development environment you will be using for this class.
* Introduce you to a basic Java application.
* Introduce you to testing your code.
* Learn how to submit assignments on moodle.

## Login

The computer lab is in H-245. We will be using Windows on the iMac computers. As soon as you walk into the lab make a u-turn and you will see the iMacs.

Pick a computer and login using your pipeline credentials. If you have any problems talk to me or the LTA.

## Eclipse


### Create and run an Application
1. Start eclipse. Double-click the purple globe icon with the label cs120 under it.
1. Create a new Java Project. Click File -> New -> Java Project.
1. In the "Project name:" text box your project name that follows the form `{First Initial}{Middle Initial}{Last Name}-lab1`.
My name is Arnold David Gowans so my project name would be: `adgowans-lab1` which must be all lower case. **This format is required and assignments will not be graded without this format.
**
1. Open your project. Double click the folder with your project name on the left.
1. Create a new package. Right click the `src` folder and select New -> package. Copy `edu.sbcc.lab1` into the "Name:" field.
1. Create a new class. Right click the `edu.sbcc.lab1` package on the left and select New -> Class.  In the "Name:" field type `Main`. Check the checkbox `public static void main(String[] args)`. Click "Finish".
1. Inside the `main method` add:

  ```java
  System.out.println("Hello World");
  ```

1. On the keyboard press: `Ctrl + Shift + F`. This will auto format your code. Get in the habit of using it regularly.
1. To run your application click on the little green circle with the arrow inside it. You should see the message `Hello World` printed to the console.

### Create an String Object

1. Below your `println` lets **instantiate** an object of type `String` with the following code:

  ```java
  String name = new String("David");
  ```

  `String` is the type and `name` is the object. The `new String("David")` instantiate a new object of type `String`.

1. Lets next **call a method on our object** by adding the following code on the next line:

  ```java
  String partOfName = name.substring(3);
  System.out.println(partOfName);
  ```

  Think about what happens when you run your application. Play around with changing the value of the 3 and run your application after each change.

## Debugger

1. Follow along with the teacher to see how you can watch your code run line by line and the values of variables after each line is executed.

## Turn-in

Zip up your entire project for submission:
* Right click your project folder in eclipse (adgowans-lab1).
* Click on `export...`
* Type `archive`
* Double click on `Archive File`
* Click on `Browse...`
* Name the file the same as the project (adgowans-lab1)
* Choose a location that you will remember like Desktop or Documents.
* Click `Save`
* Review the filename and location is as you intend.
* Click `Finish`

Submit your assignment to moodle.
* Open a web browser.
* Navigate to [pipeline](http://pipeline.sbcc.edu).
* Login with your pipeline credentials.
* Click on class tab.
* Click on "Moodle 2" on the right.
* Click on the CS - 120 link.
* This is your gateway to the class and where all your assignments will be submitted.
**BECOME FAMILIAR WITH IT!**
* Click on Homework 1, and use the submission area to upload your zipped project and submit your assignment.
