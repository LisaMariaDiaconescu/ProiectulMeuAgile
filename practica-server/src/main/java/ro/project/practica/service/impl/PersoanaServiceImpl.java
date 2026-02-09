package ro.project.practica.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import ro.project.practica.dto.PersoanaDto;
import ro.project.practica.entity.Persoana;
import ro.project.practica.exceptie.ValidationException;
import ro.project.practica.dto.mapper.CustomModelMapper;
import ro.project.practica.repository.PersoanaRepository;
import ro.project.practica.service.PersoanaService;

import java.util.List;


@Service
public class PersoanaServiceImpl implements PersoanaService {
    private final CustomModelMapper customModelMapper;
    private final PersoanaRepository persoanaRepository;
    public PersoanaServiceImpl(final CustomModelMapper customModelMapper, final PersoanaRepository persoanaRepository) {
        this.customModelMapper=customModelMapper;
        this.persoanaRepository=persoanaRepository;
    }

    @Override
    public PersoanaDto savePersoana(PersoanaDto personToSave) {

        if (personToSave.getId() != null) {
            throw new ValidationException("Nu poate avea ID", personToSave);
        }
        Persoana persoanaToSave=customModelMapper.map(personToSave, Persoana.class);
        Persoana persoana=persoanaRepository.save(persoanaToSave);
        return customModelMapper.map(persoana, PersoanaDto.class);

        }

    @Override
    public List<PersoanaDto> getPersoane(String lang) {
        List<Persoana> persoaneDb=persoanaRepository.findAll();
        return customModelMapper.mapList(persoaneDb,PersoanaDto.class);
    }

    @Override
    public PersoanaDto getPersoana(Long id) {
        Persoana persoaneDb=persoanaRepository.findById(id).orElse(null);
        return customModelMapper.map(persoaneDb, PersoanaDto.class);
    }

    @Override
    public PersoanaDto deletePersoana(Long id) {
        Persoana persoaneDb=persoanaRepository.findById(id).orElse(null);
        persoanaRepository.delete(persoaneDb);
        return customModelMapper.map(persoaneDb, PersoanaDto.class);
    }
}
