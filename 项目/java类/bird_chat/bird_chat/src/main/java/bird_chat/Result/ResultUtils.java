package bird_chat.Result;

import bird_chat.Enums.ResultCode;

public class ResultUtils
{
    public static <T>Result<T> success()
    {
        return new Result<T>(ResultCode.success.getCode(),ResultCode.success.getMsg(),null);
    }
}
