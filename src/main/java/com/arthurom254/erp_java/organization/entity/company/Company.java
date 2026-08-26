package com.arthurom254.erp_java.organization.entity.company;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.boot.security.autoconfigure.SecurityProperties.User;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;



public class Company {
    UUID id;
    String name;
    User owner;
    @Enumerated(EnumType.ORDINAL)
    DocStatusEnum status;
    String company_name;
    String abbr;
    String default_currency;
    String country;
    Boolean is_group = false;
    String company_logo;

    LocalDateTime createdAt;
    LocalDateTime updatedAt;

}
