package Message;

import Entity.UserInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class GroupMessageClient<T>
{
    @Schema(description = "消息本体")
    private T msg;

    private UserInfo senderInfo;

    @Schema(description = "接收者们的id")
    private List<Long> receiverId;

    @Schema(description = "接收者们的终端类型")
    private List<Integer> receiverTerminal;

    @Schema(description = "是否需要回推发送结果")
    private Boolean receiveResult = true;
}
