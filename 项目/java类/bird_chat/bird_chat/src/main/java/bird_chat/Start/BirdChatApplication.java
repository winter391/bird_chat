package bird_chat.Start;


import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "bird_chat")
@MapperScan("bird_chat.Mapper")
public class BirdChatApplication
{
    public static void main(String[] args)
    {
        SpringApplication.run(BirdChatApplication.class,args);
    }
}
