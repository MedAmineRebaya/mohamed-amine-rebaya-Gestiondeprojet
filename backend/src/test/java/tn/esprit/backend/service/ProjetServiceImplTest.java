package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    private Projet projet(Long id, String sujet) {
        Projet p = new Projet();
        p.setId(id);
        p.setSujet(sujet);
        return p;
    }

    @Test
    void addProjet_enregistreEtRetourneLeProjet() {
        Projet p = projet(1L, "Application DevOps");
        when(projetRepository.save(p)).thenReturn(p);

        Projet resultat = projetService.addProjet(p);

        assertNotNull(resultat);
        assertEquals(1L, resultat.getId().longValue());
        assertEquals("Application DevOps", resultat.getSujet());
        verify(projetRepository).save(p);
    }

    @Test
    void updateProjet_enregistreEtRetourneLeProjetModifie() {
        Projet p = projet(1L, "Sujet modifie");
        when(projetRepository.save(p)).thenReturn(p);

        Projet resultat = projetService.updateProjet(p);

        assertEquals("Sujet modifie", resultat.getSujet());
        verify(projetRepository).save(p);
    }

    @Test
    void deleteProjet_supprimeParId() {
        projetService.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetById_existe_retourneLeProjet() {
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet(1L, "Sujet")));

        Projet resultat = projetService.getProjetById(1L);

        assertNotNull(resultat);
        assertEquals(1L, resultat.getId().longValue());
    }

    @Test
    void getProjetById_nExistePas_retourneNull() {
        when(projetRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(99L));
    }

    @Test
    void getAllProjets_retourneLaListe() {
        when(projetRepository.findAll()).thenReturn(List.of(projet(1L, "A"), projet(2L, "B")));

        List<Projet> resultat = projetService.getAllProjets();

        assertEquals(2, resultat.size());
        assertEquals("A", resultat.get(0).getSujet());
    }
}
