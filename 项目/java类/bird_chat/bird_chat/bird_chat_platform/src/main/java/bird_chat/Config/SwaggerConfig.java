package bird_chat.Config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig
{
    @Bean
    public OpenAPI Config()
    {
        return new OpenAPI()
                .info(new Info()
                .title("Bird_Chat项目的API文档")
                .description("关于Bird_chat项目的APi文档")
                .version("0.0.1")
                .contact(new Contact().name("winter391").email("w_work2026@163.com"))
                .license(new License())
                );
    }
}
