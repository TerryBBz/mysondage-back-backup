package com.terrybouleau.mysondage_back.service;

import com.terrybouleau.mysondage_back.model.Sondage;
import com.terrybouleau.mysondage_back.repository.QuestionRepository;
import com.terrybouleau.mysondage_back.repository.SondageRepository;
import com.terrybouleau.mysondage_back.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SondageServiceImplTest {

    @Mock
    private SondageRepository sondageRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private QuestionRepository questionRepository;

    @InjectMocks
    private SondageServiceImpl sondageService;

    @Test
    void findAll_retourne_la_liste_des_sondages() {
        Sondage s1 = new Sondage();
        s1.setTitle("Sondage 1");
        Sondage s2 = new Sondage();
        s2.setTitle("Sondage 2");
        when(sondageRepository.findAll()).thenReturn(List.of(s1, s2));

        List<Sondage> result = sondageService.findAll();

        assertEquals(2, result.size());
        assertEquals("Sondage 1", result.get(0).getTitle());
    }

    @Test
    void findById_retourne_le_sondage_quand_il_existe() {
        Sondage sondage = new Sondage();
        sondage.setTitle("Mon sondage");
        when(sondageRepository.findById(1L)).thenReturn(Optional.of(sondage));

        Optional<Sondage> result = sondageService.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("Mon sondage", result.get().getTitle());
    }

    @Test
    void findById_leve_une_exception_quand_le_sondage_nexiste_pas() {
        when(sondageRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(EntityNotFoundException.class, () -> sondageService.findById(99L));
    }

    @Test
    void create_appelle_save_et_retourne_le_sondage() {
        Sondage sondage = new Sondage();
        sondage.setTitle("Nouveau sondage");
        when(sondageRepository.save(sondage)).thenReturn(sondage);

        Sondage result = sondageService.create(sondage);

        verify(sondageRepository).save(sondage);
        assertEquals("Nouveau sondage", result.getTitle());
    }
}
