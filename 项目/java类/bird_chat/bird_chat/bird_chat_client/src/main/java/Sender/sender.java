package Sender;

import Message.GroupMessage;
import Message.PrivateMessage;

public interface sender
{
    public <T> void PrivateMessageSend(PrivateMessage<T> Msg);

    public <T> void GroupMessageSend(GroupMessage<T> Msg);

}
