package Listener;

import Entity.ReceiveMessageInfo;
import bird_chat.Entity.PrivateMessage;

import java.util.List;

public interface Listener
{
    public  void process(List<ReceiveMessageInfo<PrivateMessage>> Msg);
}
