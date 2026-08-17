package bird_chat.Entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.Date;



@Data
@TableName("im_user")
public class User
{


    //用户的id
    private Long id;

    //用户的用户名
    private String UserName;

    //用户的昵称
    private String NickName;


    //用户的密码
    private String Password;


    //用户的头像
    private String HeadImage;


    //用户的头像缩略图
    private String HeadImageThumb;



    //用户的性别
    private Integer Sex;


    //用户是否被封禁
    private Boolean IsBanned;


    //用户被封禁的原因
    private String Reason;


    //用户的权限级别
    private Integer Type;


    //用户的个性签名
    private String Signature;


    //用户上次登录的时间
    private Date LastLoginTime;


    //用户的注册时间
    private Date CreatedTime;



}
