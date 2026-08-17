package bird_chat.Service.Impl;

import bird_chat.DTO.RegisterDto;
import bird_chat.Entity.User;
import bird_chat.Enums.ResultCode;
import bird_chat.Exception.GlobalException;
import bird_chat.Mapper.UserMapper;
import bird_chat.Service.UserService;
import bird_chat.Util.MyBeanUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.spring.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService
{
    @Override
    public Boolean register(RegisterDto registerDto)
    {
        if(this.getUserbyUserName(registerDto.getUserName())!=null)
        {
            throw new GlobalException(ResultCode.failed.getCode(),"用户已存在");
        }
        User user = MyBeanUtils.CopyProperties(registerDto,User.class);
        this.save(user);
        log.info("一位用户注册为:用户名{}，密码{}，昵称{}",user.getUserName(),user.getPassword(),user.getNickName());
        return true;
    }

    private User getUserbyUserName(String username)
    {
        LambdaQueryWrapper<User> wrapper = Wrappers.lambdaQuery();
        wrapper.eq(User::getUserName,username);
        return this.getOne(wrapper);
    }
}
