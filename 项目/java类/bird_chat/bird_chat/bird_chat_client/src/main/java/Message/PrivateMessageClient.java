package Message;


import Entity.UserInfo;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.util.List;

@Data
public class PrivateMessageClient<T>
{
    @Schema(description = "消息本体")
    private T msg;

    private UserInfo senderInfo;

    @Schema(description = "接收者的id")
    private Long receiverId;

    @Schema(description = "接收者的终端类型")
    private List<Integer> receiverTerminal;

    @Schema(description = "是否需要回推发送结果")
    private Boolean receiveResult = true;

    @Schema(description = "消息是否要发送到自己的其他终端")
    private boolean sendToSelf = true;


}
