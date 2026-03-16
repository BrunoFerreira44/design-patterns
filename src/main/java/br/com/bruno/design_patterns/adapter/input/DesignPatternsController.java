package br.com.bruno.design_patterns.adapter.input;

import br.com.bruno.design_patterns.adapter.input.dto.RequestDTO;
import br.com.bruno.design_patterns.adapter.input.dto.ResponseDTO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/v1/design-patterns")
@RequiredArgsConstructor
public class DesignPatternsController {

    private static final Logger logger = LoggerFactory.getLogger(DesignPatternsController.class);
//    private final DesignPatternUseCase useCase;

    @PostMapping("/strategy")
    public ResponseEntity<ResponseDTO> executeStrategy(@Valid @RequestBody RequestDTO request) {

        logger.info("[DesignPatternsController] Requisição recebida para executar Strategy com os dados: {}", request);

        return ResponseEntity.ok(new ResponseDTO("FINALIZADO", LocalDateTime.now().toString()));

//        ResponseDTO response = useCase.executeDesignPattern(request);
    }
}
