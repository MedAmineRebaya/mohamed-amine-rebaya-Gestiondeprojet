package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    // new Equipe() (et non le builder) : la liste "projets" est bien initialisee
    private Equipe equipe(Long id, String nom) {
        Equipe e = new Equipe();
        e.setId(id);
        e.setNom(nom);
        e.setSpecialite("Backend");
        return e;
    }

    @Test
    void addEquipe_enregistreEtRetourneLEquipe() {
        Equipe e = equipe(1L, "Alpha");
        when(equipeRepository.save(e)).thenReturn(e);

        Equipe resultat = equipeService.addEquipe(e);

        assertNotNull(resultat);
        assertEquals(1L, resultat.getId().longValue());
        assertEquals("Alpha", resultat.getNom());
        verify(equipeRepository).save(e);
    }

    @Test
    void updateEquipe_enregistreEtRetourneLEquipeModifiee() {
        Equipe e = equipe(1L, "Beta");
        when(equipeRepository.save(e)).thenReturn(e);

        Equipe resultat = equipeService.updateEquipe(e);

        assertEquals("Beta", resultat.getNom());
        verify(equipeRepository).save(e);
    }

    @Test
    void deleteEquipe_supprimeParId() {
        equipeService.deleteEquipe(1L);

        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeById_existe_retourneLEquipe() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe(1L, "Alpha")));

        Equipe resultat = equipeService.getEquipeById(1L);

        assertNotNull(resultat);
        assertEquals(1L, resultat.getId().longValue());
    }

    @Test
    void getEquipeById_nExistePas_retourneNull() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(99L));
    }

    @Test
    void getAllEquipes_retourneLaListe() {
        when(equipeRepository.findAll()).thenReturn(List.of(equipe(1L, "A"), equipe(2L, "B")));

        List<Equipe> resultat = equipeService.getAllEquipes();

        assertEquals(2, resultat.size());
    }

    @Test
    void getEquipesByEntreprise_retourneLesEquipesDeLEntreprise() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(equipe(1L, "A")));

        List<Equipe> resultat = equipeService.getEquipesByEntreprise(5L);

        assertEquals(1, resultat.size());
        assertEquals("A", resultat.get(0).getNom());
    }

    @Test
    void assignEquipeToEntreprise_lieLEntrepriseALEquipe() {
        Equipe e = equipe(1L, "Alpha");
        Entreprise entreprise = new Entreprise();
        entreprise.setId(5L);
        entreprise.setNom("Esprit");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(e)).thenReturn(e);

        Equipe resultat = equipeService.assignEquipeToEntreprise(1L, 5L);

        assertNotNull(resultat.getEntreprise());
        assertEquals(5L, resultat.getEntreprise().getId().longValue());
        verify(equipeRepository).save(e);
    }

    @Test
    void assignEquipeToProjet_ajouteLeProjetALEquipe() {
        Equipe e = equipe(1L, "Alpha");
        Projet projet = new Projet();
        projet.setId(7L);
        projet.setSujet("Application DevOps");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(e)).thenReturn(e);

        Equipe resultat = equipeService.assignEquipeToProjet(1L, 7L);

        assertEquals(1, resultat.getProjets().size());
        assertEquals(7L, resultat.getProjets().get(0).getId().longValue());
        verify(equipeRepository).save(e);
    }
}
