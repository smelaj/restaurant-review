package ca.sheridancollege.smelaj.beans;

import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.format.annotation.DateTimeFormat;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor

public class Review {
	private Long id;
	private String restaurantName;
	private String reviewText;
	private Integer stars;
	private String restaurantType;
	@DateTimeFormat(pattern="yyyy-MM-dd")
	private LocalDate reviewDate;
	@DateTimeFormat(pattern="HH:mm")
	private LocalTime reviewTime;
	
	

}
