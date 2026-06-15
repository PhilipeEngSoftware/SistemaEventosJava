package service;

import exception.EventoNaoEncontradoException;
import exception.ParticipanteNaoEncontradoException;
import model.Categoria;
import model.Evento;
import model.Participante;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class GerenciadorEventos{
    private Map<String, Evento> eventos;
    private Map<String, Participante> participante;
    private Map<Categoria, List<Evento>> eventosPorCategoria;

    public GerenciadorEventos(){
        this.eventos = new HashMap<>();
        this.participante = new HashMap<>();
        this.eventosPorCategoria = new HashMap<>();
    }

    public void cadastrarParticipante(String nome,String email){
        String id = String.valueOf(this.participante.size() + 1);
        Participante participante = new Participante(id, nome, email);
        this.participante.put(participante.getEmail(), participante);
    }

    public void criarEvento(String nome, LocalDateTime data, String local, int capacidade, Categoria categoria){
        String id = String.valueOf(eventos.size() + 1 );
        Evento evento = new Evento (id, nome, data, local, capacidade, categoria);
        this.eventos.put(id, evento);
    }

    public Evento buscarEvento(String id){
       Evento evento = this.eventos.get(id);
       if(evento == null){
           throw new EventoNaoEncontradoException("Evento não encontrado");
       }else {
           return evento;
       }
    }

    public void listarTodos(){
        for(Evento evento : this.eventos.values()){
            System.out.println("Id: " + evento.getId());
            System.out.println("Nome: " + evento.getNome());
            System.out.println("Local: " + evento.getLocal());
            System.out.println("Categoria: " + evento.getCategoria());
            System.out.println("Vagas: " + evento.getVagasDisponiveis());
            System.out.println("----------------------------------");
        }
    }
    public void listarPorCategoria(Categoria categoria){
        List<Evento> lista = this.eventosPorCategoria.get(categoria);
        for (Evento evento : lista){
            System.out.println("Id: " + evento.getId());
            System.out.println("Nome: " + evento.getNome());
            System.out.println("Local: " + evento.getLocal());
            System.out.println("Categoria: " + evento.getCategoria());
            System.out.println("Vagas: " + evento.getVagasDisponiveis());
            System.out.println("----------------------------------");

        }
    }

    public void inscreverParticipante(String idEvento,String idParticipante){
        Evento evento = this.eventos.get(idEvento);
        Participante participante = this.participante.get(idParticipante);
        if(evento == null){
            throw new EventoNaoEncontradoException("Evento não encontrado");
        }else if(participante == null) {
            throw new ParticipanteNaoEncontradoException("Participante não Encontrado");
        }else{
            evento.inscrever(participante);
        }
    }

    public void cancelarInscricao(String idEvento, String idParticipante){
        Evento evento = this.eventos.get(idEvento);
        Participante participante = this.participante.get(idParticipante);
        if(evento == null){
            throw new EventoNaoEncontradoException("Evento não encontrado");
        }else if(participante == null) {
            throw new ParticipanteNaoEncontradoException("Participante não Encontrado");
        }else{
            evento.cancelarInscricao(participante);
        }

    }
}
