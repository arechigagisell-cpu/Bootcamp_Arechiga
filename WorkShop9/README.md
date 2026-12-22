Car Dealership API


Project Description
The Car Dealership API is a RESTful application built with Java, Spring Boot, and MySQL. It builds on my previous car dealership database workshop by allowing users to search, add, update, and delete vehicles through API endpoints instead of interacting directly with the database.
Technologies Used
- Java 17
- Spring Boot and Spring Initializr
- Spring Web MVC
- Spring Data JPA
- Maven
- MySQL Workbench
- Insomnia
- IntelliJ IDEA
- Git and GitHub
  Features
- View all vehicles in the database.
- Find a vehicle by VIN.
- Search by make, model, price range, year range, color, mileage range, and vehicle type.
- Add, update, and delete vehicles.
- Connect to an existing MySQL database using environment variables.
  Project Structure
  Layer	Responsibility
  Models	Represent the Vehicle and Dealership database entities.
  Repositories	Use JPA to retrieve and save information in MySQL.
  Services	Handle vehicle searches and CRUD business logic.
  Controllers	Receive HTTP requests and return API responses.
  API Endpoints
  Base URL: http://localhost:8080
  Method	Endpoint	Description
  GET	/vehicles	Retrieve all vehicles.
  GET	/vehicles/{vin}	Retrieve a vehicle by VIN.
  GET	/vehicles?make=Mercedes-Benz	Search by make.
  GET	/vehicles?color=Black	Search by color.
  GET	/vehicles?minPrice=20000&maxPrice=50000	Search by price range.
  POST	/vehicles	Add a new vehicle using a JSON body.
  PUT	/vehicles/{vin}	Update an existing vehicle using a JSON body.
  DELETE	/vehicles/{vin}	Delete a vehicle by VIN.
  Search Parameters
  All search parameters are optional and can be combined.
  Parameter	Description
  minPrice	Minimum vehicle price
  maxPrice	Maximum vehicle price
  make	Vehicle manufacturer
  model	Vehicle model
  minYear	Earliest model year
  maxYear	Latest model year
  color	Vehicle color
  minMiles	Minimum mileage
  maxMiles	Maximum mileage
  type	Vehicle type
 
## Get All Vehicles 
![Get All Vehicles](screenshots/get-all-vehicles.png)

## Adding a New Vehicle 
![Add Vehicle](screenshots/add-vehicle.png)
Interesting Piece of Code
One of the most interesting parts of my project was the search logic in the VehiclesService class.

if (color != null &&
!vehicle.getColor().equalsIgnoreCase(color)) {
continue;
}

I found this piece of code interesting because it allows the user to search for vehicles based on their preferences. I used a for loop and conditional statements to check each vehicle. If a vehicle does not match the selected color, the continue statement skips it. Checking for null also allows the user to search without providing every filter. This helped me understand how multiple search conditions can work together.
How to Run the Application
1. Make sure Java 17 and MySQL are installed.
2. Open the dealership database script in MySQL Workbench and set up the cardealershipdatabase database (or use your existing database).
3. Open the project in IntelliJ and allow Maven to load the dependencies.
4. Go to Run > Edit Configurations and configure the following environment variables:
   Variable	Example value
   DB_URL	jdbc:mysql://localhost:3306/cardealershipdatabase
   DB_USERNAME	root (or your MySQL username)
   DB_PASSWORD	Your own MySQL password
   Never commit your actual database password to GitHub.
5. Run CardealershipapiApplication.java.
6. In Insomnia, send a GET request to http://localhost:8080/vehicles.
   What I Learned
   While working on this project, I learned how to connect a Spring Boot application to a MySQL database and how the different application layers work together. I also learned how to use JPA repositories instead of manually writing SQL for every basic database operation, create REST API endpoints, and use Insomnia to test my application.
   Author

7.Gisell Arechiga — Year Up United, Application Development