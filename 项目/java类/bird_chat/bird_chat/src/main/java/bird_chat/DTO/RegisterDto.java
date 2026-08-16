package bird_chat.DTO;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data()
@Schema(description = "注册用DTO，用于从前端向后端传输注册的用户信息")
public class RegisterDto
{

    @Min(3)
    @Max(30)
    @NotEmpty()
    @Schema(description = "用户名")
    private String UserName;

    @Min(9)
    @Max(30)
    @NotEmpty()
    @Schema(description = "用户的密码")
    private String UserPassword;

    @Min(1)
    @Max(15)
    @NotEmpty()
    @Schema(description = "用户的昵称")
    private String UserNickName;

}
