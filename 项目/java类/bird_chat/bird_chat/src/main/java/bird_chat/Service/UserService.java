package bird_chat.Service;

import bird_chat.DTO.LoginDto;
import bird_chat.DTO.RegisterDto;
import bird_chat.Entity.User;
import bird_chat.V0.LoginV0;
import com.baomidou.mybatisplus.spring.service.IService;


public interface UserService extends IService<User>
{
    public Boolean register(RegisterDto registerDto);

    public LoginV0 login(LoginDto dto);
}