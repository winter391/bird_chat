package bird_chat.Config.Props;

import lombok.Getter;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;


@Component
public class JwtProps
{


    private static String accessTokenSecret;


    private static Long accessTokenExpireTime;


    private static String freshTokenSecret;


    private static Long freshTokenExpireTime;

    @Value("${JWTProps.accessToken.secret}")
    public void setAccessTokenSecret(String secret) {
        JwtProps.accessTokenSecret = secret;
    }


    @Value("${JWTProps.accessToken.expiretime}")
    public void setAccessTokenExpireTime(Long expireTime) {
        JwtProps.accessTokenExpireTime = expireTime;
    }


    @Value("${JWTProps.refreshToken.secret}")
    public void setFreshTokenSecret(String freshTokenSecret) {
        JwtProps.freshTokenSecret = freshTokenSecret;
    }


    @Value("${JWTProps.refreshToken.expiretime}")
    public void setFreshTokenExpireTime(Long freshTokenExpireTime) {
        JwtProps.freshTokenExpireTime = freshTokenExpireTime;
    }

    public static String getAccessTokenSecret() {
        return accessTokenSecret;
    }

    public static Long getAccessTokenExpireTime() {
        return accessTokenExpireTime;
    }

    public static String getFreshTokenSecret() {
        return freshTokenSecret;
    }

    public static Long getFreshTokenExpireTime() {
        return freshTokenExpireTime;
    }
}
