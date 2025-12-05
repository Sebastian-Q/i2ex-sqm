package utez.edu.mx.backend.models.calculate;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import utez.edu.mx.backend.models.calculate.dto.IMC;
import utez.edu.mx.backend.utils.ApiResponse;

@Controller
@RequestMapping("/imc")
@CrossOrigin("*")
public class imcController {
    private imcService imcService;

    public imcController(imcService imcService) {
        this.imcService = imcService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse> calculateIMC(@RequestBody IMC dto) {
        return imcService.calculateIMC(dto);
    }
}
