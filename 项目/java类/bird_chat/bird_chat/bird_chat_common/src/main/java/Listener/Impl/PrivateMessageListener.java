package Listener.Impl;


import Annotation.ChatListener;
import Entity.ReceiveMessageInfo;
import Enums.ListenerType;
import Enums.MessageStatus;
import Enums.SenderStatusCode;
import Listener.Listener;
import bird_chat.Entity.PrivateMessage;
import bird_chat.Service.PrivateMessageService;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;

import java.util.HashSet;
import java.util.List;
import java.util.Set;


@ChatListener(listenerType = ListenerType.PrivateListener)
public class PrivateMessageListener implements Listener
{

    @Lazy
    @Autowired
    private PrivateMessageService messageService;

    @Override
    public  void process(List<ReceiveMessageInfo<PrivateMessage>> Msg)
    {
        Set<Long> SuccessSet = new HashSet<Long>();
        for(ReceiveMessageInfo<PrivateMessage> messageInfo:Msg)
        {
            PrivateMessage message = messageInfo.getMessage();
            if(message.getStatus().equals(SenderStatusCode.SUCCESS.getStatus())&&messageInfo.getSenderId()!=null)
            {
                if(messageInfo.getReceiveUser().getUserId().equals(message.getRecvId()))
                {
                    SuccessSet.add(messageInfo.getMessage().getId());
                }
            }
        }

        if(!SuccessSet.isEmpty())
        {
            LambdaUpdateWrapper<PrivateMessage> wrapper = Wrappers.lambdaUpdate();
            wrapper.in(PrivateMessage::getId,SuccessSet)
                    .eq(PrivateMessage::getStatus, MessageStatus.PENDING.getStatus())
                    .set(PrivateMessage::getStatus,MessageStatus.DELIVERED.getStatus());
            messageService.update(wrapper);
        }


    }
}
