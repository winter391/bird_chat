package bird_chat.Exception;


import bird_chat.Enums.ResultCode;
import bird_chat.Result.Result;
import bird_chat.Result.ResultUtils;
import com.auth0.jwt.exceptions.TokenExpiredException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@Slf4j
@ControllerAdvice
@ResponseBody
public class MyExceptionHandler
{
    //自定义异常处理，用来处理注册功能中抛出的各个异常
    @ExceptionHandler(GlobalException.class)
    public Result<?> GlobalExceptionHandler(GlobalException e)
    {
        if(e.getCode()==null)
        {
            log.error("捕获到异常：{}",e.toString());
            return ResultUtils.failed(e.getMessage());
        }
        if(e.getCode().equals(ResultCode.failed.getCode()))
        {
           return ResultUtils.cunstom(ResultCode.failed.getCode(),e.getMessage());
        }
        log.error("捕获到异常：{}",e.toString());
        return ResultUtils.cunstom(e.getCode(),e.getMessage());
    }


    //总异常处理器，用来在无法预料的异常出现时进行处理
    @ExceptionHandler(Exception.class)
    public Result<?> ExceptionHandler(Exception e)
    {
        log.error("捕获到异常:{}",e.toString());
        return ResultUtils.error();
    }

    //用来处理其那段传输的DTO数据不合法导致的异常
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result<?> validateExceptionHandler(MethodArgumentNotValidException e)
    {
        log.error(e.toString());
        return ResultUtils.invalied();
    }

    @ExceptionHandler(TokenExpiredException.class)
    public Result<?> TokenExpireHandler(TokenExpiredException e)
    {
        log.debug("Token过期：{}",e.getMessage());
        return ResultUtils.token_expire();
    }


}
