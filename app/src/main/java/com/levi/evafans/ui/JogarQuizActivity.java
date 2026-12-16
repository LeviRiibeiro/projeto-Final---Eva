package com.levi.evafans.ui;

import android.content.res.ColorStateList;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.levi.evafans.R;
import com.levi.evafans.data.BancoException;
import com.levi.evafans.data.MembroDao;
import com.levi.evafans.data.PartidaDao;
import com.levi.evafans.data.PerguntaDao;
import com.levi.evafans.model.Membro;
import com.levi.evafans.model.Partida;
import com.levi.evafans.model.Pergunta;
import com.levi.evafans.quiz.CalculadoraNivel;
import com.levi.evafans.quiz.MotorQuiz;
import com.levi.evafans.util.Sessao;

import java.util.List;
import java.util.Random;

/**
 * Partida do quiz (RF07): mostra uma pergunta por vez, indica acerto ou erro,
 * soma pontos e no fim registra a partida e o XP do fã.
 */
public class JogarQuizActivity extends AppCompatActivity {

    /** Categoria da partida; ausente significa todas as categorias. */
    public static final String EXTRA_CATEGORIA = "com.levi.evafans.EXTRA_CATEGORIA";
    public static final int PERGUNTAS_POR_PARTIDA = 10;

    private JogoViewModel estado;
    private String categoria;

    private TextView txtCabecalho, txtPlacar, txtPergunta, txtFeedback;
    private LinearProgressIndicator barra;
    private final MaterialButton[] botoes = new MaterialButton[4];
    private MaterialButton btnProxima;
    private View areaPergunta, areaResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_jogar_quiz);
        categoria = getIntent().getStringExtra(EXTRA_CATEGORIA);
        estado = new ViewModelProvider(this).get(JogoViewModel.class);

        txtCabecalho = findViewById(R.id.txtCabecalho);
        txtPlacar = findViewById(R.id.txtPlacar);
        txtPergunta = findViewById(R.id.txtPergunta);
        txtFeedback = findViewById(R.id.txtFeedback);
        barra = findViewById(R.id.barraProgresso);
        botoes[0] = findViewById(R.id.btnAlt0);
        botoes[1] = findViewById(R.id.btnAlt1);
        botoes[2] = findViewById(R.id.btnAlt2);
        botoes[3] = findViewById(R.id.btnAlt3);
        btnProxima = findViewById(R.id.btnProxima);
        areaPergunta = findViewById(R.id.areaPergunta);
        areaResultado = findViewById(R.id.areaResultado);

        for (int i = 0; i < botoes.length; i++) {
            final int indice = i;
            botoes[i].setOnClickListener(v -> responder(indice));
        }
        btnProxima.setOnClickListener(v -> avancar());
        findViewById(R.id.btnJogarDeNovo).setOnClickListener(v -> {
            estado.motor = null;
            iniciar();
        });
        findViewById(R.id.btnVoltar).setOnClickListener(v -> finish());

        if (estado.motor == null) {
            iniciar();
        } else {
            mostrarEstadoAtual();
        }
    }

    private void iniciar() {
        try {
            PerguntaDao dao = new PerguntaDao(this);
            List<Pergunta> perguntas = categoria == null ? dao.listarTodas() : dao.listarPorCategoria(categoria);
            if (perguntas.isEmpty()) {
                Toast.makeText(this, R.string.sem_perguntas_categoria, Toast.LENGTH_LONG).show();
                finish();
                return;
            }
            estado.motor = new MotorQuiz(perguntas, PERGUNTAS_POR_PARTIDA, new Random());
            estado.escolhida = -1;
            estado.resultadoSalvo = false;
            areaResultado.setVisibility(View.GONE);
            areaPergunta.setVisibility(View.VISIBLE);
            mostrarEstadoAtual();
        } catch (BancoException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private void mostrarEstadoAtual() {
        MotorQuiz motor = estado.motor;
        if (estado.resultadoSalvo) {
            mostrarResultado();
            return;
        }
        Pergunta p = motor.perguntaAtual();
        String nomeCategoria = categoria == null ? getString(R.string.todas) : categoria;
        txtCabecalho.setText(getString(R.string.cabecalho_partida, nomeCategoria, motor.getNumeroAtual(), motor.getTotal()));
        barra.setMax(motor.getTotal());
        barra.setProgress(motor.getNumeroAtual() - (motor.isRespondida() ? 0 : 1));
        txtPlacar.setText(getString(R.string.placar, motor.getPontos(), motor.getSequencia()));
        txtPergunta.setText(p.getEnunciado());
        for (int i = 0; i < botoes.length; i++) {
            botoes[i].setText((char) ('A' + i) + ")  " + p.getAlternativa(i));
            botoes[i].setEnabled(!motor.isRespondida());
            pintar(botoes[i], R.color.eva_roxo, R.color.texto);
        }
        if (motor.isRespondida()) {
            marcarResposta(p, estado.escolhida, p.isCorreta(estado.escolhida), 0);
        } else {
            txtFeedback.setText("");
            btnProxima.setVisibility(View.INVISIBLE);
        }
    }

    private void responder(int indice) {
        MotorQuiz motor = estado.motor;
        if (motor.isRespondida()) {
            return;
        }
        int pontosAntes = motor.getPontos();
        Pergunta p = motor.perguntaAtual();
        boolean acertou = motor.responder(indice);
        estado.escolhida = indice;
        for (MaterialButton b : botoes) {
            b.setEnabled(false);
        }
        marcarResposta(p, indice, acertou, motor.getPontos() - pontosAntes);
        txtPlacar.setText(getString(R.string.placar, motor.getPontos(), motor.getSequencia()));
        barra.setProgress(motor.getNumeroAtual());
    }

    private void marcarResposta(Pergunta p, int escolhida, boolean acertou, int ganhou) {
        pintar(botoes[p.getIndiceCorreto()], R.color.acerto, R.color.acerto);
        if (!acertou && escolhida >= 0) {
            pintar(botoes[escolhida], R.color.erro, R.color.erro);
        }
        if (acertou) {
            txtFeedback.setTextColor(getColor(R.color.acerto));
            txtFeedback.setText(ganhou > 0 ? getString(R.string.acertou, ganhou) : getString(R.string.acertou_simples));
        } else {
            txtFeedback.setTextColor(getColor(R.color.erro));
            txtFeedback.setText(getString(R.string.errou, p.getAlternativa(p.getIndiceCorreto())));
        }
        btnProxima.setText(estado.motor.terminou() ? R.string.ver_resultado : R.string.proxima);
        btnProxima.setVisibility(View.VISIBLE);
    }

    private void avancar() {
        MotorQuiz motor = estado.motor;
        if (motor.terminou()) {
            salvarResultado();
            mostrarResultado();
            return;
        }
        motor.avancar();
        estado.escolhida = -1;
        mostrarEstadoAtual();
    }

    private void salvarResultado() {
        if (estado.resultadoSalvo) {
            return;
        }
        MotorQuiz motor = estado.motor;
        String apelido = Sessao.getApelido(this);
        String nomeCategoria = categoria == null ? getString(R.string.todas) : categoria;
        try {
            new PartidaDao(this).inserir(new Partida(apelido, nomeCategoria, motor.getAcertos(),
                    motor.getTotal(), motor.getPontos(), System.currentTimeMillis()));
            MembroDao membros = new MembroDao(this);
            membros.somarXp(apelido, motor.getPontos());
            Membro eu = membros.buscarPorApelido(apelido);
            estado.xpTotalDepois = eu == null ? motor.getPontos() : eu.getXp();
        } catch (BancoException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }
        estado.resultadoSalvo = true;
    }

    private void mostrarResultado() {
        MotorQuiz motor = estado.motor;
        areaPergunta.setVisibility(View.GONE);
        areaResultado.setVisibility(View.VISIBLE);
        barra.setProgress(motor.getTotal());
        int percentual = motor.getAcertos() * 100 / motor.getTotal();
        int titulo = percentual >= 80 ? R.string.resultado_titulo_bom
                : percentual >= 50 ? R.string.resultado_titulo_medio : R.string.resultado_titulo_ruim;
        ((TextView) findViewById(R.id.txtResultadoTitulo)).setText(titulo);
        ((TextView) findViewById(R.id.txtResultadoAcertos)).setText(
                getString(R.string.resultado_acertos, motor.getAcertos(), motor.getTotal(), motor.getPontos()));
        int nivel = CalculadoraNivel.nivel(estado.xpTotalDepois);
        ((TextView) findViewById(R.id.txtResultadoXp)).setText(
                getString(R.string.resultado_xp, motor.getPontos(), nivel, CalculadoraNivel.titulo(nivel)));
    }

    private void pintar(MaterialButton botao, int corBorda, int corTexto) {
        botao.setStrokeColor(ColorStateList.valueOf(getColor(corBorda)));
        botao.setTextColor(getColor(corTexto));
    }
}
