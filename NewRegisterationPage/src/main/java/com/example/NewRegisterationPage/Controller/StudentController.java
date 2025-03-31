package com.example.NewRegisterationPage.Controller;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.NewRegisterationPage.Model.AddResult;
import com.example.NewRegisterationPage.Model.StudentModel;
import com.example.NewRegisterationPage.Service.StudentService;

@Controller

public class StudentController {

	@Autowired
	StudentService service;

	@Autowired
	StudentService stdservice;

	@ModelAttribute("example")
	public List<String> product() {
		return List.of("Vignesh", "reddy", "goli");
	}

	@GetMapping("/")
	public String showing(Model model) {
		model.addAttribute("student", new StudentModel());
		return "register";
	}

	@PostMapping("/registration")
	public String regester(@ModelAttribute StudentModel model, Model show) {

		service.insert(model);

		show.addAttribute("message", "Student regester Succesfully");
		show.addAttribute("student", new StudentModel());
		return "register";
	}

	@GetMapping("/student-details")
	public String studentdetails(Model model) {
		List<StudentModel> studentslist = service.getallstudents();
		model.addAttribute("StudentsDetails", studentslist);
		return "student";
	}

	@GetMapping("/addstudent")
	public String addstudents(Model model) {
		model.addAttribute("student", new AddResult());
		return "addstudent";
	}

	@PostMapping("/addstudent")
	public String addstudent(@ModelAttribute AddResult model, Model show) {
		stdservice.addstudent(model);
		show.addAttribute("message", "Student add successfully");
		show.addAttribute("student", new AddResult());
		return "addstudent";
	}

	@GetMapping("/allstudent-deatils")
	public String retrivestudentdetails(@RequestParam(name = "emailid", required = false) String stdid, Model model) {
		List<AddResult> list;
		String error = "";
		if (stdid != null && !stdid.isEmpty()) {
			Optional<AddResult> result = service.searchbyid(stdid);
			if (result.isPresent()) {
				list = List.of(result.get());// show only searched students
			} else {
				list = service.retrivestudnet();// empty list when student was not found
				error = "please enter the correct email address";
			}
		} else {
			list = service.retrivestudnet();
		}
		List<AddResult> sortedList = list.stream().sorted(Comparator.comparingInt(AddResult::getBatch))
				.collect(Collectors.toList());

		model.addAttribute("details", sortedList);
		model.addAttribute("error", error);
		return "resultdetails";
	}

	@GetMapping("updatestudent/{emailid}")
	public String updatethedata(@PathVariable String emailid, Model model) {
		AddResult result = service.getbyid(emailid);
		model.addAttribute("vignesh", result);
		return "update-student";
	}

	@PostMapping("/updatestudent")
	public String updatestudent(@ModelAttribute AddResult result) {
		service.updatethedata(result);
		return "redirect:/allstudent-deatils";
	}

	@GetMapping("/deletestudent/{emailid}")
	public String deletestudent(@PathVariable String emailid, Model model) {
		System.out.println("emaild deletd :" + emailid);
		service.deleteByID(emailid);
		model.addAttribute("delete", "Succesfully stuedent get deleted");
		return "redirect:/allstudent-deatils";
	}

}
