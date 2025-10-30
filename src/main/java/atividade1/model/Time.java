package atividade1.model;

import lombok.Data;

import java.util.ArrayList;

@Data
public class Time implements Cloneable {
    private String nome;
    private String esporte;
    private String tecnico;
    private ArrayList<Jogador> jogadores = new ArrayList<Jogador>();

    @Override
    public Time clone() {
        try {
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return (Time) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    static public TimeBuilder builder(){
        return new TimeBuilder();
    }

    public void imprimir(){
        System.out.println("Nome: "+nome);
        System.out.println("Esporte: "+esporte);
        System.out.println("Técnico: "+tecnico);
        System.out.println("Jogadores:");
        for ( Jogador jogador : jogadores ){
            jogador.imprimir();
        }
    }

    public static class TimeBuilder {
        private Time instance = new Time();

        public TimeBuilder nome(String nome) {
            instance.setNome(nome);
            return this;
        }

        public TimeBuilder esporte(String esporte){
            instance.setEsporte(esporte);
            return this;
        }

        public TimeBuilder tecnico(String tecnico){
            instance.setTecnico(tecnico);
            return this;
        }

        public TimeBuilder jogador(Jogador jogador){
            instance.getJogadores().add(jogador);
            return this;
        }

        public Time build() throws Exception {
            if ( instance.getNome() == null ) throw new Exception("Nome não pode ser vazio");
            if ( instance.getEsporte() == null ) throw new Exception("Esporte não pode ser vazio");
            if ( instance.getTecnico() == null ) throw new Exception("Técnico não pode ser fazio");
            if ( instance.getJogadores().size() < 5 ) throw new Exception("Mínimo de 5 jogadores");

            return instance;
        }
    }
}
