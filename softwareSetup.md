# Software Setup

If you would like to setup your own computer or laptop like the lab computers you will to install and configure the following:

* Java JDK
* Eclipse IDE
* Gradle
* Git

# Detailed Instructions for Windows 8

1. Install [Java SE JDK](http://www.oracle.com/technetwork/java/javase/downloads/index.html) 7 (latest rev/update). Just get the SDK, not Netbeans or JavaFX, or Java EE.
1. Install [Eclipse IDE for Java Developers](www.eclipse.org/downloads)
  * Download, then unzip, then move the eclipse directory to the `C:\Program Files` directory.
  * Launch eclipse.exe by right-clicking and using Run as administrator.
  * Setup JDK support
    * Window | Preferences | Java | Installed JREs... Click Add...
    * Browse `C:\Program Files\Java\jdk1.7.0` (Also note that your dir may not be the same as mine - e.g. if your jdk is a newer version).
    * Set the JRE name to jdk1.7.0 (or whatever your version is)
    * Click OK
    * Back in the Installed JRE's list, check jdk1.7.0 to make it the default. Click OK.
1. Install Gradle in Eclipse
  * Start Eclipse
  * Click Help menu at the top
  * Click Eclipse Marketplace...
  * After *Find:* type `gradle` and hit the enter key on the keyboard.
  * The top choice should be *Gradle IDE Pack x.x.x, x.xx*.
  * Click Install.
  * Follow the installation instructions and accept the license agreement.
  * When asked to restart eclipse click *Yes*.
1. Install Git
  * Download git [here](windows.github.com)
  * Double click the Installer
