package bird_chat.Config;

import bird_chat.Interceptor.TokenVerifyInterceptor;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;



@Configuration
@AllArgsConstructor
public class SpringInterceptorConfig implements WebMvcConfigurer
{

    private final TokenVerifyInterceptor tokenVerifyInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(tokenVerifyInterceptor).addPathPatterns("/**").excludePathPatterns("/register","/login");//.excludePathPatterns("/register");
    }
}
