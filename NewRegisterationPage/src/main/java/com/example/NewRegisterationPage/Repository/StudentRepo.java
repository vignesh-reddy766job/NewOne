package com.example.NewRegisterationPage.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.NewRegisterationPage.Model.StudentModel;

public interface StudentRepo extends JpaRepository<StudentModel, String> {

}
