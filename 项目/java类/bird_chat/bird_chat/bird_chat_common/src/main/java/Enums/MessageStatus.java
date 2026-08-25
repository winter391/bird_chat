package Enums;


import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum MessageStatus
{
    PENDING(0),
    DELIVERED(1);

    private Integer status;

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
