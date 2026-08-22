package bird_chat.Service.Impl;

import bird_chat.Config.Props.JwtProps;
import bird_chat.DTO.LoginDto;
import bird_chat.DTO.RegisterDto;
import bird_chat.Entity.User;
import bird_chat.Enums.ResultCode;
import bird_chat.Exception.GlobalException;
import bird_chat.Mapper.UserMapper;
import bird_chat.Service.UserService;
import bird_chat.Session.UserSession;
import bird_chat.Util.JwtUtil;
import bird_chat.Util.MyBeanUtils;
import bird_chat.V0.LoginV0;
import com.alibaba.fastjson2.JSON;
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
    public LoginV0 login(LoginDto dto)
    {
        User user = this.getUserbyUserName(dto.getUserName());
        if(user==null)
        {
            throw new GlobalException("该用户不存在");
        }
        if(!user.getPassword().equals(dto.getPassword()))
        {
            throw new GlobalException("账户或密码错误");
        }
        UserSession usersession = MyBeanUtils.CopyProperties(user,UserSession.class);
        String accessToken = JwtUtil.produce_token(usersession,user.getId(), JwtProps.getAccessTokenExpireTime(),JwtProps.getAccessTokenSecret());
        String freshToken = JwtUtil.produce_token(usersession,user.getId(),JwtProps.getFreshTokenExpireTime(),JwtProps.getFreshTokenSecret());
        return new LoginV0(accessToken,freshToken,JwtProps.getAccessTokenExpireTime().intValue(),JwtProps.getFreshTokenExpireTime().intValue());
    }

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