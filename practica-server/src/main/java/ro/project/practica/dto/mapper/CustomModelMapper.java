package ro.project.practica.dto.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.lang.Nullable;

import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import java.lang.reflect.Type;
public class CustomModelMapper extends ModelMapper {
    public <S, T> List<T> mapList(Collection<S> source, Class<T> targetClass) {
        return mapCollection(source, targetClass);
    }

    @Nullable
    public <S, T> List<T> mapCollection(Collection<S> source, Class<T> targetClass) {
        if (source == null) {
            return null;
        }
        return source
                .stream()
                .map(element -> super.map(element, targetClass))
                .collect(Collectors.toList());
    }

    @Nullable
    public <S, T> Page<T> mapPage(Page<S> source, Class<T> targetClass) {
        if (source == null) {
            return null;
        }

        List<T> targetList = source.getContent()
                .stream()
                .map(element -> super.map(element, targetClass))
                .collect(Collectors.toList());

        return new PageImpl<>(targetList, PageRequest.of(source.getNumber(), source.getSize(), source.getSort()),
                source.getTotalElements());
    }

    @Override
    @Nullable
    public <D> D map(Object source, Class<D> destinationType) {
        if (source == null) {
            return null;
        }
        return super.map(source, destinationType);
    }

    @Override
    @Nullable
    public <D> D map(Object source, Class<D> destinationType, String typeMapName) {
        if (source == null) {
            return null;
        }
        return super.map(source, destinationType, typeMapName);
    }

    @Override
    @Nullable
    public <D> D map(Object source, Type destinationType) {
        if (source == null) {
            return null;
        }
        return super.map(source, destinationType);
    }

    @Override
    @Nullable
    public <D> D map(Object source, Type destinationType, String typeMapName) {
        if (source == null) {
            return null;
        }
        return super.map(source, destinationType, typeMapName);
    }
}
