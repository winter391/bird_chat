package bird_chat.Exception;


import lombok.Getter;

@Getter
public class GlobalException extends RuntimeException
{
    private Integer code;

    private String message;

    public GlobalException(String message)
    {
        this.message = message;
    }

    public GlobalException(Integer code,String message)
    {
        this.code = code;
        this.message = message;
    }
}
