🍵 The Little Matcha Club
The Little Matcha Club is a Java console application that simulates ordering at a café. Customers can build a sandwich, choose a signature sandwich, add a matcha drink or dessert, and save a receipt after checkout. I built this project for my Java capstone to practice object-oriented programming and file handling.
Features
- Build a custom sandwich by choosing a size, bread, toppings, extra portions, and whether to toast it.
- Customize one of three signature sandwiches Tokyo Club, Golden Croissant, or Garden Club.
- Add drinks or desserts to an order or buy them on their own.
- Get one drink included per sandwich. The app applies the combo to eligible drinks in the order they were added.
- Edit sandwich toppings at checkout and review the updated total before confirming or canceling.
- Save confirmed orders as text files and reopen them using View Past Receipts.

Run in IntelliJ IDEA
1. Open the project folder containing pom.xml.
2. Set the Project SDK to Java 17 and let IntelliJ load the Maven project.
3. Open src/main/java/org/example/Main.java.
4. Click the green Run arrow next to main(), then enter your choices in the Run console.
   Confirmed orders are saved in the receipts/ folder under the application's working directory.