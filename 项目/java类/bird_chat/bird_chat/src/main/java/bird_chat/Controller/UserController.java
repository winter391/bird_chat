package bird_chat.Controller;


import bird_chat.DTO.RegisterDto;
import bird_chat.Result.Result;
import bird_chat.Result.ResultUtils;
import bird_chat.Service.UserService;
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

}
