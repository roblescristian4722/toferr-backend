package org.cristian.about.controller;

import lombok.RequiredArgsConstructor;
import org.cristian.about.dto.AboutDTO;
import org.cristian.about.service.AboutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AboutController {

    private final AboutService service;

    @GetMapping("/api/about")
    public List<AboutDTO> getAbout() {
        return service.getAboutDTOs();
    }
}
