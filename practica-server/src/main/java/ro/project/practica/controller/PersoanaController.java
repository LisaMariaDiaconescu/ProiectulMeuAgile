package ro.project.practica.controller;

import org.springframework.web.bind.annotation.*;
import ro.project.practica.dto.PersoanaDto;
import ro.project.practica.service.PersoanaService;

import java.util.List;

@RestController
@RequestMapping(path = "/api/v1/persoane")
public class PersoanaController {
    private final PersoanaService persoanaService;

    public PersoanaController(PersoanaService persoanaService) {
        this.persoanaService = persoanaService;
    }

    @CrossOrigin(origins="http://localhost:4200")
    @PostMapping
    public PersoanaDto savePersoana(@RequestBody PersoanaDto personToSave){
        return persoanaService.savePersoana(personToSave);
    }

    //@CrossOrigin(origins="http://localhost:4200")
    @GetMapping("/all")
    public List<PersoanaDto> getPersoane(@RequestParam String lang){
        return persoanaService.getPersoane(lang);
    }

    @GetMapping("/{id}")
    public PersoanaDto getPersoana(@PathVariable Long id){
        return persoanaService.getPersoana(id);
    }

    @DeleteMapping("/{id}")
    public PersoanaDto deletePersoana(@PathVariable Long id){
        return persoanaService.deletePersoana(id);
    }
}
