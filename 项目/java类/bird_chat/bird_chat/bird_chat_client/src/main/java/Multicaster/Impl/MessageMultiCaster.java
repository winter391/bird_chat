package Multicaster.Impl;


import Entity.BatchReceiveMessageInfo;
import Entity.ReceiveMessageInfo;
import Entity.UserInfo;
import Multicaster.MultiCaster;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

public class MessageMultiCaster implements MultiCaster
{

    @Autowired
    private List<>




    @Override
    public <T> void multicast(BatchReceiveMessageInfo<T> MsgResult)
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



    }
}
