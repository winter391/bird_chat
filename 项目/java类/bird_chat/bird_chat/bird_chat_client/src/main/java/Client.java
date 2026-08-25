import Message.GroupMessage;
import Message.PrivateMessage;
import Sender.sender;
import org.springframework.beans.factory.annotation.Autowired;

public class Client
{
    @Autowired
    private sender sender;

    public <T> void PrivateMessageSend(PrivateMessage<T> Msg)
    {
        sender.PrivateMessageSend(Msg);
    }

    public <T> void GroupMessageSend(GroupMessage<T> Msg)
    {
        sender.GroupMessageSend(Msg);
    }

}
