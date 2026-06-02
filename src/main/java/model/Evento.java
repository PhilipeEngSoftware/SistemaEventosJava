package model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class Evento {
    private String id;
    private String nome;
    private LocalDateTime data;
    private String local;
    private int capacidade;
    private Categoria categoria;
    private Set<Participante> inscritos;
    private Queue<Participante> filaEspera;

    public Evento(String id, String nome, LocalDateTime data, String local, int capacidade,Categoria categoria){

        this. id = id;
        this.nome = nome;
        this.data = data;
        this.local = local;
        this.capacidade = capacidade;
        this.categoria = categoria;
        this.inscritos = new HashSet<>();
        this.filaEspera = new LinkedList<>();


    }



}
