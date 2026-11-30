package br.com.newstone.gestao.resources;

import br.com.newstone.gestao.dtos.MaterialRequest;
import br.com.newstone.gestao.dtos.MaterialResponse;
import br.com.newstone.gestao.service.MaterialService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/materiais")
@RequiredArgsConstructor
public class MaterialResource {

    private final MaterialService materialService;

    @PostMapping
    public ResponseEntity<MaterialResponse> cadastrarMaterial(@RequestBody MaterialRequest materialRequest) {
        MaterialResponse response = materialService.criarMaterial(materialRequest);

        return ResponseEntity.status(201).body(response);
    }

    @GetMapping
    public ResponseEntity<List<MaterialResponse>> listar(@RequestParam(defaultValue = "false") boolean todos) {
        if(!todos ) {
            return ResponseEntity.ok(materialService.listarAtivos());
        } else {
            return ResponseEntity.ok(materialService.listaTodos());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<MaterialResponse> atualizar(@PathVariable UUID id, @RequestBody MaterialRequest materialRequest) {
        MaterialResponse response = materialService.atualizar(id, materialRequest);

        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<MaterialResponse> alterarStatus(@PathVariable UUID id) {
        MaterialResponse response = materialService.alterarStatus(id);

        return ResponseEntity.ok(response);
    }
}
