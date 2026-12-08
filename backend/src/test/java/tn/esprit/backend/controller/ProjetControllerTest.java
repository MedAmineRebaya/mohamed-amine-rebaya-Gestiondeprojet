package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService projetService;

    @InjectMocks
    private ProjetController controller;

    private Projet projet(Long id, String sujet) {
        Projet p = new Projet();
        p.setId(id);
        p.setSujet(sujet);
        return p;
    }

    @Test
    void addProjet_convertitLeDtoEtRetourneUnDto() {
        when(projetService.addProjet(any(Projet.class))).thenReturn(projet(1L, "DevOps"));

        ProjetDTO resultat = controller.addProjet(new ProjetDTO(null, "DevOps"));

        ArgumentCaptor<Projet> envoye = ArgumentCaptor.forClass(Projet.class);
        verify(projetService).addProjet(envoye.capture());
        assertEquals("DevOps", envoye.getValue().getSujet());
        assertEquals(1L, resultat.getId().longValue());
    }

    @Test
    void updateProjet_convertitLeDtoEtRetourneUnDto() {
        when(projetService.updateProjet(any(Projet.class))).thenReturn(projet(1L, "Modifie"));

        ProjetDTO resultat = controller.updateProjet(new ProjetDTO(1L, "Modifie"));

        ArgumentCaptor<Projet> envoye = ArgumentCaptor.forClass(Projet.class);
        verify(projetService).updateProjet(envoye.capture());
        assertEquals(1L, envoye.getValue().getId().longValue());
        assertEquals("Modifie", resultat.getSujet());
    }

    @Test
    void deleteProjet_appelleLeService() {
        controller.deleteProjet(1L);

        verify(projetService).deleteProjet(1L);
    }

    @Test
    void getProjetById_existe_retourneUnDto() {
        when(projetService.getProjetById(1L)).thenReturn(projet(1L, "DevOps"));

        ProjetDTO resultat = controller.getProjetById(1L);

        assertNotNull(resultat);
        assertEquals("DevOps", resultat.getSujet());
    }

    @Test
    void getProjetById_nExistePas_retourneNull() {
        when(projetService.getProjetById(99L)).thenReturn(null);

        assertNull(controller.getProjetById(99L));
    }

    @Test
    void getAllProjets_retourneDesDto() {
        when(projetService.getAllProjets()).thenReturn(List.of(projet(1L, "A"), projet(2L, "B")));

        List<ProjetDTO> resultat = controller.getAllProjets();

        assertEquals(2, resultat.size());
        assertEquals("A", resultat.get(0).getSujet());
    }
}
