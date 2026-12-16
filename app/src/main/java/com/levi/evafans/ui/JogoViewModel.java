package com.levi.evafans.ui;

import androidx.lifecycle.ViewModel;

import com.levi.evafans.quiz.MotorQuiz;

/**
 * Guarda o estado da partida para ele sobreviver à rotação da tela.
 */
public class JogoViewModel extends ViewModel {
    MotorQuiz motor;
    int escolhida = -1;
    boolean resultadoSalvo;
    int xpTotalDepois;
}
