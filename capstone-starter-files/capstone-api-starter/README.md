# Pretty in Threads 🎀

## Project Overview

Pretty in Threads is an e-commerce clothing store developed
as part of my Year Up United Java capstone project.

The purpose of this project was to improve an existing Spring
Boot application by implementing backend features, identifying
and fixing bugs, and testing REST API endpoints.

I also customized the frontend to create a personalized
clothing boutique with a blush pink and cream theme.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Spring Security
- MySQL
- REST API
- JWT Authentication
- JUnit
- Mockito
- Insomnia
- HTML, CSS, and JavaScript
- Git and GitHub
- IntelliJ IDEA

## Application Features

- Browse clothing products
- View product categories
- Filter products by category
- Filter products by price range
- Filter products by color
- User registration and login
- Administrator authorization
- Category management
- Product inventory management

## Phase 1 - Category Management

Implemented the CategoriesController and CategoryService
to allow users to retrieve categories and administrators
to manage them.

### REST API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /categories | Retrieve all categories |
| GET | /categories/{id} | Retrieve a category by ID |
| GET | /categories/{id}/products | Retrieve products by category |
| POST | /categories | Create a category |
| PUT | /categories/{id} | Update a category |
| DELETE | /categories/{id} | Delete a category |

Only administrators can create, update, or delete categories.

## Phase 2 - Bug Fixes

### Bug 1 - Incorrect Product Search Results

The search method was only returning featured products.

I removed the unnecessary featured product filter so
that all matching products could appear in search results.

### Bug 2 - Product Stock Not Updating

The product update method was missing a statement to
update the stock quantity.

I added the missing stock setter to ensure that updated
inventory quantities are saved correctly.

## Unit Testing

I created ProductServiceTest.java using JUnit and Mockito.

The following tests were implemented:

- searchShouldReturnAllProducts()
- updateShouldSaveStock()

Both tests were used to reproduce the original bugs
and verify that the fixes worked.

## API Testing

I used Insomnia to test:

- GET, POST, PUT, and DELETE requests
- Category CRUD operations
- Administrator permissions
- Product search and filtering
- Product stock updates
- HTTP response status codes

## Frontend Customization

I personalized the existing clothing store by adding:

- Pretty in Threads branding
- A custom boutique logo
- A blush pink and cream color palette
- Rounded product cards
- Improved product images and spacing
- Styled filters and buttons
- Hover animations

## Application Architecture

The backend follows a layered architecture:

Controller → Service → Repository → MySQL Database

This structure separates API requests, business logic,
and database operations.

## How to Run the Application

1. Open the backend project in IntelliJ IDEA.
2. Execute the clothing store SQL script in MySQL Workbench.
3. Configure your local database connection.
4. Run ECommerceApplication.java.
5. Test the API using Insomnia at localhost:8080.
6. Open the clothing store frontend index.html.

## Challenges

One challenge was identifying why products were missing
from the search results.

Another challenge was understanding why the stock quantity
was not updating even though the API returned a successful
response.

I used debugging, SQL queries, unit tests, and Insomnia
to investigate and resolve these issues.

## Known Limitations

- Shopping cart functionality requires further investigation.
- Some starter product data and images need refinement.
- A complete regression test run still needs to be verified.

## What I Learned

Through this project, I improved my understanding of
Spring Boot, REST APIs, database integration, authorization,
debugging, and unit testing.

I also gained experience working with existing code and
using GitHub to manage and document my development progress.


Gisell Arechiga

Year Up United | Application Development