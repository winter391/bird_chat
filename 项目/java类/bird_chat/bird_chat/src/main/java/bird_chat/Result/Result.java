package bird_chat.Result;

import bird_chat.Enums.ResultCode;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Result<T>
{
    private int code;
    private String msg;
    private T data;
}
