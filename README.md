# Restaurant Reviews

A Spring Boot web application that lets you leave, edit, and delete reviews for restaurants. Built as a school project at Sheridan College.

![Restaurant Reviews page](screenshot.png)

## Features

- View all restaurant reviews in a table (restaurant, review text, star rating, cuisine type, date, and time)
- Post a new review with a restaurant name, review text, a 1-5 star rating, and a restaurant type
- Edit an existing review, keeping its original date and time
- Delete a review
- Date and time are recorded automatically when a review is posted
- Comes pre-loaded with sample reviews so the page isn't empty on first launch

## Tech Stack

- **Java 25**
- **Spring Boot 4.1.1** (Spring MVC)
- **Spring JDBC** (`NamedParameterJdbcTemplate`) for database access
- **Thymeleaf** for server-side HTML templates
- **H2** in-memory database
- **Lombok** to reduce boilerplate in the model class
- **Bootstrap 5** (loaded from a CDN) for styling
- **JUnit** with Spring Boot Test and MockMvc
- **Maven** (wrapper included)

## Getting Started

### Prerequisites

- JDK 25 installed
- If you open the project in Eclipse or IntelliJ, set up Lombok support

### Run the application

```bash
git clone https://github.com/smelaj/restaurant-review.git
cd restaurant-review
sh mvnw spring-boot:run
```

On Windows, use `.\mvnw.cmd spring-boot:run` instead.

Then open [http://localhost:8080](http://localhost:8080) in your browser.

### Run the tests

```bash
sh mvnw test
```

On Windows, use `.\mvnw.cmd test`. The tests cover loading the page, adding and deleting reviews, loading a review for editing and looking up an unknown ID.

## Database

The app uses an in-memory H2 database, so no setup is needed. The table is created from `schema.sql` and filled with sample data from `data.sql` on every startup. Data you add is lost when the app stops.

The H2 console is enabled at [http://localhost:8080/h2-console](http://localhost:8080/h2-console) with JDBC URL `jdbc:h2:mem:testdb`.

## Project Structure

```
src/
├── main/
│   ├── java/ca/sheridancollege/smelaj/
│   │   ├── A1JohnSmela.java          # Application entry point
│   │   ├── beans/Review.java         # Review model (Lombok)
│   │   ├── controllers/              # ReviewController (routes)
│   │   └── database/                 # DatabaseAccess (JDBC queries)
│   └── resources/
│       ├── templates/index.html      # Thymeleaf page
│       ├── schema.sql                # Table definition
│       ├── data.sql                  # Sample reviews
│       └── application.properties
└── test/java/                        # Tests
```

## Routes

| Method | Path                     | Description                          |
|--------|--------------------------|--------------------------------------|
| GET    | `/`                      | Show all reviews and the review form |
| POST   | `/insertReview`          | Add a new review or update one       |
| GET    | `/editReviewById/{id}`   | Load a review into the form to edit  |
| GET    | `/deleteReviewById/{id}` | Delete a review                      |

## Possible Improvements

- Add input validation (e.g. required fields, bounds on the star rating)
- Handle requests to edit a review that doesn't exist
- Use POST or DELETE requests for deleting, rather than links
- Add a test for saving an edited review
- Switch to a file-based or external database so data persists

## Author

John Smela - [GitHub](https://github.com/smelaj)
