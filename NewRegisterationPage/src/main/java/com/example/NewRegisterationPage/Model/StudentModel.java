package com.example.NewRegisterationPage.Model;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "student")
public class StudentModel {

	@Id
	@Column(name = "emailid")
	private String emailid;
	@Column(name = "firstname")
	private String firstname;
	@Column(name = "lastname")
	private String lastname;

	@Column(name = "village")
	private String village;
	@Column(name = "state")
	private String state;
	@Column(name = "mobile")
	private String mobile;
	@Column(name = "course")
	private String course;
	@Column(name = "join_date")
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	private LocalDate joinDate;

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	public String getEmailid() {
		return emailid;
	}

	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}

	public String getVillage() {
		return village;
	}

	public void setVillage(String village) {
		this.village = village;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getCourse() {
		return course;
	}

	public void setCourse(String course) {
		this.course = course;
	}

	public LocalDate getJoinDate() {
		return joinDate;
	}

	public void setJoinDate(LocalDate joinDate) {
		this.joinDate = joinDate;
	}

	public StudentModel(String firstname, String lastname, String emailid, String village, String state, String mobile,
			String course, LocalDate joinDate) {
		super();
		this.firstname = firstname;
		this.lastname = lastname;
		this.emailid = emailid;
		this.village = village;
		this.state = state;
		this.mobile = mobile;
		this.course = course;
		this.joinDate = joinDate;
	}

	public StudentModel() {

	}
}
