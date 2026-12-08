package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class ProjetMapperTest {

    @Test
    void toDto_copieTousLesChamps() {
        Projet projet = new Projet();
        projet.setId(1L);
        projet.setSujet("Application DevOps");

        ProjetDTO dto = ProjetMapper.toDto(projet);

        assertNotNull(dto);
        assertEquals(1L, dto.getId().longValue());
        assertEquals("Application DevOps", dto.getSujet());
    }

    @Test
    void toEntity_copieTousLesChamps() {
        ProjetDTO dto = new ProjetDTO(2L, "Application VR");

        Projet projet = ProjetMapper.toEntity(dto);

        assertNotNull(projet);
        assertEquals(2L, projet.getId().longValue());
        assertEquals("Application VR", projet.getSujet());
    }

    @Test
    void toDto_null_retourneNull() {
        assertNull(ProjetMapper.toDto(null));
    }

    @Test
    void toEntity_null_retourneNull() {
        assertNull(ProjetMapper.toEntity(null));
    }
}
