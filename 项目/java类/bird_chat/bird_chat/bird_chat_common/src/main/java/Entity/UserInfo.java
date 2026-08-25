package Entity;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class UserInfo
{
    @Schema(description = "用户的id")
    private Long userId;

    @Schema(description = "用户的终端类型")
    private Integer userTerminal;
}
