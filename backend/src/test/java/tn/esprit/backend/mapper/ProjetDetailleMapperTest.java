package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class ProjetDetailleMapperTest {

    private static final LocalDate DATE = LocalDate.of(2026, 1, 15);

    @Test
    void toDto_avecProjet_renseigneProjetId() {
        Projet projet = new Projet();
        projet.setId(7L);
        ProjetDetaille detail = new ProjetDetaille();
        detail.setId(1L);
        detail.setDescription("API REST");
        detail.setTechnologie("Spring Boot");
        detail.setCoutProvisoire(1500.0);
        detail.setDateDebut(DATE);
        detail.setProjet(projet);

        ProjetDetailleDTO dto = ProjetDetailleMapper.toDto(detail);

        assertNotNull(dto);
        assertEquals(1L, dto.getId().longValue());
        assertEquals("API REST", dto.getDescription());
        assertEquals("Spring Boot", dto.getTechnologie());
        assertEquals(1500.0, dto.getCoutProvisoire().doubleValue());
        assertEquals(DATE, dto.getDateDebut());
        assertEquals(7L, dto.getProjetId().longValue());
    }

    @Test
    void toDto_sansProjet_projetIdNull() {
        ProjetDetaille detail = new ProjetDetaille();
        detail.setId(1L);

        ProjetDetailleDTO dto = ProjetDetailleMapper.toDto(detail);

        assertNotNull(dto);
        assertNull(dto.getProjetId());
    }

    @Test
    void toEntity_avecProjetId_creeLaReferenceProjet() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(2L, "Front", "Angular", 800.0, DATE, 7L);

        ProjetDetaille detail = ProjetDetailleMapper.toEntity(dto);

        assertNotNull(detail);
        assertEquals(2L, detail.getId().longValue());
        assertEquals("Front", detail.getDescription());
        assertEquals("Angular", detail.getTechnologie());
        assertEquals(800.0, detail.getCoutProvisoire().doubleValue());
        assertEquals(DATE, detail.getDateDebut());
        assertNotNull(detail.getProjet());
        assertEquals(7L, detail.getProjet().getId().longValue());
    }

    @Test
    void toEntity_sansProjetId_projetNull() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(2L, "Front", "Angular", 800.0, DATE, null);

        ProjetDetaille detail = ProjetDetailleMapper.toEntity(dto);

        assertNotNull(detail);
        assertNull(detail.getProjet());
    }

    @Test
    void toDto_null_retourneNull() {
        assertNull(ProjetDetailleMapper.toDto(null));
    }

    @Test
    void toEntity_null_retourneNull() {
        assertNull(ProjetDetailleMapper.toEntity(null));
    }
}
