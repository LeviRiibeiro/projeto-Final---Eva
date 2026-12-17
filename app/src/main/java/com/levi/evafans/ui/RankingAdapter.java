package com.levi.evafans.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.levi.evafans.R;
import com.levi.evafans.model.Membro;
import com.levi.evafans.quiz.CalculadoraNivel;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter do ranking de membros por XP.
 */
public class RankingAdapter extends RecyclerView.Adapter<RankingAdapter.ViewHolder> {

    private final List<Membro> membros = new ArrayList<>();
    private String apelidoUsuario;

    /** Troca a lista e marca o usuário do aparelho. */
    public void atualizar(List<Membro> novos, String apelidoUsuario) {
        membros.clear();
        membros.addAll(novos);
        this.apelidoUsuario = apelidoUsuario;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ranking, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        Membro m = membros.get(position);
        boolean souEu = m.getApelido().equals(apelidoUsuario);
        h.txtPosicao.setText(String.valueOf(position + 1));
        Avatares.aplicar(h.avatar, m.getApelido(), m);
        String apelido = souEu
                ? m.getApelido() + " (" + h.itemView.getContext().getString(R.string.voce) + ")"
                : m.getApelido();
        h.txtApelido.setText(apelido);
        h.txtApelido.setTextColor(h.itemView.getContext().getColor(souEu ? R.color.eva_verde : R.color.texto));
        int nivel = CalculadoraNivel.nivel(m.getXp());
        h.txtTitulo.setText(h.itemView.getContext().getString(R.string.nivel_titulo, nivel,
                Patentes.texto(m.getApelido(), m.getXp())));
        h.txtXp.setText(h.itemView.getContext().getString(R.string.xp_valor, m.getXp()));
        h.linha.setBackgroundResource(souEu ? R.drawable.bg_cartao_destaque : R.drawable.bg_cartao);
    }

    @Override
    public int getItemCount() {
        return membros.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final View linha, avatar;
        final TextView txtPosicao, txtApelido, txtTitulo, txtXp;

        ViewHolder(View v) {
            super(v);
            linha = v.findViewById(R.id.linhaRanking);
            avatar = v.findViewById(R.id.avatar);
            txtPosicao = v.findViewById(R.id.txtPosicao);
            txtApelido = v.findViewById(R.id.txtApelido);
            txtTitulo = v.findViewById(R.id.txtTitulo);
            txtXp = v.findViewById(R.id.txtXp);
        }
    }
}
