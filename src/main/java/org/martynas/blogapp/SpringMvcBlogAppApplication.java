package org.martynas.blogapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.martynas.blogapp.model.Authority;
import org.martynas.blogapp.repository.AuthorityRepository;

@SpringBootApplication
public class SpringMvcBlogAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringMvcBlogAppApplication.class, args);
    }

    @Bean
    CommandLineRunner initRoles(AuthorityRepository authorityRepository) {
        return args -> {
            if (authorityRepository.findByAuthority("ROLE_USER") == null) {
                Authority userRole = new Authority();
                userRole.setAuthority("ROLE_USER");
                authorityRepository.save(userRole);
                System.out.println("Created ROLE_USER");
            }

            if (authorityRepository.findByAuthority("ROLE_ADMIN") == null) {
                Authority adminRole = new Authority();
                adminRole.setAuthority("ROLE_ADMIN");
                authorityRepository.save(adminRole);
                System.out.println("Created ROLE_ADMIN");
            }
        };
    }
}
