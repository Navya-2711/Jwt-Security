package com.nec.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class User3 {
	
	@Id
	private String username;
	private String password;
	private String role;
	
	
}
