package com.nec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.nec.entity.User3;
import com.nec.repository.UserRepository;

@SpringBootApplication
public class JwtSecurityDemoApplication {
	
	@Autowired
	private UserRepository userRepo;
	@Autowired
	private PasswordEncoder encoder;

	public static void main(String[] args) {
		SpringApplication.run(JwtSecurityDemoApplication.class, args);
	}
	
	public void run(String... rgs) {
		
		User3 user=new User3();
		user.setUsername("admin");
		user.setPassword(encoder.encode("admin123"));
		user.setRole("ADMIN");
		userRepo.save(user);
	}

}
