package bird_chat.Util;

import bird_chat.Session.UserSession;
import com.alibaba.fastjson2.JSON;
import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTDecodeException;
import com.auth0.jwt.exceptions.SignatureVerificationException;
import lombok.extern.slf4j.Slf4j;

import java.util.Date;

@Slf4j
public class JwtUtil
{
    public static String produce_token(UserSession userSession,Long expireTime,String secret)
    {
        Date date = new Date(System.currentTimeMillis()+expireTime*60*1000);
        Algorithm algorithm = Algorithm.HMAC256(secret);
        return JWT.create()
                .withAudience(userSession.getId().toString())
                .withClaim("info",JSON.toJSONString(userSession))
                .withExpiresAt(date)
                .sign(algorithm);
    }

    public static UserSession getInfo(String Token)
    {
        String json_s = JWT.decode(Token).getClaim("info").asString();
        return JSON.parseObject(json_s,UserSession.class);
    }

    public static Boolean verify_token(String token,String secret)
    {
        try {
            Algorithm algorithm = Algorithm.HMAC256(secret);
            JWTVerifier verifier = JWT.require(algorithm).build();
            verifier.verify(token);
            return true;
        }catch(SignatureVerificationException e)
        {
            log.error("Token签名错误，Token为：{}",token);
            return false;
        }catch(JWTDecodeException e)
        {
            log.error("Token格式不合法，Token为：{}",token);
            return false;
        }
    }


}