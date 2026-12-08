package tn.esprit.backend.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    private Entreprise entreprise(Long id, String nom) {
        Entreprise e = new Entreprise();
        e.setId(id);
        e.setNom(nom);
        e.setAdresse("Tunis");
        return e;
    }

    @Test
    void addEntreprise_enregistreEtRetourneLEntreprise() {
        Entreprise e = entreprise(1L, "Esprit");
        when(entrepriseRepository.save(e)).thenReturn(e);

        Entreprise resultat = entrepriseService.addEntreprise(e);

        assertNotNull(resultat);
        assertEquals(1L, resultat.getId().longValue());
        assertEquals("Esprit", resultat.getNom());
        verify(entrepriseRepository).save(e);
    }

    @Test
    void updateEntreprise_enregistreEtRetourneLEntrepriseModifiee() {
        Entreprise e = entreprise(1L, "Nouveau nom");
        when(entrepriseRepository.save(e)).thenReturn(e);

        Entreprise resultat = entrepriseService.updateEntreprise(e);

        assertEquals("Nouveau nom", resultat.getNom());
        verify(entrepriseRepository).save(e);
    }

    @Test
    void deleteEntreprise_supprimeParId() {
        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseById_existe_retourneLEntreprise() {
        Entreprise e = entreprise(1L, "Esprit");
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(e));

        Entreprise resultat = entrepriseService.getEntrepriseById(1L);

        assertNotNull(resultat);
        assertEquals(1L, resultat.getId().longValue());
    }

    @Test
    void getEntrepriseById_nExistePas_retourneNull() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises_retourneLaListe() {
        List<Entreprise> liste = List.of(entreprise(1L, "A"), entreprise(2L, "B"));
        when(entrepriseRepository.findAll()).thenReturn(liste);

        List<Entreprise> resultat = entrepriseService.getAllEntreprises();

        assertEquals(2, resultat.size());
        assertEquals("B", resultat.get(1).getNom());
    }
}
