
package eci.edu.dosw.taller.TallerCI.CD.controller;

import eci.edu.dosw.taller.TallerCI.CD.model.Receta;
import eci.edu.dosw.taller.TallerCI.CD.model.TipoAutor;
import eci.edu.dosw.taller.TallerCI.CD.service.RecetaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recetas")
@CrossOrigin(origins = "*")
public class RecetaController {

    @Autowired
    private RecetaService recetaService;

    //Registrar una receta
    @PostMapping
    public ResponseEntity<?> registrar(@RequestBody Receta receta) {
        try {
            Receta nueva = recetaService.registrar(receta);
            return ResponseEntity.ok(nueva);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error al registrar la receta.");
        }
    }

    @GetMapping
    public List<Receta> obtenerTodas() {
        return recetaService.obtenerTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable String id) {
        return recetaService.obtenerPorId(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(404).body("Receta no encontrada"));
    }
    @GetMapping("/tipo/{tipoAutor}")
    public ResponseEntity<?> obtenerPorTipo(@PathVariable String tipoAutor) {
        try {
            TipoAutor tipo = TipoAutor.valueOf(tipoAutor.toUpperCase());
            List<Receta> recetas = recetaService.obtenerPorTipo(tipo);
            return ResponseEntity.ok(recetas);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body("Tipo de autor inválido. Use TELEVIDENTE, PARTICIPANTE o CHEF.");
        }
    }

    //(solo aplica a participantes)
    @GetMapping("/temporada/{temporada}")
    public List<Receta> obtenerPorTemporada(@PathVariable Integer temporada) {
        return recetaService.obtenerPorTemporada(temporada);
    }


    @GetMapping("/buscar/{ingrediente}")
    public List<Receta> buscarPorIngrediente(@PathVariable String ingrediente) {
        return recetaService.buscarPorIngrediente(ingrediente);
    }



    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable String id, @RequestBody Receta receta) {
        try {
            Receta actualizada = recetaService.actualizar(id, receta);
            return ResponseEntity.ok(actualizada);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Error al actualizar la receta.");
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable String id) {
        recetaService.eliminar(id);
        return ResponseEntity.ok("Receta eliminada correctamente");
    }
}
