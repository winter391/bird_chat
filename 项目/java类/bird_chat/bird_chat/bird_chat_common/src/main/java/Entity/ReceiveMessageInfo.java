package Entity;


import lombok.Data;

@Data
public class ReceiveMessageInfo<T>
{
    private Long senderId;


    private UserInfo receiveUser;


    private T message;

    private boolean receiveResult = true;
}
