package com.example.NewRegisterationPage.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.NewRegisterationPage.Model.AddResult;

public interface AddstudentRepo extends JpaRepository<AddResult,String> {

}
