package com.example.proiect_isi_an4.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

@Entity
@Table(name = "users")
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Prenumele este obligatoriu")
	@Size(min = 2, max = 50, message = "Prenumele trebuie să aibă între 2 și 50 de caractere")
	@Column(name = "first_name")
	private String firstName;
	
	@NotBlank(message = "Numele de familie este obligatoriu")
	@Size(min = 2, max = 50, message = "Numele de familie trebuie să aibă între 2 și 50 de caractere")
	@Column(name = "last_name")
	private String lastName;
	
	@NotBlank(message = "Numărul de telefon este obligatoriu")
	@Pattern(regexp = "^[0-9]{10}$", message = "Numărul de telefon trebuie să aibă 10 cifre")
	@Column(name = "phone_number", unique = true)
	private String phoneNumber;
	
	@NotBlank(message = "Email-ul este obligatoriu")
	@Email(message = "Formatul email-ului nu este valid")
	@Column(unique = true)
	private String email;
	
	@NotBlank(message = "Parola este obligatorie")
	@Size(min = 6, message = "Parola trebuie să aibă cel puțin 6 caractere")
	private String password;
	
	@Column(name = "average_rating", precision = 3, scale = 2)
	private BigDecimal averageRating = BigDecimal.ZERO;
	
	@Column(name = "total_reviews")
	private Integer totalReviews = 0;

	public User() {}
	
	public User(String firstName, String lastName, String phoneNumber, String email, String password) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.phoneNumber = phoneNumber;
		this.email = email;
		this.password = password;
	}

	public Long getId() { return id; }
	
	public String getFirstName() { return firstName; }
	public void setFirstName(String firstName) { this.firstName = firstName; }
	
	public String getLastName() { return lastName; }
	public void setLastName(String lastName) { this.lastName = lastName; }
	
	public String getPhoneNumber() { return phoneNumber; }
	public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
	
	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }
	
	public String getPassword() { return password; }
	public void setPassword(String password) { this.password = password; }
	
	public BigDecimal getAverageRating() { return averageRating; }
	public void setAverageRating(BigDecimal averageRating) { this.averageRating = averageRating; }
	
	public Integer getTotalReviews() { return totalReviews; }
	public void setTotalReviews(Integer totalReviews) { this.totalReviews = totalReviews; }
}

