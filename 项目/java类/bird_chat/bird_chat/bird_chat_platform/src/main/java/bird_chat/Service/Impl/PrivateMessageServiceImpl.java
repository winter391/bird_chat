package bird_chat.Service.Impl;

import bird_chat.Entity.PrivateMessage;
import bird_chat.Mapper.PrivateMessageMapper;
import bird_chat.Service.PrivateMessageService;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;

public class PrivateMessageServiceImpl extends ServiceImpl<PrivateMessageMapper, PrivateMessage> implements PrivateMessageService
{

    @Override
    public void sendMessage() {

    }
}
