package bird_chat.Enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResultCode
{
    success(200,"成功");


    private final Integer code;
    private final String msg;
}
