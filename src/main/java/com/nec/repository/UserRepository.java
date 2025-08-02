package com.nec.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nec.entity.Student;
import com.nec.entity.User3;

public interface UserRepository extends JpaRepository<User3, String> {

}
