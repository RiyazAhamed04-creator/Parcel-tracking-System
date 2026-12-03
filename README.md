<p>PARCEL TRACKING SYSTEM — VS CODE READY PROJECT
Java Swing + JDBC + MySQL

BEFORE RUNNING
1. Install JDK 17 or newer.
2. Install MySQL Server and start the MySQL service.
3. Install VS Code and the "Extension Pack for Java".
4. Install Apache Maven (or use a VS Code setup that has Maven support).
5. Internet is needed on the first Maven build so Maven can download MySQL Connector/J.

STEP 1 — EXTRACT AND OPEN
Extract this ZIP.
In VS Code choose File > Open Folder.
Select the extracted folder named ParcelTrackingSystem_VSCode.
Open the folder containing pom.xml (not just the src folder).
Wait for VS Code/Maven to finish importing and downloading dependencies.

STEP 2 — CREATE THE DATABASE
Open MySQL Workbench and connect to your MySQL server.
Open setup.sql from this project, then click the lightning bolt to execute it.
Check with:
    USE parcel_tracking;
    SHOW TABLES;
You must see the table named parcels.

STEP 3 — SET YOUR MYSQL PASSWORD
Open:
    src/main/java/DB.java
Change:
    private static final String PASSWORD = "YOUR_MYSQL_PASSWORD";
to the password that successfully connects as root in MySQL Workbench.
Save the file.

STEP 4 — RUN IN VS CODE
Option A:
Open src/main/java/ParcelUI.java and click Run above the main method.

Option B:
Open Run and Debug (Ctrl+Shift+D), choose:
    Run Parcel Tracking System
and press the green start button.

Option C — Terminal (from the folder containing pom.xml):
    mvn clean compile
    mvn exec:java

IMPORTANT
- The project uses Maven to fetch MySQL Connector/J automatically.
- Do not copy the old Parking Management System files into this project.
- Keep DB.java, Parcel.java, ParcelService.java and ParcelUI.java in
  src/main/java.
- If Maven cannot download dependencies, check internet access and Maven setup.
- MySQL Workbench connection names are not database usernames. The USER
  value in DB.java must be a real MySQL account, and PASSWORD must match it.

DEMO TEST
Add a parcel:
    Tracking ID: PT1003
    Sender: Riyaz
    Receiver: Arjun
    Source: Hyderabad
    Destination: Mumbai
    Type: Package
Then use Track Parcel, Update Status, and All Parcels tabs.

TROUBLESHOOTING
"Table 'parcel_tracking.parcels' doesn't exist":
    Execute setup.sql in MySQL Workbench.

"Access denied for user 'root'":
    Correct USER/PASSWORD in DB.java.

"No suitable driver" or "MySQL Connector/J is missing":
    Wait for Maven dependency download; confirm pom.xml contains
    mysql-connector-j and VS Code opened the project root folder.

"Duplicate entry":
    Use a different Tracking ID, for example PT1004.</p>
