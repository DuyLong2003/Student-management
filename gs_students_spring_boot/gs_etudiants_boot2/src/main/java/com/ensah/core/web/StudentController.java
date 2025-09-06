package com.ensah.core.web;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import com.ensah.core.bo.Student;
import com.ensah.core.services.IStudentService;

import jakarta.validation.Valid;

@Controller
public class StudentController {

	@Autowired
	IStudentService iStudentService;

	private Map<String, String> levelList = new HashMap<>();

	@GetMapping("/")
	public String homeRedirect() {
		// redirect về trang thêm student
		return "redirect:/showForm";
	}

	public StudentController() {
		levelList.put("ID", "ID");
		levelList.put("GI", "GI");
		levelList.put("TDIA", "TDIA");
	}

	@RequestMapping("/showForm")
	public String showForm(Model model) {
		model.addAttribute("studentModel", new Student());
		model.addAttribute("levelList", levelList);
		model.addAttribute("studentList", iStudentService.getAllStudents());
		return "form"; // JSP: /WEB-INF/jsp/view/form.jsp
	}

	@PostMapping("/addStudent")
	public String addOrUpdateStudent(
			@Valid @ModelAttribute("studentModel") Student st,
			BindingResult b,
			Model model) {

		if (b.hasErrors()) {
			model.addAttribute("levelList", levelList);
			model.addAttribute("studentList", iStudentService.getAllStudents());
			model.addAttribute("errorMsg", "Invalid student data.");
			return "form";
		} else {
			if (st.getId() == null) {
				iStudentService.addStudent(st);
				model.addAttribute("infoMsg",
						"Student " + st.getFirstName() + " " + st.getLastName() + " has been added successfully.");
			} else {
				iStudentService.updateStudent(st);
				model.addAttribute("infoMsg",
						"Student " + st.getFirstName() + " " + st.getLastName() + " has been updated successfully.");
			}

			model.addAttribute("studentModel", new Student());
			model.addAttribute("levelList", levelList);
			model.addAttribute("studentList", iStudentService.getAllStudents());
			return "form";
		}
	}

	@GetMapping("/deleteStudent/{id}")
	public String deleteStudent(@PathVariable("id") Long id, Model model) {
		iStudentService.deleteStudent(id);

		model.addAttribute("studentModel", new Student());
		model.addAttribute("infoMsg", "Student deleted successfully.");
		model.addAttribute("studentList", iStudentService.getAllStudents());
		model.addAttribute("levelList", levelList);

		return "form";
	}

	@GetMapping("/updateStudentForm/{id}")
	public String updateStudent(@PathVariable("id") Long id, Model model) {
		Student s = iStudentService.getStudentById(id);
		model.addAttribute("studentModel", s);
		model.addAttribute("studentList", iStudentService.getAllStudents());
		model.addAttribute("levelList", levelList);
		return "form";
	}
}
