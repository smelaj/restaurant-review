package ca.sheridancollege.smelaj;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import ca.sheridancollege.smelaj.beans.Review;
import ca.sheridancollege.smelaj.database.DatabaseAccess;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional // undoes each test's database changes
class ReviewControllerTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private DatabaseAccess da;

	@Test
	void indexShowsFormAndReviews() throws Exception {
		mockMvc.perform(get("/"))
				.andExpect(status().isOk())
				.andExpect(view().name("index"))
				.andExpect(model().attributeExists("review", "reviewList"));
	}

	@Test
	void insertSavesReviewWithDateAndTime() throws Exception {
		int before = da.getAllReviews().size();

		mockMvc.perform(post("/insertReview")
				.param("restaurantName", "Test Diner")
				.param("reviewText", "Great pancakes")
				.param("stars", "5")
				.param("restaurantType", "Breakfast"))
				.andExpect(redirectedUrl("/"));

		assertEquals(before + 1, da.getAllReviews().size());

		Review saved = da.getAllReviews().stream()
				.filter(r -> "Test Diner".equals(r.getRestaurantName()))
				.findFirst()
				.orElseThrow();
		assertEquals("Great pancakes", saved.getReviewText());
		assertEquals(5, saved.getStars());
		assertNotNull(saved.getReviewDate());
		assertNotNull(saved.getReviewTime());
	}

	@Test
	void deleteRemovesReview() throws Exception {
		Long id = da.getAllReviews().get(0).getId();

		mockMvc.perform(get("/deleteReviewById/{id}", id))
				.andExpect(redirectedUrl("/"));

		assertTrue(da.getReviewById(id).isEmpty());
	}

	@Test
	void editLoadsReviewIntoForm() throws Exception {
		Review existing = da.getAllReviews().get(0);

		mockMvc.perform(get("/editReviewById/{id}", existing.getId()))
				.andExpect(status().isOk())
				.andExpect(view().name("index"))
				.andExpect(model().attribute("review", existing));
	}

	@Test
	void unknownIdReturnsNoReview() {
		assertTrue(da.getReviewById(-1L).isEmpty());
	}
}
