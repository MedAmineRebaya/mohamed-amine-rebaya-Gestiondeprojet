package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;

public final class EntrepriseMapper {

    private EntrepriseMapper() {
    }

    public static EntrepriseDTO toDto(Entreprise entreprise) {
        if (entreprise == null) {
            return null;
        }
        return new EntrepriseDTO(entreprise.getId(), entreprise.getNom(), entreprise.getAdresse());
    }

    public static Entreprise toEntity(EntrepriseDTO dto) {
        if (dto == null) {
            return null;
        }
        Entreprise entreprise = new Entreprise();
        entreprise.setId(dto.getId());
        entreprise.setNom(dto.getNom());
        entreprise.setAdresse(dto.getAdresse());
        return entreprise;
    }
}
