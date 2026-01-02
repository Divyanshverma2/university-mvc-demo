package com.university.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.university.model.University;
import com.university.repo.UniversityRepo;

@Service
public class UniversityService {
	@Autowired
	private UniversityRepo universityRepo;

	public University save(University university) {
		University suniversity = universityRepo.save(university);
		return suniversity;
	}

	public List<University> showuniversityDatials() {
		List<University> nuniversity = universityRepo.findAll();
		return nuniversity;
	}

	public University getUniversityById(Long id) {
		Optional<University> opUniversity = universityRepo.findById(id);
		University university = opUniversity.get();
		return university;
	}

	public University updateUniversity(University university) {
		University suniversity = universityRepo.save(university);
		return suniversity;
	}

	public University deleteUniversity(Long id) {
		universityRepo.deleteById(id);
		return null;
	}

	public University getUniversityByEmail(String email) {
		return universityRepo.findByEmail(email);
	}
	
	public University getUniversityByEmailAndPass(String email,String password) {
		return universityRepo.getUserByEmailAndPassword(email,password);
	}

	public void saveUniversity(University university) {
		universityRepo.save(university);
	}

	public University findByEmail(String email) {
		return universityRepo.findByEmail(email);
	}

	public void updatePassword(University user) {
		// TODO Auto-generated method stub
	}
}
