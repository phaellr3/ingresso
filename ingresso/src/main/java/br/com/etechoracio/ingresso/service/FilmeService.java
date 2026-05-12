package br.com.etechoracio.ingresso.service;

import br.com.etechoracio.ingresso.dto.FilmeResponseDto;
import br.com.etechoracio.ingresso.entity.Filme;
import br.com.etechoracio.ingresso.mapper.FilmeMapper;
import br.com.etechoracio.ingresso.repository.FilmeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class FilmeService {
    @Autowired
    private FilmeMapper filmeMapper;
    @Autowired
    private FilmeRepository filmeRepository;

    public List <FilmeResponseDto> findAll() {
        var filmes = filmeRepository.findAll();
        return filmeMapper.toResponseDTOList(filmes);
    }
}
