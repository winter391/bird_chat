package Multicaster;

import Entity.BatchReceiveMessageInfo;

public interface MultiCaster
{
    public <T> void multicast(BatchReceiveMessageInfo<T> MsgResult);
}
