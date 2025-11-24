package com.telusko.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.telusko.demo.Question;

@Repository
public interface QuestionDao extends JpaRepository<Question,Integer> {    // classname and type of primary key like id is of int type
	
	List<Question> findByCategory(String category);
	

}
