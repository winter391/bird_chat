package bird_chat.Enums;


import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum ResultCode
{
    success(200,"成功"),

    invalid(1000,"非法输入"),

    error(500,"服务器错误"),

    failed(10000,"失败"),

    token_expire(10010,"Token失效"),

    not_login(10020,"未登录"),

    wrong_token(10030,"Token错误");

    private final Integer code;
    private final String msg;
}
