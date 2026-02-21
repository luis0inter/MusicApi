package com.musicapi.controlador;

import com.musicapi.model.Artista;
import com.musicapi.servicio.ArtistaServicio;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/artistas")
public class ArtistaControlador {
    private final ArtistaServicio artistaServicio;
    public ArtistaControlador(ArtistaServicio artistaServicio){
        this.artistaServicio = artistaServicio;
    }
    @GetMapping
    public ResponseEntity<List<Artista>> verArtistas(){
        return new ResponseEntity<>(artistaServicio.mostrarTodos(), HttpStatus.OK);
    }
    @GetMapping("{artistaID}")
    public ResponseEntity<Artista> mostrarArtista(@PathVariable long artistaID){
        return new ResponseEntity<>(artistaServicio.mostrarArtista(artistaID),HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<String> guardarArtista(@RequestBody Artista artista){
        artistaServicio.guardarArtista(artista);
        return new ResponseEntity<>("Bienvenido artista: "+artista.getNombre()+" ^0^",HttpStatus.CREATED);
    }
    @DeleteMapping("{artistaID}")
    public ResponseEntity<String> eliminarArtista(@PathVariable long artistaID){
        Artista random = artistaServicio.borrarArtista(artistaID);
        if(random == null){
            return new ResponseEntity<>("No se encontro al artista ( ˘︹˘ )",HttpStatus.BAD_REQUEST);
        } else{
            return new ResponseEntity<>("Se ha borrado al artista: "+random.getNombre()+" ╯︿╰",HttpStatus.OK);
        }
    }
    @PutMapping("{artistaID}")
    public ResponseEntity<String> actualizarArtista(@PathVariable long artistaID,@RequestBody Artista artista){
        artistaServicio.actualizarArtista(artistaID,artista);
        return new ResponseEntity<>("Se han guardado los cambios, bienvenido "+artista.getNombre()+" ( •̀ ω •́ )✧",HttpStatus.OK);
    }
}
