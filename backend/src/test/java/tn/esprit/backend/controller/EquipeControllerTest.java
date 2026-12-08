package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService equipeService;

    @InjectMocks
    private EquipeController controller;

    private Equipe equipe(Long id, String nom, Long entrepriseId) {
        Equipe e = new Equipe();
        e.setId(id);
        e.setNom(nom);
        e.setSpecialite("Backend");
        if (entrepriseId != null) {
            Entreprise entreprise = new Entreprise();
            entreprise.setId(entrepriseId);
            e.setEntreprise(entreprise);
        }
        return e;
    }

    @Test
    void addEquipe_transmetLEntrepriseIdEtRetourneUnDto() {
        when(equipeService.addEquipe(any(Equipe.class))).thenReturn(equipe(1L, "Alpha", 5L));

        EquipeDTO resultat = controller.addEquipe(new EquipeDTO(null, "Alpha", "Backend", 5L));

        ArgumentCaptor<Equipe> envoye = ArgumentCaptor.forClass(Equipe.class);
        verify(equipeService).addEquipe(envoye.capture());
        assertEquals(5L, envoye.getValue().getEntreprise().getId().longValue());
        assertEquals(1L, resultat.getId().longValue());
        assertEquals(5L, resultat.getEntrepriseId().longValue());
    }

    @Test
    void updateEquipe_convertitLeDtoEtRetourneUnDto() {
        when(equipeService.updateEquipe(any(Equipe.class))).thenReturn(equipe(1L, "Beta", null));

        EquipeDTO resultat = controller.updateEquipe(new EquipeDTO(1L, "Beta", "Backend", null));

        ArgumentCaptor<Equipe> envoye = ArgumentCaptor.forClass(Equipe.class);
        verify(equipeService).updateEquipe(envoye.capture());
        assertEquals(1L, envoye.getValue().getId().longValue());
        assertEquals("Beta", resultat.getNom());
        assertNull(resultat.getEntrepriseId());
    }

    @Test
    void deleteEquipe_appelleLeService() {
        controller.deleteEquipe(1L);

        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void getEquipeById_existe_retourneUnDto() {
        when(equipeService.getEquipeById(1L)).thenReturn(equipe(1L, "Alpha", 5L));

        EquipeDTO resultat = controller.getEquipeById(1L);

        assertNotNull(resultat);
        assertEquals(5L, resultat.getEntrepriseId().longValue());
    }

    @Test
    void getEquipeById_nExistePas_retourneNull() {
        when(equipeService.getEquipeById(99L)).thenReturn(null);

        assertNull(controller.getEquipeById(99L));
    }

    @Test
    void getAllEquipes_retourneDesDto() {
        when(equipeService.getAllEquipes()).thenReturn(List.of(equipe(1L, "A", null), equipe(2L, "B", 5L)));

        List<EquipeDTO> resultat = controller.getAllEquipes();

        assertEquals(2, resultat.size());
        assertEquals(5L, resultat.get(1).getEntrepriseId().longValue());
    }

    @Test
    void getEquipesByEntreprise_retourneDesDto() {
        when(equipeService.getEquipesByEntreprise(5L)).thenReturn(List.of(equipe(1L, "A", 5L)));

        List<EquipeDTO> resultat = controller.getEquipesByEntreprise(5L);

        assertEquals(1, resultat.size());
        assertEquals("A", resultat.get(0).getNom());
    }

    @Test
    void assignEquipeToEntreprise_retourneUnDto() {
        when(equipeService.assignEquipeToEntreprise(1L, 5L)).thenReturn(equipe(1L, "Alpha", 5L));

        EquipeDTO resultat = controller.assignEquipeToEntreprise(1L, 5L);

        assertEquals(5L, resultat.getEntrepriseId().longValue());
    }

    @Test
    void assignEquipeToProjet_retourneUnDto() {
        when(equipeService.assignEquipeToProjet(1L, 7L)).thenReturn(equipe(1L, "Alpha", null));

        EquipeDTO resultat = controller.assignEquipeToProjet(1L, 7L);

        assertEquals(1L, resultat.getId().longValue());
    }
}
