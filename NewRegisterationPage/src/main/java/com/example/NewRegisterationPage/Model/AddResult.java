package com.example.NewRegisterationPage.Model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "addstudent")
public class AddResult {

	@Column(name = "firstname")
	private String firstname;
	@Column(name = "mobile")
	private String mobile;
	@Id
	@Column(name = "emailid")
	private String emailid;
	@Column(name = "fee")
	private Double fee;
	@Column(name = "paid")
	private Double paid;
	@Column(name = "batch")
	private Integer batch;
	@Column(name = "marks")
	private Integer marks;

	public String getFirstname() {
		return firstname;
	}

	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}

	public String getEmailid() {
		return emailid;
	}

	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}

	public Double getFee() {
		return fee;
	}

	public void setFee(Double fee) {
		this.fee = fee;
	}

	public Double getPaid() {
		return paid;
	}

	public void setPaid(Double paid) {
		this.paid = paid;
	}

	public Integer getBatch() {
		return batch;
	}

	public void setBatch(Integer batch) {
		this.batch = batch;
	}

	public Integer getMarks() {
		return marks;
	}

	public void setMarks(Integer marks) {
		this.marks = marks;
	}

	public AddResult(String firstname, String mobile, String emailid, Double fee, Double paid, Integer batch,
			Integer marks) {
		super();
		this.firstname = firstname;
		this.mobile = mobile;
		this.emailid = emailid;
		this.fee = fee;
		this.paid = paid;
		this.batch = batch;
		this.marks = marks;
	}

	public AddResult() {

	}
}
