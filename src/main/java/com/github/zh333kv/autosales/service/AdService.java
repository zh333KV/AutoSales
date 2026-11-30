package com.github.zh333kv.autosales.service;

import com.github.zh333kv.autosales.dto.AdCreateRequest;
import com.github.zh333kv.autosales.entity.Ad;
import com.github.zh333kv.autosales.entity.User;

import java.util.List;

public interface AdService {
    Ad createAd(AdCreateRequest request, User author);
    List<Ad> findAll();
    Ad findById(Long id);
    List<Ad> search(String query, String city);
    List<Ad> findByAuthorId(Long authorId);
    Ad updateAd(Long adId, AdCreateRequest request, User currentUser);
    void deleteAd(Long adId, User currentUser);
    boolean canUserEdit(Ad ad, User currentUser);
    AdCreateRequest getEditRequest(Long adId, User currentUser);
}
