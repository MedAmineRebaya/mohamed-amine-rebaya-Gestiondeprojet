package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

public final class ProjetDetailleMapper {

    private ProjetDetailleMapper() {
    }

    public static ProjetDetailleDTO toDto(ProjetDetaille projetDetaille) {
        if (projetDetaille == null) {
            return null;
        }
        Long projetId = projetDetaille.getProjet() != null ? projetDetaille.getProjet().getId() : null;
        return new ProjetDetailleDTO(
                projetDetaille.getId(),
                projetDetaille.getDescription(),
                projetDetaille.getTechnologie(),
                projetDetaille.getCoutProvisoire(),
                projetDetaille.getDateDebut(),
                projetId);
    }

    /**
     * Le projet est represente par une reference ne contenant que son id :
     * JPA s'en sert uniquement pour la cle etrangere.
     */
    public static ProjetDetaille toEntity(ProjetDetailleDTO dto) {
        if (dto == null) {
            return null;
        }
        ProjetDetaille projetDetaille = new ProjetDetaille();
        projetDetaille.setId(dto.getId());
        projetDetaille.setDescription(dto.getDescription());
        projetDetaille.setTechnologie(dto.getTechnologie());
        projetDetaille.setCoutProvisoire(dto.getCoutProvisoire());
        projetDetaille.setDateDebut(dto.getDateDebut());
        if (dto.getProjetId() != null) {
            Projet projet = new Projet();
            projet.setId(dto.getProjetId());
            projetDetaille.setProjet(projet);
        }
        return projetDetaille;
    }
}
