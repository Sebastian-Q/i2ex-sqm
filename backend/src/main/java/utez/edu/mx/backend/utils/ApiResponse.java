package utez.edu.mx.backend.utils;


import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public class ApiResponse {
    private Object data;
    private String message;
    private HttpStatus status;
    private Boolean error;

    public ApiResponse(Object data, HttpStatus status) {
        this.data = data;
        this.status = status;
    }
}
