package com.example.NewRegisterationPage.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.NewRegisterationPage.Model.AddResult;
import com.example.NewRegisterationPage.Model.StudentModel;
import com.example.NewRegisterationPage.Repository.AddstudentRepo;
import com.example.NewRegisterationPage.Repository.StudentRepo;

@Service
public class StudentService {

	@Autowired
	StudentRepo repo;

	@Autowired
	AddstudentRepo stdrepo;

	public StudentModel insert(StudentModel model) {

		return repo.save(model);
	}

	public List<StudentModel> getallstudents() {
		return repo.findAll();
	}

	public AddResult addstudent(AddResult student) {
		return stdrepo.save(student);
	}

	public List<AddResult> retrivestudnet() {
		return stdrepo.findAll();
	}

	// update
	public AddResult getbyid(String emailid) {
		return stdrepo.findById(emailid).orElseThrow(() -> new RuntimeException("No result is found for these id"));

	}

//updating data
	public AddResult updatethedata(AddResult result) {
		return stdrepo.save(result);
	}

	public void deleteByID(String emailid) {
		System.out.println("email id deletd :" + emailid);
		repo.deleteById(emailid);
	}

	public Optional<AddResult> searchbyid(String emailid) {
		return stdrepo.findById(emailid);
	}
}
