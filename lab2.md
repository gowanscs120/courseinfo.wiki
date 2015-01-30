# Lab 2

## Goals

* Become familiar with using objects
* Calling Constructors
* Calling methods
* passing parameters
* Classes vs Instance Objects

## Setup

1. Open Eclipse
1. Create a new Java Project (not a Project) named `{pipeline id}-lab2`.
1. Create a package `edu.sbcc.lab2`.
1. Create a class in your new package named `DrawingApplication` with a main method.
1. Create a class in your new package named `CarComponent`.
1. Copy the following code into your `CarComponent` class:

  ```java
  package edu.sbcc.lab2;

  import java.awt.Color;
  import java.awt.Graphics;
  import java.awt.Graphics2D;
  import java.awt.Rectangle;
  import java.awt.geom.Ellipse2D;
  import java.awt.geom.Line2D;

  import javax.swing.JComponent;

  public class CarComponent extends JComponent{

    public void paintComponent(Graphics g) {

      Graphics2D g2 = (Graphics2D) g;

      Ellipse2D.Double ellipse = new Ellipse2D.Double(5,10,50,50);
      g2.setColor(Color.BLACK);
      g2.draw(ellipse);

      Line2D.Double line = new Line2D.Double(5,150,80,150);
      g2.setColor(Color.RED);
      g2.draw(line);

      g2.setColor(Color.BLUE);
      g2.drawString("Car",5,175);

      Rectangle rectangle = new Rectangle(5,70,50,50);
      g2.fill(rectangle);
      g2.draw(rectangle);

    }
  }
  ```

1. Copy the following code into your `DrawingApplication` class's main method:

  ```java
  JFrame frame = new JFrame();
  frame.setSize(150,250);
  frame.setTitle("Fun with Cars");
  frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

  CarComponent component = new CarComponent();
  frame.add(component);

  frame.setVisible(true);
  ```

1. Run the application.

## Assignment

Change the code inside the `paintComponent` method of your `CarComponent` class to draw a car.

I have provided the example code to show you how to change color, draw a line, draw a rectangle, and draw an ellipse.

## Hints

Mouse over method names in eclipse to get a description of how to use the method.

Google java api for each class name to figure out what methods are available and figure out related classes.

## Notes

Notice how you call the same method `draw` on the `Graphics` object called `g2` and yet we pass different kinds of shapes to it.

## Debugger

Play with the debugger. Set a breakpoint in your main method on instantiation of your CarComponent object and use the step into button instead of the step over method.

## Turn-in

Use the export and turn-in method from lab 1 to submit your assignment when you are done playing around.
