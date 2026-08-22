package bird_chat.Controller;


import bird_chat.DTO.LoginDto;
import bird_chat.DTO.RegisterDto;
import bird_chat.Result.Result;
import bird_chat.Result.ResultUtils;
import bird_chat.Service.UserService;
import bird_chat.V0.LoginV0;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController
{
    @Autowired
    private UserService userService;


    @PostMapping("/register")
    @Operation(summary = "用户注册",description = "用户注册接口")
    public <T> Result<T> register(@Valid @RequestBody RegisterDto Dto)
    {
        userService.register(Dto);
        return ResultUtils.success();
    }


    @PostMapping("/login")
    @Operation(summary = "用户登录",description = "用户登录接口")
    public  Result<LoginV0> login(@Valid @RequestBody LoginDto Dto)
    {
        return ResultUtils.success(userService.login(Dto));
    }
}
