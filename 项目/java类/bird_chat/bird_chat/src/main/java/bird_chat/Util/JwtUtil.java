package bird_chat.Util;

import bird_chat.Session.UserSession;
import com.alibaba.fastjson2.JSON;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;

import java.util.Date;

public class JwtUtil
{
    public String produce_token(UserSession userSession,Integer id,Long expireTime,String secret)
    {
        Date date = new Date(System.currentTimeMillis()+expireTime*60*1000);
        Algorithm algorithm = Algorithm.HMAC256(secret);
        return JWT.create()
                .withAudience(id.toString())
                .withClaim("info",JSON.toJSONString(userSession))
                .withExpiresAt(date)
                .sign(algorithm);
    }
}
