package model;

import java.util.ArrayList;
import java.util.List;

public class Participante {
    private String id;
    private  String nome;
    private  String email;
    private List<Evento> eventosInscritos;


    public Participante(String id, String nome, String email){
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.eventosInscritos = new ArrayList<>();
    }

    public String getId(){
        return this.id;
    }
    public String getNome(){
        return this.nome;
    }
    public String getEmail(){
        return this.email;
    }
    public List<Evento> getEventosInscritos(){
        return this.eventosInscritos;
    }

}
