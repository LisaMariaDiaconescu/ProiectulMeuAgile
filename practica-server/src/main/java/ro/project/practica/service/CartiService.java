package ro.project.practica.service;

import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;
import ro.project.practica.dto.CartiDto;

import java.io.IOException;
import java.util.List;

public interface CartiService {

    CartiDto saveCarti(String bookToSave, String userId, MultipartFile file, MultipartFile imageFile) throws IOException;

    List<CartiDto> getCarti(String lang);

    CartiDto getCarti(Long id);

    ResponseEntity<Resource> downloadCartePdf(Long id);
}
