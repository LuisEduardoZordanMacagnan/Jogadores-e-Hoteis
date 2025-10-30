package atividade1.model;

import lombok.Data;

import java.time.LocalDate;

@Data
public class Jogador implements Cloneable{
    private String nome;

    @Override
    public Jogador clone() {
        try {
            // TODO: copy mutable state here, so the clone can't change the internals of the original
            return (Jogador) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    public void imprimir(){
        System.out.println("Nome: "+nome);
    }

    static public JogadorBuilder builder(){
        return new JogadorBuilder();
    }

    static public class JogadorBuilder{
        private Jogador instance = new Jogador();

        public JogadorBuilder nome(String nome){
            instance.setNome(nome);
            return this;
        }

        public Jogador build() throws Exception {
            if ( instance.getNome() == null ) throw new Exception("Nome não pode ser vazio");
            return instance;
        }
    }
}
