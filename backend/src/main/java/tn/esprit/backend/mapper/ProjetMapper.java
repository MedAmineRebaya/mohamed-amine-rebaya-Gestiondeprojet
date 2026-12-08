package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;

public final class ProjetMapper {

    private ProjetMapper() {
    }

    public static ProjetDTO toDto(Projet projet) {
        if (projet == null) {
            return null;
        }
        return new ProjetDTO(projet.getId(), projet.getSujet());
    }

    public static Projet toEntity(ProjetDTO dto) {
        if (dto == null) {
            return null;
        }
        Projet projet = new Projet();
        projet.setId(dto.getId());
        projet.setSujet(dto.getSujet());
        return projet;
    }
}
