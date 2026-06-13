package model;

import exception.ParticipanteJaInscritoException;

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

    public void inscrever(Participante participante){
        if(inscritos.contains(participante)){
            throw new ParticipanteJaInscritoException("Participante Já Inscrito neste Evento.");

        }else if(inscritos.size() >= capacidade){
            filaEspera.add(participante);
        }else {
            this.inscritos.add(participante);
        }

    }

    public void cancelarInscricao(Participante participante){
        inscritos.remove(participante);
        if(!filaEspera.isEmpty()){
            Participante proximo = filaEspera.poll();
            this.inscritos.add(proximo);

        }
    }

    public boolean isLotado(){
        if(this.inscritos.size() >= this.capacidade){
            return true;
        }
        return false;
    }

    public int getVagasDisponiveis(){
        int vaga = this.capacidade - inscritos.size();
        return vaga;
    }

    public String getId(){
        return this.id;
    }
    public String getNome(){
        return this.nome;
    }
    public LocalDateTime getData(){
        return this.data;
    }
    public String getLocal(){
        return this.local;
    }
    public int getCapacidade(){
        return this.capacidade;
    }
    public Categoria getCategoria(){
        return this.categoria;
    }
    public Set<Participante> getInscritos(){
        return this.inscritos;
    }
    public Queue<Participante> getFilaEspera(){
        return this.filaEspera;
    }


}
