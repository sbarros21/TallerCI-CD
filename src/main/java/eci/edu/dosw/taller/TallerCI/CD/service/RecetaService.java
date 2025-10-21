package eci.edu.dosw.taller.TallerCI.CD.service;


import eci.edu.dosw.taller.TallerCI.CD.model.Receta;
import eci.edu.dosw.taller.TallerCI.CD.model.TipoAutor;
import eci.edu.dosw.taller.TallerCI.CD.repository.RecetaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RecetaService {

    @Autowired
    private RecetaRepository recetaRepository;

    public Receta registrar(Receta receta) {
        if (receta.getTipoAutor() == null) {
            throw new IllegalArgumentException("Debe especificar el tipo de autor: TELEVIDENTE, PARTICIPANTE o CHEF.");
        }

        if (receta.getTipoAutor() == TipoAutor.PARTICIPANTE && receta.getTemporada() == null) {
            throw new IllegalArgumentException("Debe especificar la temporada si el autor es un PARTICIPANTE.");
        }

        if (receta.getTipoAutor() != TipoAutor.PARTICIPANTE) {
            receta.setTemporada(null);
        }

        return recetaRepository.save(receta);
    }

    public List<Receta> obtenerTodas() {
        return recetaRepository.findAll();
    }



    public Optional<Receta> obtenerPorId(String id) {
        return recetaRepository.findById(id);
    }



    public List<Receta> obtenerPorTipo(TipoAutor tipoAutor) {
        return recetaRepository.findByTipoAutor(tipoAutor);
    }



    public List<Receta> obtenerPorTemporada(Integer temporada) {
        return recetaRepository.findByTemporada(temporada);
    }


    public List<Receta> buscarPorIngrediente(String ingrediente) {
        return recetaRepository.findAll().stream()
                .filter(r -> r.getIngredientes() != null && r.getIngredientes().stream()
                        .anyMatch(i -> i.toLowerCase().contains(ingrediente.toLowerCase())))
                .collect(Collectors.toList());
    }



    public Receta actualizar(String id, Receta datosActualizados) {
        Optional<Receta> recetaExistente = recetaRepository.findById(id);

        if (recetaExistente.isEmpty()) {
            throw new IllegalArgumentException("No se encontró una receta con el ID proporcionado.");
        }
        Receta receta = recetaExistente.get();
        receta.setTitulo(datosActualizados.getTitulo());
        receta.setAutor(datosActualizados.getAutor());
        receta.setIngredientes(datosActualizados.getIngredientes());
        receta.setPasos(datosActualizados.getPasos());
        receta.setTipoAutor(datosActualizados.getTipoAutor());
        receta.setTemporada(datosActualizados.getTemporada());

        return recetaRepository.save(receta);
    }



    public void eliminar(String id) {
        recetaRepository.deleteById(id);
    }
}

