package bird_chat.Interceptor;


import bird_chat.Config.Props.JwtProps;
import bird_chat.Enums.ResultCode;
import bird_chat.Exception.GlobalException;
import bird_chat.Session.UserSession;
import bird_chat.Util.JwtUtil;
import cn.hutool.core.util.StrUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;



@Component
@AllArgsConstructor
public class TokenVerifyInterceptor implements HandlerInterceptor
{
    @Override
    public boolean preHandle(@NotNull HttpServletRequest request, @NotNull HttpServletResponse response,@NotNull Object handler) throws Exception
    {

        String token = request.getHeader("token");
        if(StrUtil.isEmpty(token))
        {
            throw new GlobalException(ResultCode.not_login.getCode(),ResultCode.not_login.getMsg());
        }
        if(!JwtUtil.verify_token(token, JwtProps.getAccessTokenSecret()))
        {
            throw new GlobalException(ResultCode.wrong_token.getCode(), ResultCode.wrong_token.getMsg());
        }
        UserSession usersession = JwtUtil.getInfo(token);
        request.setAttribute("usersession",usersession);
        return true;
    }
}
