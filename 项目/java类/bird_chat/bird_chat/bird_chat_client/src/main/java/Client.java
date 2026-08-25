import Message.GroupMessageClient;
import Message.PrivateMessageClient;
import Sender.sender;
import org.springframework.beans.factory.annotation.Autowired;

public class Client
{
    @Autowired
    private sender sender;

    public <T> void PrivateMessageSend(PrivateMessageClient<T> Msg)
    {
        sender.PrivateMessageSend(Msg);
    }

    public <T> void GroupMessageSend(GroupMessageClient<T> Msg)
    {
        sender.GroupMessageSend(Msg);
    }

}
