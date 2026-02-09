package ro.project.practica.service;

import ro.project.practica.dto.PersoanaDto;

import java.util.List;

public interface PersoanaService {

    PersoanaDto savePersoana(PersoanaDto personToSave);

    List<PersoanaDto> getPersoane(String lang);

    PersoanaDto getPersoana(Long id);

    PersoanaDto deletePersoana(Long id);
}
