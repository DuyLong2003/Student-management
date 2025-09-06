package com.ensah.core.bo;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

@Entity
@Table(name = "students")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "This field is required")
	@Column(name = "first_name", nullable = false)
	private String firstName;

	@NotBlank(message = "This field is required")
	@Column(name = "last_name", nullable = false)
	private String lastName;

	@NotBlank(message = "This field is required")
	@Pattern(regexp = "^[A-Z]{1}[0-9]{9}$", message = "The student ID must be 1 uppercase letter followed by 9 digits")
	@Column(name = "student_id", unique = true, nullable = false)
	private String studentId;

	@NotBlank(message = "This field is required")
	@Column(nullable = false)
	private String gender;

	@NotBlank(message = "This field is required")
	@Email(message = "Enter a valid email")
	@Column(unique = true, nullable = false)
	private String email;

	@NotBlank(message = "This field is required")
	@Column(nullable = false)
	private String address;

	@NotBlank(message = "This field is required")
	@Column(nullable = false)
	private String level;

	// Getters and Setters
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getStudentId() {
		return studentId;
	}

	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getLevel() {
		return level;
	}

	public void setLevel(String level) {
		this.level = level;
	}
}
