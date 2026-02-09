package ro.project.practica.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ro.project.practica.dto.CartiDto;
import ro.project.practica.dto.mapper.CustomModelMapper;
import ro.project.practica.entity.Carti;
import ro.project.practica.exceptie.ValidationException;
import ro.project.practica.repository.CartiRepository;
import ro.project.practica.service.CartiService;

import javax.transaction.Transactional;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;


@Service
public class CartiServiceImpl implements CartiService {
    private final CustomModelMapper customModelMapper;
    private final CartiRepository cartiRepository;

    public CartiServiceImpl(final CustomModelMapper customModelMapper,
                            final CartiRepository cartiRepository) {
        this.customModelMapper = customModelMapper;
        this.cartiRepository = cartiRepository;
    }

    @Override
    @Transactional
    public CartiDto saveCarti(String carte, String idUser, MultipartFile file, MultipartFile imageFile) throws IOException {
        CartiDto bookToSave = new ObjectMapper().readValue(carte, CartiDto.class);
        Long userId = new ObjectMapper().readValue(idUser, Long.class);

        if (bookToSave.getId() != null) {
            throw new ValidationException("Nu poate avea ID", bookToSave);
        }
        bookToSave.setIdAutor(userId);
        Carti cartiToSave = customModelMapper.map(bookToSave, Carti.class);
        Carti carti = cartiRepository.save(cartiToSave);

        String folderPath = createFolder(carti.getId());
        String filePath = addFileToFolder(folderPath, file, "pdf_carte.pdf");
        String imagePath = addFileToFolder(folderPath, imageFile, "coperta_carte.jpg");

        carti.setPdfPath(filePath);
        carti.setImgPath(imagePath);
        carti = cartiRepository.save(carti);

        return customModelMapper.map(carti, CartiDto.class);

    }

    @Override
    public ResponseEntity<Resource> downloadCartePdf(Long id) {
        try {
            Carti carte = cartiRepository.findById(id).orElse(null);

            String folderPath = carte.getPdfPath().substring(0, carte.getPdfPath().lastIndexOf("/"));
            Path filePath = Paths.get(folderPath).resolve("pdf_carte.pdf").normalize();
            Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists() || resource.isReadable()) {
                return ResponseEntity.ok()
                        .contentType(MediaType.APPLICATION_PDF)
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + resource.getFilename() + "\"")
                        .body(resource);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    private String createFolder(Long carteId) {
        String folderName = carteId.toString();

        String folderPath = "C:/practica/practica_fete/practica_fete/webapp/src/assets/carti/" + folderName;

        File folder = new File(folderPath);
        if (!folder.exists()) {
            if (folder.mkdirs()) {
                System.out.println("Folderul '" + folderName + "' a fost creat cu succes!");
                return folderPath;
            } else {
                System.out.println("Eroare la crearea folderului '" + folderName + "'.");
                return null;
            }
        } else {
            System.out.println("Folderul '" + folderName + "' există deja.");
            return folderPath;
        }
    }

    private String addFileToFolder(String folderPath, MultipartFile file, String fileName) throws IOException {
        File directory = new File(folderPath + "/");
        if (!directory.exists()) {
            directory.mkdirs();
        }

        String filePath = folderPath + "/" + fileName;
        File targetFile = new File(filePath);
        file.transferTo(targetFile);

        return filePath;
    }



    @Override
    public List<CartiDto> getCarti(String lang) {
        List<Carti> cartiDb = cartiRepository.findAll();
        return customModelMapper.mapList(cartiDb, CartiDto.class);
    }

    @Override
    public CartiDto getCarti(Long id) {
        Carti cartiDb = cartiRepository.findById(id).orElse(null);
        return customModelMapper.map(cartiDb, CartiDto.class);
    }
}
