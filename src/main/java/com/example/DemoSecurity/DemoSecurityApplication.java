package com.example.DemoSecurity;

import com.example.DemoSecurity.entity.UserEntity;
import com.example.DemoSecurity.reposity.UserReposity;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;

@SpringBootApplication
public class DemoSecurityApplication implements CommandLineRunner {

	private final UserReposity repo;
	private final PasswordEncoder encoder;

	public DemoSecurityApplication(UserReposity repo, PasswordEncoder encoder) {
		this.repo = repo;
        this.encoder = encoder;
    }

	public static void main(String[] args) {
		SpringApplication.run(DemoSecurityApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		if (repo.findByUsername("pepe").isEmpty()) {
			repo.save(new UserEntity(
					"pepe",
					encoder.encode("111"),
					true,
					Arrays.asList("ADMIN")

			));

		}


		if (repo.findByUsername("Carlos").isEmpty()) {
			repo.save(new UserEntity(
					"carlos",
					encoder.encode("222"),
					true,
					Arrays.asList("USER")

			));
		}
	}
}