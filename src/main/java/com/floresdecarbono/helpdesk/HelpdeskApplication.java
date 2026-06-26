package com.floresdecarbono.helpdesk;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditorAware")
public class HelpdeskApplication {

	private static Logger logger = LoggerFactory.getLogger(HelpdeskApplication.class);

	public static void main(String[] args) {

		logger.info("Iniciando aplicação.");
		SpringApplication.run(HelpdeskApplication.class, args);
		logger.info("Aplicação iniciada e pronta para receber requisições.");
	}

}
