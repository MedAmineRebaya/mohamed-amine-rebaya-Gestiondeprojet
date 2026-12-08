package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService entrepriseService;

    @InjectMocks
    private EntrepriseController controller;

    private Entreprise entreprise(Long id, String nom) {
        Entreprise e = new Entreprise();
        e.setId(id);
        e.setNom(nom);
        e.setAdresse("Tunis");
        return e;
    }

    @Test
    void addEntreprise_convertitLeDtoEtRetourneUnDto() {
        when(entrepriseService.addEntreprise(any(Entreprise.class))).thenReturn(entreprise(1L, "Esprit"));

        EntrepriseDTO resultat = controller.addEntreprise(new EntrepriseDTO(null, "Esprit", "Tunis"));

        ArgumentCaptor<Entreprise> envoye = ArgumentCaptor.forClass(Entreprise.class);
        verify(entrepriseService).addEntreprise(envoye.capture());
        assertEquals("Esprit", envoye.getValue().getNom());
        assertEquals("Tunis", envoye.getValue().getAdresse());
        assertEquals(1L, resultat.getId().longValue());
        assertEquals("Esprit", resultat.getNom());
    }

    @Test
    void updateEntreprise_convertitLeDtoEtRetourneUnDto() {
        when(entrepriseService.updateEntreprise(any(Entreprise.class))).thenReturn(entreprise(1L, "Nouveau"));

        EntrepriseDTO resultat = controller.updateEntreprise(new EntrepriseDTO(1L, "Nouveau", "Tunis"));

        ArgumentCaptor<Entreprise> envoye = ArgumentCaptor.forClass(Entreprise.class);
        verify(entrepriseService).updateEntreprise(envoye.capture());
        assertEquals(1L, envoye.getValue().getId().longValue());
        assertEquals("Nouveau", resultat.getNom());
    }

    @Test
    void deleteEntreprise_appelleLeService() {
        controller.deleteEntreprise(1L);

        verify(entrepriseService).deleteEntreprise(1L);
    }

    @Test
    void getEntrepriseById_existe_retourneUnDto() {
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(entreprise(1L, "Esprit"));

        EntrepriseDTO resultat = controller.getEntrepriseById(1L);

        assertNotNull(resultat);
        assertEquals(1L, resultat.getId().longValue());
    }

    @Test
    void getEntrepriseById_nExistePas_retourneNull() {
        when(entrepriseService.getEntrepriseById(99L)).thenReturn(null);

        assertNull(controller.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises_retourneDesDto() {
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(entreprise(1L, "A"), entreprise(2L, "B")));

        List<EntrepriseDTO> resultat = controller.getAllEntreprises();

        assertEquals(2, resultat.size());
        assertEquals("B", resultat.get(1).getNom());
    }
}
