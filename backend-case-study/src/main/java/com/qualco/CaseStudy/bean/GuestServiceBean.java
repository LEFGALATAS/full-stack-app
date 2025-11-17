package com.qualco.CaseStudy.bean;

import com.qualco.CaseStudy.dto.GuestDTO;
import com.qualco.CaseStudy.entity.Guest;
import com.qualco.CaseStudy.repository.GuestRepository;
import com.qualco.CaseStudy.service.GuestService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GuestServiceBean implements GuestService {

    private final GuestRepository guestRepository;

    public GuestServiceBean(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    @Override
    public List<GuestDTO> getAllGuests() {
        return guestRepository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public GuestDTO getGuestById(Integer id) {
        return guestRepository.findById(id)
                .map(this::mapToDTO)
                .orElseThrow(() -> new RuntimeException("Guest not found"));
    }

    @Override
    public GuestDTO createGuest(GuestDTO guestDTO) {
        Guest guest = new Guest();
        guest.setName(guestDTO.getName());
        return mapToDTO(guestRepository.save(guest));
    }

    @Override
    public GuestDTO updateGuest(Integer id, GuestDTO guestDTO) {
        Guest guest = guestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Guest not found"));
        guest.setName(guestDTO.getName());
        return mapToDTO(guestRepository.save(guest));
    }

    @Override
    public void deleteGuest(Integer id) {
        guestRepository.deleteById(id);
    }

    private GuestDTO mapToDTO(Guest guest) {
        GuestDTO dto = new GuestDTO();
        dto.setId(guest.getId());
        dto.setName(guest.getName());
        return dto;
    }
}

