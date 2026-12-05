package com.github.zh333kv.autosales.service.impl;

import com.github.zh333kv.autosales.dto.AdCreateRequest;
import com.github.zh333kv.autosales.entity.Ad;
import com.github.zh333kv.autosales.entity.AdImage;
import com.github.zh333kv.autosales.entity.User;
import com.github.zh333kv.autosales.repository.AdRepository;
import com.github.zh333kv.autosales.service.FileStorageService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AdServiceImplTest {
    @Mock
    private AdRepository adRepository;
    @Mock
    private FileStorageService fileStorageService;
    @InjectMocks
    private AdServiceImpl adService;
    private User user(Long id) {
        User user = new User();
        user.setId(id);
        return user;
    }

    private Ad adOf(Long adId, User author) {
        Ad ad = new Ad();
        ad.setId(adId);
        ad.setAuthor(author);
        return ad;
    }

    @Test
    void canUserEdit_shouldReturnTrueForOwner() {
        assertTrue(adService.canUserEdit(adOf(1L, user(1L)), user(1L)));
    }

    @Test
    void canUserEdit_shouldReturnFalseForAnotherUser() {
        assertFalse(adService.canUserEdit(adOf(1L, user(1L)), user(2L)));
    }

    @Test
    void updateAd_shouldThrowForNonOwnerAndNotSave() {
        Ad ad = adOf(10L, user(1L));
        when(adRepository.findById(10L)).thenReturn(Optional.of(ad));
        assertThrows(AccessDeniedException.class,
                () -> adService.updateAd(10L, null, user(2L)));
        verify(adRepository, never()).save(any());
    }

    @Test
    void deleteAd_shouldThrowForNonOwnerAndKeepEverything() {
        Ad ad = adOf(10L, user(1L));
        when(adRepository.findById(10L)).thenReturn(Optional.of(ad));
        assertThrows(AccessDeniedException.class,
                () -> adService.deleteAd(10L, user(2L)));
        verify(adRepository, never()).delete(any());
        verifyNoInteractions(fileStorageService);
    }

    @Test
    void createAd_shouldSaveImageAndLinkItToAd() throws IOException {
        MockMultipartFile file = new MockMultipartFile("images", "car.png", "image/png", new byte[]{1, 2, 3});
        AdCreateRequest request = new AdCreateRequest();
        request.setTitle("Audi A6");
        request.setDescription("Описание");
        request.setPrice(new BigDecimal("15000"));
        request.setCity("Минск");
        request.setImages(new MultipartFile[]{file});
        when(fileStorageService.save(file)).thenReturn("abc.png");
        when(adRepository.save(any(Ad.class))).thenAnswer(inv -> inv.getArgument(0));

        Ad result = adService.createAd(request, user(1L));

        assertEquals("Audi A6", result.getTitle());
        assertEquals(1, result.getImages().size());
        AdImage image = result.getImages().get(0);
        assertEquals("/uploads/abc.png", image.getFilePath());
        assertSame(result, image.getAd());
    }

    @Test
    void search_shouldPassCityAndTextTogether() {
        when(adRepository.search("%bmw%", "%москва%")).thenReturn(List.of());

        adService.search("  bmw ", " Москва ");

        verify(adRepository).search("%bmw%", "%москва%");
    }

    @Test
    void search_shouldTreatBlankFiltersAsMissing() {
        when(adRepository.search("%", "%")).thenReturn(List.of());

        adService.search("   ", " ");

        verify(adRepository).search("%", "%");
    }
}