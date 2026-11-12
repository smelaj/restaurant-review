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
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		
		String query = "INSERT INTO review(restaurantName, reviewText, stars, restaurantType, reviewDate, reviewTime) VALUES (:restaurantName, :reviewText, :stars, :restaurantType, :reviewDate, :reviewTime)";
		namedParameters.addValue("restaurantName", review.getRestaurantName())
		.addValue("reviewText", review.getReviewText())
		.addValue("stars", review.getStars())
		.addValue("restaurantType", review.getRestaurantType())
		.addValue("reviewDate", review.getReviewDate())
		.addValue("reviewTime", review.getReviewTime());
		
		int rowsAffected = jdbc.update(query, namedParameters);
		
		
	    if (rowsAffected > 0) {
	        System.out.println("Review inserted successfully.");
	    } else {
	        System.out.println("Failed to insert Review");
	    }
		
		
	}
	
	public List<Review> getAllReviews(){
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		
		String query = "SELECT * from review";
		return jdbc.query(query, namedParameters, new BeanPropertyRowMapper<Review>(Review.class));
	}
	
	public void deleteReviewById(Long id) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		String query = "DELETE FROM review WHERE id = :id";
		
		namedParameters.addValue("id", id);
		if (jdbc.update(query, namedParameters) > 0)
			
		System.out.println("Deleted review " + id);
		}

	public List<Review> getReviewById(Long id) {
		MapSqlParameterSource namedParameters = new MapSqlParameterSource();
		
		String query = "SELECT * FROM review WHERE id = :id";
		
		namedParameters.addValue("id", id);
		
		return jdbc.query(query, namedParameters, 
				
		new BeanPropertyRowMapper<Review>(Review.class));
	}
}
