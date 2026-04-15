package com.Mella.Benjamin.Repository;

import java.util.ArrayList;
import java.util.List;

import com.Mella.Benjamin.model.Evento;

public class RepositoryEvento {
    private List<Evento> listaEventos = new ArrayList<>();

    public List<Evento> obtenerEventos() {
        return listaEventos;
    }

    public Evento buscarPorId(int id) {
        for (Evento evento : listaEventos) {
            if (evento.getId() == id) {
                return evento;
            }
        }
        return null; 
    }

    public Evento RegistrarEvento(Evento ev) {
        listaEventos.add(ev);
        return ev; 
    }

    public Evento actualizar(Evento ev) {
        int id = 0;
        int idModif = 0;

        for (int i = 0; i < listaEventos.size(); i++) {
            if (listaEventos.get(i).getId() == ev.getId()) {
                id = ev.getId();
                idModif = i;
            }
        }

        Evento evento1 = new Evento();
        evento1.setId(id);
        evento1.setNombre(ev.getNombre());
        evento1.setTipoevento(ev.getTipoevento());
        evento1.setFecha(ev.getFecha());
        evento1.setLugar(ev.getLugar());
        evento1.setCapacidad(ev.getCapacidad());

        listaEventos.set(idModif, evento1);
        return evento1; 
    }

    public void eliminar(int id) {
        listaEventos.removeIf(x -> x.getId() == id);
    }
}

