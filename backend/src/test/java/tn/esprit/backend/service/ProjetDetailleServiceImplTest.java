package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    private ProjetDetaille detail(Long id, String technologie) {
        ProjetDetaille d = new ProjetDetaille();
        d.setId(id);
        d.setDescription("Description " + id);
        d.setTechnologie(technologie);
        d.setCoutProvisoire(1500.0);
        d.setDateDebut(LocalDate.of(2026, 1, 15));
        return d;
    }

    @Test
    void addProjetDetaille_enregistreEtRetourneLeDetail() {
        ProjetDetaille d = detail(1L, "Spring Boot");
        when(projetDetailleRepository.save(d)).thenReturn(d);

        ProjetDetaille resultat = projetDetailleService.addProjetDetaille(d);

        assertNotNull(resultat);
        assertEquals(1L, resultat.getId().longValue());
        assertEquals("Spring Boot", resultat.getTechnologie());
        assertEquals(1500.0, resultat.getCoutProvisoire().doubleValue());
        verify(projetDetailleRepository).save(d);
    }

    @Test
    void updateProjetDetaille_enregistreEtRetourneLeDetailModifie() {
        ProjetDetaille d = detail(1L, "Angular");
        d.setCoutProvisoire(2000.0);
        when(projetDetailleRepository.save(d)).thenReturn(d);

        ProjetDetaille resultat = projetDetailleService.updateProjetDetaille(d);

        assertEquals("Angular", resultat.getTechnologie());
        assertEquals(2000.0, resultat.getCoutProvisoire().doubleValue());
        verify(projetDetailleRepository).save(d);
    }

    @Test
    void deleteProjetDetaille_supprimeParId() {
        projetDetailleService.deleteProjetDetaille(1L);

        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleById_existe_retourneLeDetail() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(detail(1L, "Java")));

        ProjetDetaille resultat = projetDetailleService.getProjetDetailleById(1L);

        assertNotNull(resultat);
        assertEquals(1L, resultat.getId().longValue());
    }

    @Test
    void getProjetDetailleById_nExistePas_retourneNull() {
        when(projetDetailleRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(projetDetailleService.getProjetDetailleById(99L));
    }

    @Test
    void getAllProjetsDetailles_retourneLaListe() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(detail(1L, "A"), detail(2L, "B")));

        List<ProjetDetaille> resultat = projetDetailleService.getAllProjetsDetailles();

        assertEquals(2, resultat.size());
    }

    @Test
    void getProjetDetaillesByProjet_retourneLesDetailsDuProjet() {
        when(projetDetailleRepository.findByProjetId(7L)).thenReturn(List.of(detail(1L, "Docker")));

        List<ProjetDetaille> resultat = projetDetailleService.getProjetDetaillesByProjet(7L);

        assertEquals(1, resultat.size());
        assertEquals("Docker", resultat.get(0).getTechnologie());
    }

    @Test
    void assignProjetDetailleToProjet_lieLeProjetAuDetail() {
        ProjetDetaille d = detail(1L, "Jenkins");
        Projet projet = new Projet();
        projet.setId(7L);
        projet.setSujet("Application DevOps");
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(d));
        when(projetRepository.findById(7L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(d)).thenReturn(d);

        ProjetDetaille resultat = projetDetailleService.assignProjetDetailleToProjet(1L, 7L);

        assertNotNull(resultat.getProjet());
        assertEquals(7L, resultat.getProjet().getId().longValue());
        verify(projetDetailleRepository).save(d);
    }
}
