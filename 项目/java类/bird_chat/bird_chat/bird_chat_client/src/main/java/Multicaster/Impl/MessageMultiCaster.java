package Multicaster.Impl;


import Annotation.ChatListener;
import Entity.BatchReceiveMessageInfo;
import Entity.ReceiveMessageInfo;
import Entity.UserInfo;
import Enums.ListenerType;
import Listener.Listener;
import Multicaster.MultiCaster;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

public class MessageMultiCaster implements MultiCaster
{

    @Autowired
    private List<Listener> listeners;




    @Override
    public <T> void multicast(ListenerType listenerType, BatchReceiveMessageInfo<T> MsgResult)
    {
        List<ReceiveMessageInfo> singleResultLis = new ArrayList<>();
        for(UserInfo receiver:MsgResult.getReceiveUsers())
        {
            ReceiveMessageInfo temp = new ReceiveMessageInfo();
            temp.setMessage(MsgResult.getMessage());
            temp.setReceiveUser(receiver);
            temp.setSenderId(MsgResult.getSenderId());
            singleResultLis.add(temp);
        }

        for(Listener listener:listeners)
        {
            ChatListener annotation = listener.getClass().getAnnotation(ChatListener.class);
            if(annotation!=null&&annotation.listenerType().equals(listenerType))
            {

            }
        }

    }
}
