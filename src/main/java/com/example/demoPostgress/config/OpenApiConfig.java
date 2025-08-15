package com.example.demoPostgress.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

@OpenAPIDefinition(
        info = @Info(
                title = "Book Api",
                description = "Doing Crud Operation",
                summary = "it is for only delete",
                termsOfService = "T & C",
                contact = @Contact(
                        name = "Sohail",
                        email = "help@gmail.com"
                ),
                license = @License(
                        name = "your license no"
                ),
                version = "v.3.4.5"
        ),
        servers ={
             @Server(
                     description = "Dev",
                     url = "http://localhost:8080"
             ) ,
             @Server(
                     description = "test",
                     url = "http://localhost:8080"
             )
}
)
@SecurityScheme(
        name = "authBearer",
        in= SecuritySchemeIn.HEADER,
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT",
        description = "security desc"
)
public class OpenApiConfig {
}
