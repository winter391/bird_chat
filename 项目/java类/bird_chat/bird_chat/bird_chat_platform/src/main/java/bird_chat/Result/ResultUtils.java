package bird_chat.Result;

import bird_chat.Enums.ResultCode;

public class ResultUtils
{

    public static <T>Result<T> cunstom(int code,String msg)
    {
        return new Result<T>(code,msg,null);
    }

    public static <T>Result<T> success()
    {
        return new Result<T>(ResultCode.success.getCode(),ResultCode.success.getMsg(),null);
    }

    public static <T>Result<T> success(T data)
    {
        return new Result<T>(ResultCode.success.getCode(),ResultCode.success.getMsg(),data);
    }

    public static <T>Result<T> invalied()
    {
        return new Result<T>(ResultCode.invalid.getCode(),ResultCode.invalid.getMsg(),null);
    }

    public static <T>Result<T> failed()
    {
        return new Result<T>(ResultCode.failed.getCode(),ResultCode.failed.getMsg(),null);
    }

    public static <T>Result<T> failed(String msg)
    {
        return new Result<T>(ResultCode.failed.getCode(),msg,null);
    }

    public static <T>Result<T> error()
    {
        return new Result<T>(ResultCode.error.getCode(),ResultCode.error.getMsg(),null);
    }

    public static <T>Result<T> token_expire()
    {
        return new Result<T>(ResultCode.token_expire.getCode(), ResultCode.token_expire.getMsg(), null);
    }
}
