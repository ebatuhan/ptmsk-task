package com.batu.ptmk_task.config;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "Система учёта заявок сотрудников",
        description = "API для работы с сотрудниками, заявками и отчётами",
        version = "1.0"))
public class OpenApiConfiguration {
}
