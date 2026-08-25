package Listener;

import Entity.ReceiveMessageInfo;

public interface Listener
{
    public <T> void process(ReceiveMessageInfo<T> Msg);
}
