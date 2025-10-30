package atividade1.view;

import atividade1.controller.TeamRegistry;
import atividade1.model.Jogador;
import atividade1.model.Time;

public class Main {
    public static void main(String[] args) throws Exception {
        TeamRegistry tr = TeamRegistry.getInstance();

        tr.addTime(
                Time.builder()
                        .nome("Teste")
                        .esporte("Esporte1")
                        .tecnico("Eu")
                        .jogador(Jogador.builder()
                                .nome("João")
                                .build())
                        .jogador(Jogador.builder()
                                .nome("Jose")
                                .build())
                        .jogador(Jogador.builder()
                                .nome("a")
                                .build())
                        .jogador(Jogador.builder()
                                .nome("b")
                                .build())
                        .jogador(Jogador.builder()
                                .nome("c")
                                .build())
                        .build()
        );

        tr.addTime(
                Time.builder()
                        .nome("Teste 2")
                        .esporte("Esporte 2")
                        .tecnico("Tu")
                        .jogador(Jogador.builder()
                                .nome("Abacate")
                                .build())
                        .jogador(Jogador.builder()
                                .nome("Sus")
                                .build())
                        .jogador(Jogador.builder()
                                .nome("Pessego")
                                .build())
                        .jogador(Jogador.builder()
                                .nome("Banana")
                                .build())
                        .jogador(Jogador.builder()
                                .nome("Maçã")
                                .build())
                        .jogador(Jogador.builder()
                                .nome("Melância")
                                .build())
                        .jogador(Jogador.builder()
                                .nome("Tangerina")
                                .build())
                        .build()
        );

        for ( Time time : tr.getTimes() ){
            time.imprimir();
            System.out.println();
        }
    }
}
