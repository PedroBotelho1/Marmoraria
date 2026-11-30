package br.com.newstone.gestao.mapper;

import br.com.newstone.gestao.dtos.MaterialRequest;
import br.com.newstone.gestao.dtos.MaterialResponse;
import br.com.newstone.gestao.entities.Material;
import org.springframework.stereotype.Component;

@Component
public class MaterialMapper {

    public Material toEntity(MaterialRequest materialRequest) {
        Material materialEntity = new Material();

        materialEntity.setNome(materialRequest.nome());
        materialEntity.setPrecoM2(materialRequest.precoM2());
        materialEntity.setTipoMaterial(materialRequest.tipo());
        return materialEntity;
    }

    public MaterialResponse toResponse(Material material) {
        return new MaterialResponse(
                material.getId(),
                material.getNome(),
                material.getPrecoM2(),
                material.getTipoMaterial(),
                material.isAtivo(),
                material.getCriadoEm()
        );
    }
}
