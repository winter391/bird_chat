package Entity;


import lombok.Data;

import java.util.List;

@Data
public class BatchReceiveMessageInfo<T>
{
    private Long senderId;


    private List<UserInfo> receiveUsers;


    private T message;

    private boolean receiveResult = true;
}
