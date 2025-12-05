package utez.edu.mx.backend.models.calculate;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import utez.edu.mx.backend.models.calculate.dto.IMC;
import utez.edu.mx.backend.utils.ApiResponse;

@Service
public class imcService {
    public ResponseEntity<ApiResponse> calculateIMC(IMC dto) {
        Double total = dto.getPeso() / (dto.getAltura() * dto.getAltura());
        ApiResponse response = new ApiResponse(total, HttpStatus.OK);
        return new ResponseEntity<>(response, response.getStatus());
    }
}
