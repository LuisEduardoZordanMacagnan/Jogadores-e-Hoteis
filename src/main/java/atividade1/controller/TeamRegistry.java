package atividade1.controller;

import atividade1.model.Jogador;
import atividade1.model.Time;

import java.util.ArrayList;

public class TeamRegistry {
    static private TeamRegistry instance;
    private ArrayList<Time> times = new ArrayList<Time>();

    private TeamRegistry(){};

    static public TeamRegistry getInstance(){
        if ( instance == null ){
            instance = new TeamRegistry();
        }
        return instance;
    }

    public void addTime(Time time){
        times.add(time);
    }

    public ArrayList<Time> getTimes(){
        //return times;
        ArrayList<Time> timesClone = new ArrayList<Time>();
        for ( Time time : times ) {
            Time auxTime = time.clone();
            ArrayList<Jogador> auxJogadores = new ArrayList<Jogador>();
            for (Jogador jogador : time.getJogadores()) {
                auxJogadores.add(jogador.clone());
            }
            auxTime.setJogadores(auxJogadores);
            timesClone.add(auxTime);
        }
        return timesClone;
    }
}
