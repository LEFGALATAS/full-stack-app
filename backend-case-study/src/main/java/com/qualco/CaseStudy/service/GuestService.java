package com.qualco.CaseStudy.service;

import com.qualco.CaseStudy.dto.GuestDTO;

import java.util.List;

public interface GuestService {
    List<GuestDTO> getAllGuests();
    GuestDTO getGuestById(Integer id);
    GuestDTO createGuest(GuestDTO guestDTO);
    GuestDTO updateGuest(Integer id, GuestDTO guestDTO);
    void deleteGuest(Integer id);
}
