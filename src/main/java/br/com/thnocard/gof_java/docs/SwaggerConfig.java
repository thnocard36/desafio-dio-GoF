package br.com.thnocard.gof_java.docs;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean // O metodo abaixo necessita ser 'publico'
    public OpenAPI customOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Hello Galaxy - API Rest")
                .description("API de exemplo para uso de teste no Springboot API Rest.")
                .version("1.0")
                .termsOfService("Termos de uso: Open Source!")
                .contact(new Contact()
                        .name("Thiago Cardoso")
                        .url("http://dio.thnocard.com.br/springboot")
                        .email("contato@springweb.thnocard.com.br"))
                .license(new License()
                        .name("Licença - CARDOSO TECH")
                        .url("http://dio.thnocard.com.br/")));
    }


}