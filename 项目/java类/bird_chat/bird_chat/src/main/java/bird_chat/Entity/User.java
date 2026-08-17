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
    private String userName;

    //用户的昵称
    private String nickName;


    //用户的密码
    private String password;


    //用户的头像
    private String headImage;


    //用户的头像缩略图
    private String headImageThumb;



    //用户的性别
    private Integer sex;


    //用户是否被封禁
    private Boolean isBanned;


    //用户被封禁的原因
    private String reason;


    //用户的权限级别
    private Integer type;


    //用户的个性签名
    private String signature;


    //用户上次登录的时间
    private Date lastLoginTime;


    //用户的注册时间
    private Date createdTime;



}
