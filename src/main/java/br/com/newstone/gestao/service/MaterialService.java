package br.com.newstone.gestao.service;

import br.com.newstone.gestao.dtos.MaterialRequest;
import br.com.newstone.gestao.dtos.MaterialResponse;
import br.com.newstone.gestao.entities.Material;
import br.com.newstone.gestao.mapper.MaterialMapper;
import br.com.newstone.gestao.repository.MaterialRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class MaterialService {

    private final MaterialRepository materialRepository;
    private final MaterialMapper materialMapper;

    public MaterialResponse criarMaterial(MaterialRequest materialRequest) {
        Material material = materialMapper.toEntity(materialRequest);
        material.setAtivo(true);
        Material salvo = materialRepository.save(material);
        return materialMapper.toResponse(salvo);
    }

    public List<MaterialResponse> listarAtivos() {
        return materialRepository.findByAtivoTrue()
                .stream()
                .map(material -> materialMapper.toResponse(material))
                .toList();
    }

    public List<MaterialResponse> listaTodos() {
        return materialRepository.findAll()
                .stream()
                .map(material -> materialMapper.toResponse(material))
                .toList();
    }

    public MaterialResponse atualizarPreco(UUID id, BigDecimal novoPreco) {
        Material materialEntity = materialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material não encontrado"));

        materialEntity.setPrecoM2(novoPreco);

        Material salvo = materialRepository.save(materialEntity);
        return materialMapper.toResponse(salvo);
    }

    public MaterialResponse alterarStatus(UUID id) {
        Material materialEntity = materialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material não encontrado"));

        materialEntity.setAtivo(!materialEntity.isAtivo());

        Material salvo = materialRepository.save(materialEntity);
        return materialMapper.toResponse(salvo);
    }

    public MaterialResponse atualizar(UUID id, MaterialRequest materialRequest) {
        Material materialEntity = materialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Materia não encontrado"));

        materialEntity.setNome(materialRequest.nome());
        materialEntity.setPrecoM2(materialRequest.precoM2());
        materialEntity.setTipoMaterial(materialRequest.tipo());

        Material salvo = materialRepository.save(materialEntity);
        return materialMapper.toResponse(salvo);
    }
}
