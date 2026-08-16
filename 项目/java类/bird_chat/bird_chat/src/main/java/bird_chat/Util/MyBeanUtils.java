package bird_chat.Util;


import org.springframework.beans.BeanUtils;
import org.springframework.util.ReflectionUtils;

//这是一个工具类，目的在于使得各个类之间能够方便的复制数据
public class MyBeanUtils
{
    public static void CopyProperties(Object source,Object target)
    {
        try {
            BeanUtils.copyProperties(source, target);
        }
        catch (Exception e)
        {
            //这里需要写一下异常处理器
            ReflectionUtils.handleReflectionException(e);
        }
    }


    public static<T> T CopyProperties(Object source,Class<T> target)
    {
        try {
            if(source==null) return null;
            T target_instance = target.getDeclaredConstructor().newInstance();
            BeanUtils.copyProperties(source, target_instance);
            return target_instance;
        }
        catch (Exception e)
        {
            ReflectionUtils.handleReflectionException(e);
            return null;
        }
    }

}
