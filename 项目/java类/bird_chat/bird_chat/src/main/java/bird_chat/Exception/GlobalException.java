package bird_chat.Exception;

public class GlobalException extends RuntimeException
{
    private Integer Code;

    private String Message;

    public GlobalException(String message)
    {
        this.Message = message;
    }

    public GlobalException(Integer code,String message)
    {
        this.Code = code;
        this.Message = message;
    }
}
