package Enums;


import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum ListenerType
{

    PrivateListener(0);



    private Integer code;

    public Integer getCode()
    {
        return this.code;
    }
}
