package Multicaster;

import Annotation.ChatListener;
import Entity.BatchReceiveMessageInfo;

public interface MultiCaster
{
    public <T> void multicast(ChatListener listenerType,BatchReceiveMessageInfo<T> MsgResult);
}
