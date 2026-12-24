package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @InjectMocks
    private EntrepriseServiceImpl entrepriseService;

    private Entreprise entreprise;

    @BeforeEach
    void setUp() {
        entreprise = Entreprise.builder()
                .id(1L)
                .nom("Esprit Tech")
                .adresse("Tunis")
                .build();
    }

    @Test
    void testAddEntreprise() {
        when(entrepriseRepository.save(any(Entreprise.class))).thenReturn(entreprise);

        Entreprise result = entrepriseService.addEntreprise(entreprise);

        assertNotNull(result);
        assertEquals("Esprit Tech", result.getNom());
        verify(entrepriseRepository, times(1)).save(entreprise);
    }

    @Test
    void testUpdateEntreprise() {
        when(entrepriseRepository.save(any(Entreprise.class))).thenReturn(entreprise);

        Entreprise result = entrepriseService.updateEntreprise(entreprise);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(entrepriseRepository, times(1)).save(entreprise);
    }

    @Test
    void testDeleteEntreprise() {
        doNothing().when(entrepriseRepository).deleteById(1L);

        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository, times(1)).deleteById(1L);
    }

    @Test
    void testGetEntrepriseById() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));

        Entreprise result = entrepriseService.getEntrepriseById(1L);

        assertNotNull(result);
        assertEquals("Esprit Tech", result.getNom());
        verify(entrepriseRepository, times(1)).findById(1L);
    }

    @Test
    void testGetAllEntreprises() {
        when(entrepriseRepository.findAll()).thenReturn(Arrays.asList(entreprise));

        List<Entreprise> result = entrepriseService.getAllEntreprises();

        assertEquals(1, result.size());
        verify(entrepriseRepository, times(1)).findAll();
    }
}
