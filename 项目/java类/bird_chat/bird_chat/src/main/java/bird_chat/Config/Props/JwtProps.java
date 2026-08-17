package bird_chat.Config.Props;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;



@Getter
public class JwtProps
{

    @Value("${JWTPros.secret}")
    private static Long expireTime;

    @Value("${JWTProps.expiretime}")
    private static Long expireTimeInMinutes;

}
