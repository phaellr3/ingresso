package br.com.etechoracio.ingresso.mapper;

import br.com.etechoracio.ingresso.dto.FilmeResponseDto;
import br.com.etechoracio.ingresso.entity.Filme;
import org.mapstruct.Mapper;
import java.util.List;

@Mapper(componentModel = "spring")

public interface FilmeMapper {
    List<FilmeResponseDto> toResponseDTOList(List<Filme> entities);
}
