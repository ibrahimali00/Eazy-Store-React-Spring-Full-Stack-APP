 package com.eazybytes.eazybytes;

import com.eazybytes.eazybytes.dto.ContactInfoDto;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;


@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "AuditAwareImpl")
@EnableCaching
@EnableConfigurationProperties(value = {ContactInfoDto.class})
public class EazybytesApplication {

	public static void main(String[] args) {
		SpringApplication.run(EazybytesApplication.class, args);
	}

}
