# Homework 1

## Goals

* Become familiar with the lab environment.
* Get used to Eclipse, the development environment you will be using for this class.
* Introduce you to a basic Java application.
* Learn how to submit assignments on moodle.

## Login

The computer lab is in H-245. We will be using Windows on the iMac computers. As soon as you walk into the lab make a u-turn and you will see the iMacs.

Pick a computer and login using your pipeline credentials. If you have any problems talk to me or the LTA.

## Eclipse

1. Start eclipse. Double-click the purple globe icon with the label cs120 under it.
1. Create a new Java Project. Click File -> New -> Java Project.
1. In the "Project name:" text box your project name that follows the form `{First Initial}{Middle Initial}{Last Name}-hw1`.
My name is Arnold David Gowans so my project name would be: `adgowans-hw1` which must be all lower case. **This format is required and assignments will not be graded without this format.
**
1. Open your project. Double click the folder with your project name on the left.
1. Create a new package. Right click the `src` folder and select New -> package. Copy `edu.sbcc.hw1` into the "Name:" field.
1. Create a new class. Right click the `edu.sbcc.hw1` package on the left and select New -> Class.  In the "Name:" field type `Car`. Click "Finish".
1. In the file that opened replace all the contents with the following:

  ```Java
  package edu.sbcc.hw1;

  public class Car {

  // ***** Behaviors (Methods) *****
  public void accelerate(Integer amountToIncreaseBy) {
    speed = speed + amountToIncreaseBy;
  }

  public void decelerate() {
    // TODO YOUR CODE GOES HERE
  }


  // ***** Attributes (Instance variables) *****
  private Integer speed;

  // TODO YOUR INSTANCE VARIABLE GOES HERE
  }
  ```
