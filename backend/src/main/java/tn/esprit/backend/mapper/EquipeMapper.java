package tn.esprit.backend.mapper;

import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;

public final class EquipeMapper {

    private EquipeMapper() {
    }

    public static EquipeDTO toDto(Equipe equipe) {
        if (equipe == null) {
            return null;
        }
        Long entrepriseId = equipe.getEntreprise() != null ? equipe.getEntreprise().getId() : null;
        return new EquipeDTO(equipe.getId(), equipe.getNom(), equipe.getSpecialite(), entrepriseId);
    }

    /**
     * L'entreprise est representee par une reference ne contenant que son id :
     * JPA s'en sert uniquement pour la cle etrangere.
     */
    public static Equipe toEntity(EquipeDTO dto) {
        if (dto == null) {
            return null;
        }
        Equipe equipe = new Equipe();
        equipe.setId(dto.getId());
        equipe.setNom(dto.getNom());
        equipe.setSpecialite(dto.getSpecialite());
        if (dto.getEntrepriseId() != null) {
            Entreprise entreprise = new Entreprise();
            entreprise.setId(dto.getEntrepriseId());
            equipe.setEntreprise(entreprise);
        }
        return equipe;
    }
}
