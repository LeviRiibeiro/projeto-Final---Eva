package com.levi.evafans.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.levi.evafans.R;
import com.levi.evafans.model.Pergunta;

import java.util.ArrayList;
import java.util.List;

/**
 * Adapter da lista de perguntas da aba Quiz (RF02).
 */
public class PerguntaAdapter extends RecyclerView.Adapter<PerguntaAdapter.ViewHolder> {

    /** Ações de toque em uma pergunta da lista. */
    public interface Listener {
        /** Toque simples: abre a pergunta para ver e editar. */
        void aoAbrir(Pergunta pergunta);

        /** Toque longo: pede para excluir. */
        void aoExcluir(Pergunta pergunta);
    }

    private final List<Pergunta> perguntas = new ArrayList<>();
    private final Listener listener;

    public PerguntaAdapter(Listener listener) {
        this.listener = listener;
    }

    /** Troca a lista exibida. */
    public void atualizar(List<Pergunta> novas) {
        perguntas.clear();
        perguntas.addAll(novas);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_pergunta, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        Pergunta p = perguntas.get(position);
        h.txtEnunciado.setText(p.getEnunciado());
        String detalhes = p.getCategoria() + " · "
                + Estilo.nomeDificuldade(h.itemView.getContext(), p.getDificuldade()) + " · "
                + h.itemView.getContext().getString(R.string.por_autor, p.getAutor());
        h.txtDetalhes.setText(detalhes);
        h.faixa.setBackgroundColor(Estilo.corDaCategoria(p.getCategoria()));
        h.itemView.setOnClickListener(v -> listener.aoAbrir(p));
        h.itemView.setOnLongClickListener(v -> {
            listener.aoExcluir(p);
            return true;
        });
    }

    @Override
    public int getItemCount() {
        return perguntas.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView txtEnunciado;
        final TextView txtDetalhes;
        final View faixa;

        ViewHolder(View v) {
            super(v);
            txtEnunciado = v.findViewById(R.id.txtEnunciado);
            txtDetalhes = v.findViewById(R.id.txtDetalhes);
            faixa = v.findViewById(R.id.faixaCategoria);
        }
    }
}
