package bird_chat.V0;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@Schema(description = "作为登录功能后端向前端传输的返回体，用于返回各个Token和它们的过期时间")
@AllArgsConstructor
public class LoginV0
{
    @Schema(description = "准入令牌，持有该令牌可以免登录直接登录")
    private String accessToken;

    @Schema(description = "刷新令牌，持有该令牌时可以免登录申请获得准入令牌")
    private String refreshToken;
    //准备两个Token的目的在于使得用户可以无感知的持续登录，不然用户就要因为准入令牌的失效，从而每三十分钟就要登录一次了

    @Schema(description = "准入令牌的过期时间，单位为分钟")
    private Integer accessTokenExpireTime;

    @Schema(description = "刷新令牌的过期时间，单位为分钟")
    private Integer refreshTokenExpireTime;
}
