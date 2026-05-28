package com.ntm.accounts;

import io.swagger.v3.oas.annotations.ExternalDocumentation;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditingAwareImpl")
@OpenAPIDefinition(
        info = @Info(
                title = "SlowLearn Account Service Rest Microservices",
                description = "Microservice to fetch,create,update and delete bank customer Account Details",
                version = "v1",
                contact = @Contact(
                        name = "send email to Sudha",
                        email = "osudha123@gmail.com"
                ),
                license = @License(
                        name = "SlowLearn Account MicroService"
                )
        ),
        externalDocs = @ExternalDocumentation(
            description = "SlowLearning Accounts Bank REST API Documentation",
                url = "example.com"
        )
)
public class AccountsApplication {

	public static void main(String[] args) {
		SpringApplication.run(AccountsApplication.class, args);
	}

}
