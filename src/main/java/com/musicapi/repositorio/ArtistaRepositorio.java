package com.musicapi.repositorio;

import com.musicapi.model.Artista;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class ArtistaRepositorio {
    private static long artistaID = 1;

    private final List<Artista> artistas = new ArrayList<>();
    public List<Artista> mostrarTodos(){
        return artistas;
    }
    public Artista guardarArtista (Artista artista){
        artista.setArtistaId(artistaID);
        artistas.add(artista);
        artistaID++;
        return artista;
    }
    public Artista mostrarArtista(long ID){
        for(int i=0; i<artistas.size(); i++){
            if(artistas.get(i).getArtistaId().equals(ID)){
                return artistas.get(i);
            }
        }
        return null;
    }
    public Artista borrarArtista (long ID){
        for(int i=0;i<artistas.size(); i++){
            if(artistas.get(i).getArtistaId().equals(ID)){
                Artista random = artistas.get(i);
                artistas.remove(i);
                return random;
            }
        }
        return null;
    }
    public Artista actualizarArtista (long ID,Artista artista){
        for(int i=0;i<artistas.size(); i++){
            if(artistas.get(i).getArtistaId().equals(ID)){
                artistas.get(i).setNombre(artista.getNombre());
                artistas.get(i).setSolitsta(artista.getSolitsta());
                artistas.get(i).setGeneroPrincipal(artista.getGeneroPrincipal());
                return artista;
            }
        }
        return null;
    }
}
