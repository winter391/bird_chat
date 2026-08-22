package bird_chat.DTO;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data()
@Schema(description = "注册用DTO，用于从前端向后端传输注册的用户信息")
public class RegisterDto
{


    @Size(min = 3,max = 30)
    @NotEmpty()
    @Schema(description = "用户名")
    private String userName;

    @Size(min = 9,max = 30)
    @NotEmpty()
    @Schema(description = "用户的密码")
    private String password;

    @Size(min = 1,max = 15)
    @NotEmpty()
    @Schema(description = "用户的昵称")
    private String nickName;

}
