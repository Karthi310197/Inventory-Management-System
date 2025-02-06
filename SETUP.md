TODO: Special setup notes.


Industry Project Completed

Based on the UML design, the Inventory Management and POS application has been developed based o swing Interface.
----------------------------------------------------------------------------------------
****Special setup:

**JSON File for Input:
The application uses a JSON file for input. This file must be present on the computer. 
Using JFileChooser, users can select the file to load and create the inventory. 
I have attached the JSON file to GitLab, markers can make use of it and it can also be stored locally.**


**Gson for File Handling:
The application uses Gson for file handling, so the Gson dependency must be added to build.gradle.

Add this dependency in build.gradle:
gradle
dependencies {
implementation("com.google.code.gson:gson:2.10.1") // Use the latest version
}******

--------------------------------------------------------------------------------------------


How It Works:

When Main.java is executed, the application starts, and a welcome screen appears.

The welcome screen provides two options:

1.Open – Select this option if an existing JSON file contains stored inventory products.
2.Create New File – Choose this option to create a new file for storing products, which will be used in the Inventory Manager and POS.


After that, the second screen opens with the following three options:

1.Close - closing the file store
2.Inventory Manager – Used for adding, editing, and deleting products.
3.POS (Point of Sale) – Used for checkout and receipt generation.

Once the checkout is completed, a receipt is generated. 
This automatically triggers JFileChooser, allowing the user to save the receipt to local storage.

The users can also navigate between Inventory and POS back button is provided.
Filter and search option added in the Inventory.
