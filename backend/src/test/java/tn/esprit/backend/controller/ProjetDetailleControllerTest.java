package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    private static final LocalDate DATE = LocalDate.of(2026, 1, 15);

    @Mock
    private IProjetDetailleService projetDetailleService;

    @InjectMocks
    private ProjetDetailleController controller;

    private ProjetDetaille detail(Long id, String technologie, Long projetId) {
        ProjetDetaille d = new ProjetDetaille();
        d.setId(id);
        d.setDescription("Description");
        d.setTechnologie(technologie);
        d.setCoutProvisoire(1500.0);
        d.setDateDebut(DATE);
        if (projetId != null) {
            Projet projet = new Projet();
            projet.setId(projetId);
            d.setProjet(projet);
        }
        return d;
    }

    @Test
    void addProjetDetaille_transmetLeProjetIdEtRetourneUnDto() {
        when(projetDetailleService.addProjetDetaille(any(ProjetDetaille.class)))
                .thenReturn(detail(1L, "Spring", 7L));

        ProjetDetailleDTO resultat = controller.addProjetDetaille(
                new ProjetDetailleDTO(null, "Description", "Spring", 1500.0, DATE, 7L));

        ArgumentCaptor<ProjetDetaille> envoye = ArgumentCaptor.forClass(ProjetDetaille.class);
        verify(projetDetailleService).addProjetDetaille(envoye.capture());
        assertEquals(7L, envoye.getValue().getProjet().getId().longValue());
        assertEquals(1500.0, envoye.getValue().getCoutProvisoire().doubleValue());
        assertEquals(1L, resultat.getId().longValue());
        assertEquals(7L, resultat.getProjetId().longValue());
    }

    @Test
    void updateProjetDetaille_convertitLeDtoEtRetourneUnDto() {
        when(projetDetailleService.updateProjetDetaille(any(ProjetDetaille.class)))
                .thenReturn(detail(1L, "Angular", null));

        ProjetDetailleDTO resultat = controller.updateProjetDetaille(
                new ProjetDetailleDTO(1L, "Description", "Angular", 1500.0, DATE, null));

        ArgumentCaptor<ProjetDetaille> envoye = ArgumentCaptor.forClass(ProjetDetaille.class);
        verify(projetDetailleService).updateProjetDetaille(envoye.capture());
        assertEquals(1L, envoye.getValue().getId().longValue());
        assertEquals("Angular", resultat.getTechnologie());
        assertNull(resultat.getProjetId());
    }

    @Test
    void deleteProjetDetaille_appelleLeService() {
        controller.deleteProjetDetaille(1L);

        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void getProjetDetailleById_existe_retourneUnDto() {
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(detail(1L, "Java", 7L));

        ProjetDetailleDTO resultat = controller.getProjetDetailleById(1L);

        assertNotNull(resultat);
        assertEquals(DATE, resultat.getDateDebut());
    }

    @Test
    void getProjetDetailleById_nExistePas_retourneNull() {
        when(projetDetailleService.getProjetDetailleById(99L)).thenReturn(null);

        assertNull(controller.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetailles_retourneDesDto() {
        when(projetDetailleService.getAllProjetsDetailles())
                .thenReturn(List.of(detail(1L, "A", null), detail(2L, "B", 7L)));

        List<ProjetDetailleDTO> resultat = controller.getAllProjetsDetailles();

        assertEquals(2, resultat.size());
        assertEquals(7L, resultat.get(1).getProjetId().longValue());
    }

    @Test
    void getProjetDetaillesByProjet_retourneDesDto() {
        when(projetDetailleService.getProjetDetaillesByProjet(7L)).thenReturn(List.of(detail(1L, "Docker", 7L)));

        List<ProjetDetailleDTO> resultat = controller.getProjetDetaillesByProjet(7L);

        assertEquals(1, resultat.size());
        assertEquals("Docker", resultat.get(0).getTechnologie());
    }

    @Test
    void assignProjetDetailleToProjet_retourneUnDto() {
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 7L)).thenReturn(detail(1L, "Jenkins", 7L));

        ProjetDetailleDTO resultat = controller.assignProjetDetailleToProjet(1L, 7L);

        assertEquals(7L, resultat.getProjetId().longValue());
    }
}
