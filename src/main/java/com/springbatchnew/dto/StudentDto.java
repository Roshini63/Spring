package com.springbatchnew.dto;

public record StudentDto(
        String externalId,
        String name,
        String phoneNumber
) {}