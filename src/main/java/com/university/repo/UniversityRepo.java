package com.university.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.university.model.University;

@Repository
public interface UniversityRepo extends JpaRepository<University, Long> {

	
	University findByEmail(String email);
	
	
	@Query(value= "select * from usertab where email=?1 and password=?2",nativeQuery = true )
	University getUserByEmailAndPassword(String email, String password);

	

	

	

}
