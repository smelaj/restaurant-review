CREATE TABLE review(
id LONG PRIMARY KEY AUTO_INCREMENT,
restaurantName VARCHAR(255),
reviewText VARCHAR(2000),
stars INT,
restaurantType VARCHAR(255),
reviewDate DATE,
reviewTime TIME
);
