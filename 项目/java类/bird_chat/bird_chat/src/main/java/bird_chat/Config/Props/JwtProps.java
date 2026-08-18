package bird_chat.Config.Props;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class JwtProps
{


    private static String secret;


    private static Long expireTime;


    @Value("${JWTProps.secret}")
    public void setSecret(String secret) {
        JwtProps.secret = secret;
    }


    @Value("${JWTProps.expiretime}")
    public void setExpireTime(Long expireTime) {
        JwtProps.expireTime = expireTime;
    }

    public static String getSecret() {
        return secret;
    }

    public static Long getExpireTime() {
        return expireTime;
    }
}
