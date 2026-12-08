package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class EquipeMapperTest {

    @Test
    void toDto_avecEntreprise_renseigneEntrepriseId() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(5L);
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        equipe.setNom("Alpha");
        equipe.setSpecialite("Backend");
        equipe.setEntreprise(entreprise);

        EquipeDTO dto = EquipeMapper.toDto(equipe);

        assertNotNull(dto);
        assertEquals(1L, dto.getId().longValue());
        assertEquals("Alpha", dto.getNom());
        assertEquals("Backend", dto.getSpecialite());
        assertEquals(5L, dto.getEntrepriseId().longValue());
    }

    @Test
    void toDto_sansEntreprise_entrepriseIdNull() {
        Equipe equipe = new Equipe();
        equipe.setId(1L);
        equipe.setNom("Alpha");

        EquipeDTO dto = EquipeMapper.toDto(equipe);

        assertNotNull(dto);
        assertNull(dto.getEntrepriseId());
    }

    @Test
    void toEntity_avecEntrepriseId_creeLaReferenceEntreprise() {
        EquipeDTO dto = new EquipeDTO(2L, "Beta", "Frontend", 5L);

        Equipe equipe = EquipeMapper.toEntity(dto);

        assertNotNull(equipe);
        assertEquals(2L, equipe.getId().longValue());
        assertEquals("Beta", equipe.getNom());
        assertEquals("Frontend", equipe.getSpecialite());
        assertNotNull(equipe.getEntreprise());
        assertEquals(5L, equipe.getEntreprise().getId().longValue());
    }

    @Test
    void toEntity_sansEntrepriseId_entrepriseNull() {
        EquipeDTO dto = new EquipeDTO(2L, "Beta", "Frontend", null);

        Equipe equipe = EquipeMapper.toEntity(dto);

        assertNotNull(equipe);
        assertNull(equipe.getEntreprise());
    }

    @Test
    void toDto_null_retourneNull() {
        assertNull(EquipeMapper.toDto(null));
    }

    @Test
    void toEntity_null_retourneNull() {
        assertNull(EquipeMapper.toEntity(null));
    }
}
