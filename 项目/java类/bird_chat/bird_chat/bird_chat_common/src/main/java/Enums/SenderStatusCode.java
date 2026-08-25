package Enums;


import lombok.AllArgsConstructor;

@AllArgsConstructor
public enum SenderStatusCode
{

    SUCCESS(0);

    private Integer status;

    public Integer getStatus() {
        return status;
    }

    public void setStatus(Integer status) {
        this.status = status;
    }
}
