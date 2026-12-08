package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

class EntrepriseMapperTest {

    @Test
    void toDto_copieTousLesChamps() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("Esprit");
        entreprise.setAdresse("Tunis");

        EntrepriseDTO dto = EntrepriseMapper.toDto(entreprise);

        assertNotNull(dto);
        assertEquals(1L, dto.getId().longValue());
        assertEquals("Esprit", dto.getNom());
        assertEquals("Tunis", dto.getAdresse());
    }

    @Test
    void toEntity_copieTousLesChamps() {
        EntrepriseDTO dto = new EntrepriseDTO(2L, "Sofrecom", "Ariana");

        Entreprise entreprise = EntrepriseMapper.toEntity(dto);

        assertNotNull(entreprise);
        assertEquals(2L, entreprise.getId().longValue());
        assertEquals("Sofrecom", entreprise.getNom());
        assertEquals("Ariana", entreprise.getAdresse());
    }

    @Test
    void toDto_null_retourneNull() {
        assertNull(EntrepriseMapper.toDto(null));
    }

    @Test
    void toEntity_null_retourneNull() {
        assertNull(EntrepriseMapper.toEntity(null));
    }
}
