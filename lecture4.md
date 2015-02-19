# Lecture 4 Notes

We finished our discussion on object fundamentals.

The emphasis was on:

1. Review of instance variables, local variables, classes, instance objects, constructors and uml.
1. methods
1. mutators and accessors
1. setters and getters
1. class variables

## Review of instance variables, local variables, classes and instance objects

We reviewed the fundamentals we've been covering for the last four weeks. Make sure you understand the following concepts:

* classes
* instance objects
* instance variables
* local variables
* uml
* constructors

These concepts are critical to the rest of the course. If these things are still unclear make sure you review them and get some extra practice by doing the exercises in the book.

## methods

The format for defining a method in java:

{security modifier} {return type} {meaningful identifier} ({parameters...}) {
  {return statement - if returning something}
}

Examples:

```java
public Account findAccount(int accountID) {

// return statement returns an instance of the same type as the return type
  return new Account(accountID);
}

public void setName(String name) {

  // No return statement since return-type is void
}
```

You should always explicitly declare your security modifier in this course.

## mutators and accessors

The book talks about mutators and accessor. This is a general classification of methods.

A mutators changes the state of an object and an accessor only "accesses" the current state of an object.

Example:

```java
public class Car {
  private int velocity;
  private int fuel;
  private int milesDrivenThisTrip;
  private int fuelUsedThisTrip;

  // mutator method that changes the state of the object via its fuel instance variable
  public void addFuel(int amountOfFuel) {
    fuel += amountOfFuel;
  }

  // accessor method that only access the state of the object
  public double calculateMPG() {
    return milesDrivenThisTrip / fuelUsedThisTrip;
  }
}
```

## setters and getters

Setters and getters are specific types of mutators and accessors respectively. Since all our instance variables are private we often want to provide some way to set their state and get their state.

The naming convention we will follow is:

set{Instance Variable Name} and get{Instance Variable Name}

Setters always have a return type of void and take a parameter, the value to set the instance variable to.

Getters always have a return type of the same type as the instance variable and never take any parameters.

Examples:

```java
public class Car {

  private int fuel;

  // setter - void return type, and parameter
  public void setFuel(int fuel) {
    this.fuel = fuel;
  }

  // getter int return type, and no parameters
  public int getFuel() {
    return fuel;
  }
}
```

## class variables and methods

Remember that instance variables belong to object, local variables belong to methods.

We learned a new variable called class variables which belong to classes.

Class variables are usually public in contrast to instance variables.

To define a class variables and methods we use the keyword: `static`.

Example:

```java
public class Math {
  // class variable
  public static double PI = 3.14;

  // instance variable
  private double number = 5;

  // class method
  public static double random() {
    return 0.1;
  }

  // instance method
  public double getNumber() {
    return number;
  }
}
```

We access class variables and methods via the class name instead of the object name.

```java
// class variable access
System.out.println(Math.PI);

// class method access
System.out.println(Math.random());

// instance method access
Math myMath = new Math();
System.out.println(myMath.getNumber());
```

Keep in mind that since class variables belong to the class there is only one of em. There are not different instance of them like instance objects have. Therefore if you change it in one place everyone who accesses the class variable will see the change.


## Code Example

To show you some example code of real world application we read through some uml diagrams and code in class.

Namely I want you to recognize the key concepts you have learned:

* `new` keyword
* instance variables that are private
* setters and getters
* constructors

Example code (don't worry if you don't understand all the code, just pick out the concepts we've talked about):

```java
package com.hgdata.ec2.creator;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.ec2.AmazonEC2Client;
import com.amazonaws.services.ec2.model.CreateTagsRequest;
import com.amazonaws.services.ec2.model.IamInstanceProfileSpecification;
import com.amazonaws.services.ec2.model.InstanceNetworkInterfaceSpecification;
import com.amazonaws.services.ec2.model.RunInstancesRequest;
import com.amazonaws.services.ec2.model.RunInstancesResult;
import com.amazonaws.services.ec2.model.ShutdownBehavior;
import com.amazonaws.services.ec2.model.Tag;
import com.hgdata.ec2.request.CreateInstanceRequest;

/**
 * Encapsulates the instance creation process for the specific use case of creating an ec2 instance from glassfish and
 * running a script in that instance. The ec2 instance will have the same access and permissions to resources as the
 * gf-production. The created instance will have a public IP associated with it for easy access, and will terminate upon
 * shutdown, destroying the root EBS volume. These behaviors are not configurable.
 * <p>
 * <p>
 * Example Usage:
 *
 * <blockquote>
 *
 * <pre>
 *
 * Script script = new ShellScript.Builder().withJarLocation(bucket, key).withJarRunCommand(&quot;java -jar &quot; + testFilename1)
 * 		.withShutdown(true).build();
 *
 * CreateInstanceRequest request = new CreateInstanceRequest.Builder().withInstanceName(&quot;ec2-creator test instance&quot;)
 * 		.withScript(script).build();
 *
 * InstanceCreator creator = new InstanceCreator();
 * CreateInstanceResult result = creator.create(request);
 *
 * System.out.println(result);
 *
 * </pre>
 *
 * </blockquote>
 *
 * @author Arnold David Gowans Jr.
 *
 */
public class InstanceCreator {

  /**
   * Default constructor sets up credentials and Oregon region (only region supported currently).
   */
  public InstanceCreator() {
    AWSCredentials credentials = new BasicAWSCredentials();
    ec2Client = new AmazonEC2Client(credentials);
    Regions region = Regions.US_WEST_2; // testing only
    com.amazonaws.regions.Region regionAWS = com.amazonaws.regions.Region.getRegion(region);
    ec2Client.setRegion(regionAWS);
  }

  /**
   * Creates and instance with configured request parameters and hard coded constraints.
   *
   * @param request
   *            the request information used to setup the instance
   * @return the results of the creation process including any errors that may have occured
   */
  public CreateInstanceResult create(CreateInstanceRequest request) {

    List<Exception> errors = new ArrayList<Exception>();
    RunInstancesResult runInstanceResult = null;
    String instanceId = null;

    try {
      // only single security group used to allow traffic between machine and gf/rds/es
      Collection<String> securityGroupIds = new ArrayList<String>();
      securityGroupIds.add(request.getSecurityGroup());

      // used only for vpc and have to provide public ip address so server can access repositories and aws
      // services
      InstanceNetworkInterfaceSpecification networkInterfaces = new InstanceNetworkInterfaceSpecification()
          .withAssociatePublicIpAddress(true).withGroups(securityGroupIds)
          .withSubnetId(request.getSubnetId()).withDeviceIndex(0);

      // profile to allow using aws services as this iam user
      IamInstanceProfileSpecification iamInstanceProfile = new IamInstanceProfileSpecification().withArn(request
          .getIamInstanceProfileArn());

      // set configurable settings via request
      RunInstancesRequest runInstancesRequest = new RunInstancesRequest().withUserData(request.getUserData())
          .withImageId(request.getImageId()).withKeyName(request.getKeyName())
          .withInstanceType(request.getInstanceType()).withMinCount(1).withMaxCount(1)
          .withNetworkInterfaces(networkInterfaces).withIamInstanceProfile(iamInstanceProfile)
          .withInstanceInitiatedShutdownBehavior(ShutdownBehavior.Terminate)
          .withBlockDeviceMappings(request.getBlockDeviceMapping());

      // run instance
      runInstanceResult = ec2Client.runInstances(runInstancesRequest);

      // name instance
      instanceId = runInstanceResult.getReservation().getInstances().get(0).getInstanceId();
      List<Tag> tags = new ArrayList<Tag>();
      tags.add(new Tag().withKey("Name").withValue(request.getInstanceName()));
      List<String> resources = new ArrayList<String>();
      resources.add(instanceId);
      CreateTagsRequest createTagsRequest = new CreateTagsRequest().withTags(tags).withResources(resources);
      ec2Client.createTags(createTagsRequest);
    } catch (Exception e) {
      // problems occured with actually setting up and running the instance or naming the instance
      errors.add(e);
    }

    // build up results object
    CreateInstanceResult result = new CreateInstanceResult(runInstanceResult, instanceId,
        request.getInstanceName(), errors);

    return result;
  }

  private AmazonEC2Client ec2Client;
}
```

## Lecture Slides

![slide1](cs120lecture4.001.png)
![slide2](cs120lecture4.002.png)
![slide3](cs120lecture4.003.png)
![slide4](cs120lecture4.004.png)
![slide5](cs120lecture4.005.png)
