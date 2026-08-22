package bird_chat.DTO;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.Data;



@Data
@Schema(description = "的能路用DTO，用来前端向后端传输登录的用户的账户名，密码，终端类型")
public class LoginDto
{

    @Size(min = 3,max = 30)
    @NotEmpty
    @NotNull
    @Schema(description = "用户的用户名")
    private String userName;


    @Size(min = 9,max = 30)
    @NotEmpty()
    @NotNull
    @Schema(description = "用户的密码")
    private String password;


    @Min(0)
    @Max(1)
    @NotNull
    @Schema(description = "用户的终端类型,0是pc段，1是移动端")
    private Integer terminalType;

}
