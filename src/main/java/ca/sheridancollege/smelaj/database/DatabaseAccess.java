package ca.sheridancollege.smelaj.database;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;

import ca.sheridancollege.smelaj.beans.Review;

@Repository
public class DatabaseAccess {

	@Autowired
	private NamedParameterJdbcTemplate jdbc;

	public void insertReview(Review review) {
		String query = "INSERT INTO review(restaurantName, reviewText, stars, restaurantType, reviewDate, reviewTime) "
				+ "VALUES (:restaurantName, :reviewText, :stars, :restaurantType, :reviewDate, :reviewTime)";

		MapSqlParameterSource namedParameters = new MapSqlParameterSource()
				.addValue("restaurantName", review.getRestaurantName())
				.addValue("reviewText", review.getReviewText())
				.addValue("stars", review.getStars())
				.addValue("restaurantType", review.getRestaurantType())
				.addValue("reviewDate", review.getReviewDate())
				.addValue("reviewTime", review.getReviewTime());

		if (jdbc.update(query, namedParameters) > 0) {
			System.out.println("Review inserted successfully.");
		} else {
			System.out.println("Failed to insert Review");
		}
	}

	public List<Review> getAllReviews() {
		String query = "SELECT * FROM review";

		return jdbc.query(query, new BeanPropertyRowMapper<Review>(Review.class));
	}

	public List<Review> getReviewById(Long id) {
		String query = "SELECT * FROM review WHERE id = :id";

		MapSqlParameterSource namedParameters = new MapSqlParameterSource()
				.addValue("id", id);

		return jdbc.query(query, namedParameters, new BeanPropertyRowMapper<Review>(Review.class));
	}

	public void updateReview(Review review) {
		String query = "UPDATE review SET restaurantName = :restaurantName, reviewText = :reviewText, "
				+ "stars = :stars, restaurantType = :restaurantType WHERE id = :id";

		MapSqlParameterSource namedParameters = new MapSqlParameterSource()
				.addValue("id", review.getId())
				.addValue("restaurantName", review.getRestaurantName())
				.addValue("reviewText", review.getReviewText())
				.addValue("stars", review.getStars())
				.addValue("restaurantType", review.getRestaurantType());

		jdbc.update(query, namedParameters);
	}

	public void deleteReviewById(Long id) {
		String query = "DELETE FROM review WHERE id = :id";

		MapSqlParameterSource namedParameters = new MapSqlParameterSource()
				.addValue("id", id);

		if (jdbc.update(query, namedParameters) > 0) {
			System.out.println("Deleted review " + id);
		}
	}
}
