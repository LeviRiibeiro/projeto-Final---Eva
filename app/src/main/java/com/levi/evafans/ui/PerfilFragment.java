package com.levi.evafans.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.levi.evafans.R;
import com.levi.evafans.data.BancoException;
import com.levi.evafans.data.MembroDao;
import com.levi.evafans.data.PartidaDao;
import com.levi.evafans.model.Membro;
import com.levi.evafans.model.Partida;
import com.levi.evafans.quiz.CalculadoraNivel;
import com.levi.evafans.util.Sessao;
import com.levi.evafans.validacao.DadosInvalidosException;
import com.levi.evafans.validacao.ValidadorPergunta;

import java.util.List;

/**
 * Aba Perfil: nível, título, XP e estatísticas do fã, com edição de apelido e personagem favorito.
 */
public class PerfilFragment extends Fragment {

    private MembroDao membroDao;
    private Membro eu;

    public PerfilFragment() {
        super(R.layout.fragment_perfil);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        membroDao = new MembroDao(requireContext());
        view.findViewById(R.id.btnEditarPerfil).setOnClickListener(v -> abrirEdicao());
    }

    @Override
    public void onResume() {
        super.onResume();
        carregar();
    }

    private void carregar() {
        View v = requireView();
        String apelido = Sessao.getApelido(requireContext());
        try {
            eu = membroDao.buscarPorApelido(apelido);
            if (eu == null) {
                eu = new Membro(apelido, "", "avatar_usuario", 0, false);
                membroDao.inserirSeNaoExistir(eu);
            }
            List<Partida> partidas = new PartidaDao(requireContext()).doMembro(apelido);
            int acertos = 0, total = 0;
            for (Partida p : partidas) {
                acertos += p.getAcertos();
                total += p.getTotal();
            }
            List<Membro> ranking = membroDao.ranking();
            int posicao = 1;
            for (int i = 0; i < ranking.size(); i++) {
                if (ranking.get(i).getApelido().equals(apelido)) {
                    posicao = i + 1;
                }
            }

            Avatares.aplicar(v.findViewById(R.id.avatarPerfil), apelido, eu);
            ((TextView) v.findViewById(R.id.txtApelidoPerfil)).setText(apelido);
            Patentes.aplicarArcoIris(v.findViewById(R.id.txtPatentePerfil), Patentes.texto(apelido, eu.getXp()));
            String favorito = eu.getPersonagemFavorito() == null || eu.getPersonagemFavorito().isEmpty()
                    ? "?" : eu.getPersonagemFavorito();
            ((TextView) v.findViewById(R.id.txtFavorito)).setText(getString(R.string.favorito, favorito));
            int nivel = CalculadoraNivel.nivel(eu.getXp());
            ((TextView) v.findViewById(R.id.txtNivelPerfil)).setText(
                    getString(R.string.nivel_titulo, nivel, CalculadoraNivel.titulo(nivel)));
            int progresso = CalculadoraNivel.progressoPercentual(eu.getXp());
            ((LinearProgressIndicator) v.findViewById(R.id.barraXp)).setProgress(progresso);
            ((TextView) v.findViewById(R.id.txtProgresso)).setText(getString(R.string.progresso_nivel, progresso));
            ((TextView) v.findViewById(R.id.txtXpTotal)).setText(String.valueOf(eu.getXp()));
            ((TextView) v.findViewById(R.id.txtPartidas)).setText(String.valueOf(partidas.size()));
            ((TextView) v.findViewById(R.id.txtAcertos)).setText(total == 0 ? "-" : (acertos * 100 / total) + "%");
            ((TextView) v.findViewById(R.id.txtPosicaoPerfil)).setText(posicao + "º");
        } catch (BancoException e) {
            Toast.makeText(requireContext(), e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void abrirEdicao() {
        View dialogo = LayoutInflater.from(requireContext()).inflate(R.layout.dialog_editar_perfil, null);
        TextInputLayout campoApelido = dialogo.findViewById(R.id.campoApelido);
        TextInputEditText edtApelido = dialogo.findViewById(R.id.edtApelido);
        TextInputEditText edtFavorito = dialogo.findViewById(R.id.edtFavorito);
        edtApelido.setText(eu == null ? "" : eu.getApelido());
        edtFavorito.setText(eu == null ? "" : eu.getPersonagemFavorito());

        AlertDialog alerta = new MaterialAlertDialogBuilder(requireContext())
                .setTitle(R.string.editar_perfil)
                .setView(dialogo)
                .setNegativeButton(R.string.cancelar, null)
                .setPositiveButton(R.string.salvar, null)
                .create();
        alerta.setOnShowListener(d -> alerta.getButton(AlertDialog.BUTTON_POSITIVE).setOnClickListener(b -> {
            String novoApelido = edtApelido.getText() == null ? "" : edtApelido.getText().toString().trim();
            String favorito = edtFavorito.getText() == null ? "" : edtFavorito.getText().toString().trim();
            try {
                new ValidadorPergunta().validarApelido(novoApelido);
                String antigo = Sessao.getApelido(requireContext());
                Membro atualizado = new Membro(novoApelido, favorito, "avatar_usuario", 0, false);
                membroDao.atualizarPerfil(antigo, atualizado);
                Sessao.setApelido(requireContext(), novoApelido);
                Toast.makeText(requireContext(), R.string.perfil_salvo, Toast.LENGTH_SHORT).show();
                alerta.dismiss();
                carregar();
            } catch (DadosInvalidosException e) {
                campoApelido.setError(e.getMessage());
            } catch (BancoException e) {
                campoApelido.setError(e.getMessage());
            }
        }));
        alerta.show();
    }
}
