package com.levi.evafans.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.levi.evafans.R;
import com.levi.evafans.data.BancoException;
import com.levi.evafans.data.PerguntaDao;
import com.levi.evafans.model.Pergunta;
import com.levi.evafans.validacao.ValidadorPergunta;

import java.util.List;

/**
 * Aba Quiz: lista as perguntas (RF02), filtra por categoria, abre para editar (RF03/RF04),
 * exclui com confirmação (RF05) e inicia partidas (RF07).
 */
public class QuizFragment extends Fragment implements PerguntaAdapter.Listener {

    private static final String ESTADO_CATEGORIA = "categoria";

    private PerguntaDao dao;
    private PerguntaAdapter adapter;
    private TextView txtTotal;
    private TextView txtVazio;
    private String categoriaSelecionada;

    public QuizFragment() {
        super(R.layout.fragment_quiz);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        dao = new PerguntaDao(requireContext());
        txtTotal = view.findViewById(R.id.txtTotalPerguntas);
        txtVazio = view.findViewById(R.id.txtVazio);

        if (savedInstanceState != null) {
            categoriaSelecionada = savedInstanceState.getString(ESTADO_CATEGORIA);
        }

        RecyclerView lista = view.findViewById(R.id.listaPerguntas);
        lista.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new PerguntaAdapter(this);
        lista.setAdapter(adapter);

        montarChips(view.findViewById(R.id.grupoCategorias));

        view.findViewById(R.id.fabNovaPergunta).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), FormPerguntaActivity.class)));

        view.findViewById(R.id.btnPartidaRapida).setOnClickListener(v -> iniciarPartida());
    }

    @Override
    public void onResume() {
        super.onResume();
        carregar();
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(ESTADO_CATEGORIA, categoriaSelecionada);
    }

    private void montarChips(ChipGroup grupo) {
        grupo.addView(criarChip(getString(R.string.todas), null));
        for (String categoria : ValidadorPergunta.CATEGORIAS) {
            grupo.addView(criarChip(categoria, categoria));
        }
    }

    private Chip criarChip(String texto, String categoria) {
        Chip chip = new Chip(requireContext());
        chip.setText(texto);
        chip.setCheckable(true);
        chip.setChecked(categoria == null ? categoriaSelecionada == null : categoria.equals(categoriaSelecionada));
        chip.setOnCheckedChangeListener((botao, marcado) -> {
            if (marcado) {
                categoriaSelecionada = categoria;
                carregar();
            }
        });
        return chip;
    }

    private void carregar() {
        try {
            List<Pergunta> perguntas = categoriaSelecionada == null
                    ? dao.listarTodas()
                    : dao.listarPorCategoria(categoriaSelecionada);
            adapter.atualizar(perguntas);
            txtVazio.setVisibility(perguntas.isEmpty() ? View.VISIBLE : View.GONE);
            txtTotal.setText(getString(R.string.perguntas_dos_fas, dao.contar()));
        } catch (BancoException e) {
            Toast.makeText(requireContext(), e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void iniciarPartida() {
        Intent intent = new Intent(requireContext(), JogarQuizActivity.class);
        if (categoriaSelecionada != null) {
            intent.putExtra(JogarQuizActivity.EXTRA_CATEGORIA, categoriaSelecionada);
        }
        startActivity(intent);
    }

    @Override
    public void aoAbrir(Pergunta pergunta) {
        Intent intent = new Intent(requireContext(), FormPerguntaActivity.class);
        intent.putExtra(FormPerguntaActivity.EXTRA_ID, pergunta.getId());
        startActivity(intent);
    }

    @Override
    public void aoExcluir(Pergunta pergunta) {
        new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.confirmar_exclusao_titulo)
                .setMessage(R.string.confirmar_exclusao_msg)
                .setNegativeButton(R.string.cancelar, null)
                .setPositiveButton(R.string.excluir, (d, w) -> {
                    try {
                        dao.excluir(pergunta.getId());
                        Toast.makeText(requireContext(), R.string.pergunta_excluida, Toast.LENGTH_SHORT).show();
                        carregar();
                    } catch (BancoException e) {
                        Toast.makeText(requireContext(), e.getMessage(), Toast.LENGTH_LONG).show();
                    }
                })
                .show();
    }
}
