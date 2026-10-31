package com.eazybytes.eazybytes.dto;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;


@ConfigurationProperties("contact")
public record ContactInfoDto(String phone ,String email , String address) {
}
