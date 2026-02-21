package com.musicapi.servicio;

import com.musicapi.model.Artista;
import com.musicapi.repositorio.ArtistaRepositorio;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ArtistaServicio {
    private final ArtistaRepositorio artistaRepositorio;
    public ArtistaServicio(ArtistaRepositorio artistaRepositorio){
        this.artistaRepositorio = artistaRepositorio;
    }
    public List<Artista> mostrarTodos(){
        return artistaRepositorio.mostrarTodos();
    }
    public Artista guardarArtista(Artista artista){return artistaRepositorio.guardarArtista(artista);}
    public Artista borrarArtista(long ID){return artistaRepositorio.borrarArtista(ID);}
    public Artista mostrarArtista(long ID){return artistaRepositorio.mostrarArtista(ID);}
    public Artista actualizarArtista(long ID, Artista artista){return artistaRepositorio.actualizarArtista(ID,artista);}
}
