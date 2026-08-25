package bird_chat.Service;

import bird_chat.Entity.PrivateMessage;
import com.baomidou.mybatisplus.spring.service.IService;



public interface PrivateMessageService extends IService<PrivateMessage>
{
    public void sendMessage();
}
