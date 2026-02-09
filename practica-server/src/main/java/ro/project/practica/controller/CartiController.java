package ro.project.practica.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ro.project.practica.dto.CartiDto;
import ro.project.practica.entity.Carti;
import ro.project.practica.repository.CartiRepository;
import ro.project.practica.service.CartiService;

import java.io.File;
import java.io.IOException;
import java.util.Map;


import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/api/v1/carti")
public class CartiController {
    private final CartiService cartiService;
    @Autowired
    private CartiRepository cartiRepository;

    public CartiController(CartiService cartiService) {
        this.cartiService = cartiService;
    }

    @CrossOrigin(origins = "http://localhost:4200")
    @PostMapping
    public CartiDto saveCarti(@RequestParam("file") MultipartFile file,
                              @RequestParam("imageFile") MultipartFile imageFile,
                              @RequestParam("carte") String carte,
                              @RequestParam("userId") String userId) throws IOException {
        return cartiService.saveCarti(carte, userId, file, imageFile);
    }

    //@CrossOrigin(origins="http://localhost:4200")
    @GetMapping("/all")
    public List<CartiDto> getCarti(@RequestParam String lang) {
        return cartiService.getCarti(lang);
    }

    @GetMapping("/{id}")
    public CartiDto getCarti(@PathVariable Long id) {
        return cartiService.getCarti(id);
    }

    @CrossOrigin(origins = "http://localhost:4200")
    @GetMapping("/download/{id}")
    public ResponseEntity<Resource> downloadCartePdf(@PathVariable Long id) {
        return cartiService.downloadCartePdf(id);
    }


    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> downloadPdf(@PathVariable Long id) {
        Optional<Carti> optionalCarte = cartiRepository.findById(id);
        if (optionalCarte.isPresent() && optionalCarte.get().getPdfPath() != null) {
            File file = new File(optionalCarte.get().getPdfPath());
            if (!file.exists()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
            }

            Resource resource = new FileSystemResource(file);
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + file.getName())
                    .body(resource);
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
    }


}
