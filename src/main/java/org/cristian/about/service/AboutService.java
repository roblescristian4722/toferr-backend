package org.cristian.about.service;

import lombok.RequiredArgsConstructor;
import org.cristian.about.dto.AboutDTO;
import org.cristian.about.repository.AboutRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AboutService {

    public final AboutRepo repo;

    public List<AboutDTO> getAboutDTOs() {
        return repo.findAll()
                .stream()
                .map(e -> new AboutDTO(
                        e.getId(), e.getBio(), e.getTotalYearsOfExp(),
                                e.getEmployer(), e.getEmployed(), e.getLocation()))
                .collect(Collectors.toList());
    }
}
