package Sender;

import Message.GroupMessageClient;
import Message.PrivateMessageClient;

public interface sender
{
    public <T> void PrivateMessageSend(PrivateMessageClient<T> Msg);

    public <T> void GroupMessageSend(GroupMessageClient<T> Msg);

}
