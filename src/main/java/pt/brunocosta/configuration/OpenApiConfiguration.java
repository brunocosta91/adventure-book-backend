package pt.brunocosta.configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfiguration {

  @Bean
  public OpenAPI adventureBookOpenAPI() {
    return new OpenAPI()
        .info(new Info()
            .title("Adventure Book API")
            .description("Backend API for Adventure Book application - Interactive choose-your-own-adventure book platform")
            .version("1.0.0")
            .contact(new Contact()
                .name("Bruno Costa")
                .email("brunocosta@example.com"))
            .license(new License()
                .name("Apache 2.0")
                .url("https://www.apache.org/licenses/LICENSE-2.0.html")));
  }
}

