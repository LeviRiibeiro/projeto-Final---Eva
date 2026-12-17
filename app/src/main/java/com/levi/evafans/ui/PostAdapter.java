package com.levi.evafans.ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ImageSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.levi.evafans.R;
import com.levi.evafans.model.Membro;
import com.levi.evafans.model.Post;
import com.levi.evafans.quiz.CalculadoraNivel;
import com.levi.evafans.simulacao.Enoquiano;
import com.levi.evafans.util.TempoRelativo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Adapter do feed da comunidade (RF08).
 */
public class PostAdapter extends RecyclerView.Adapter<PostAdapter.ViewHolder> {

    /** Ação ao curtir um post. */
    public interface Listener {
        void aoCurtir(Post post);
    }

    private final List<Post> posts = new ArrayList<>();
    private final Map<String, Membro> membros = new HashMap<>();
    private final Set<Long> curtidos;
    private final Set<Long> traduzidos = new HashSet<>();
    private final Listener listener;

    /**
     * @param curtidos ids dos posts que o usuário já curtiu nesta sessão
     * @param listener ação de curtir
     */
    public PostAdapter(Set<Long> curtidos, Listener listener) {
        this.curtidos = curtidos == null ? new HashSet<>() : curtidos;
        this.listener = listener;
    }

    /** Troca os posts e os membros usados para mostrar avatar e nível. */
    public void atualizar(List<Post> novos, List<Membro> todosMembros) {
        posts.clear();
        posts.addAll(novos);
        membros.clear();
        for (Membro m : todosMembros) {
            membros.put(m.getApelido(), m);
        }
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_post, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        Post p = posts.get(position);
        Membro autor = membros.get(p.getAutor());
        Avatares.aplicar(h.avatar, p.getAutor(), autor);
        h.txtAutor.setText(p.getAutor());
        int nivel = CalculadoraNivel.nivel(autor == null ? 0 : autor.getXp());
        h.txtNivel.setText(h.itemView.getContext().getString(R.string.nivel_curto, nivel));
        h.txtTempo.setText(h.itemView.getContext().getString(R.string.tempo_categoria,
                TempoRelativo.formatar(p.getCriadoEm(), System.currentTimeMillis()), p.getCategoria()));
        Patentes.aplicarArcoIris(h.txtPatente, Patentes.texto(p.getAutor(), autor == null ? 0 : autor.getXp()));
        if (Enoquiano.ehEnoquiano(p.getTexto())) {
            mostrarEnoquiano(h, p);
        } else {
            h.txtTexto.setText(p.getTexto());
            h.txtTexto.setOnClickListener(null);
            h.txtTexto.setClickable(false);
        }
        h.txtDestaque.setVisibility(p.isDestaque() ? View.VISIBLE : View.GONE);
        h.cartao.setBackgroundResource(p.isDestaque() ? R.drawable.bg_cartao_destaque : R.drawable.bg_cartao);

        if (p.temImagem()) {
            h.imgPost.setVisibility(View.VISIBLE);
            h.imgPost.setImageResource(Avatares.idDrawable(h.itemView.getContext(), p.getImagem(), 0));
        } else {
            h.imgPost.setVisibility(View.GONE);
            h.imgPost.setImageDrawable(null);
        }

        boolean curtido = curtidos.contains(p.getId());
        int cor = h.itemView.getContext().getColor(curtido ? R.color.erro : R.color.texto_secundario);
        h.icCurtir.setImageTintList(ColorStateList.valueOf(cor));
        h.txtCurtidas.setText(String.valueOf(p.getCurtidas()));
        h.btnCurtir.setOnClickListener(v -> {
            if (!curtidos.contains(p.getId())) {
                listener.aoCurtir(p);
            }
        });
    }

    /** Mostra a mensagem de um Anjo em letras enoquianas; um toque mostra a tradução. */
    private void mostrarEnoquiano(ViewHolder h, Post p) {
        Context ctx = h.itemView.getContext();
        String mensagem = Enoquiano.mensagem(p.getTexto());
        if (traduzidos.contains(p.getId())) {
            h.txtTexto.setText(ctx.getString(R.string.traducao, mensagem));
        } else {
            SpannableStringBuilder sb = new SpannableStringBuilder();
            int altura = (int) (h.txtTexto.getTextSize() * 1.5f);
            for (char c : mensagem.toCharArray()) {
                String nome = Enoquiano.drawableDaLetra(c);
                if (nome == null) {
                    sb.append(c == ' ' ? "   " : "");
                    continue;
                }
                Drawable d = ctx.getDrawable(Avatares.idDrawable(ctx, nome, R.drawable.eno_a));
                int largura = d.getIntrinsicHeight() == 0 ? altura
                        : altura * d.getIntrinsicWidth() / d.getIntrinsicHeight();
                d.setBounds(0, 0, largura, altura);
                int inicio = sb.length();
                sb.append("\u00A0");
                sb.setSpan(new ImageSpan(d, ImageSpan.ALIGN_BOTTOM), inicio, sb.length(),
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
                sb.append(" ");
            }
            sb.append("\n").append(ctx.getString(R.string.toque_traduzir));
            h.txtTexto.setText(sb);
        }
        h.txtTexto.setOnClickListener(v -> {
            if (!traduzidos.add(p.getId())) {
                traduzidos.remove(p.getId());
            }
            notifyItemChanged(h.getBindingAdapterPosition());
        });
    }

    @Override
    public int getItemCount() {
        return posts.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final View cartao, avatar, btnCurtir;
        final TextView txtDestaque, txtAutor, txtNivel, txtTempo, txtTexto, txtCurtidas, txtPatente;
        final ImageView imgPost, icCurtir;

        ViewHolder(View v) {
            super(v);
            cartao = v.findViewById(R.id.cartaoPost);
            avatar = v.findViewById(R.id.avatar);
            btnCurtir = v.findViewById(R.id.btnCurtir);
            txtDestaque = v.findViewById(R.id.txtDestaque);
            txtAutor = v.findViewById(R.id.txtAutor);
            txtNivel = v.findViewById(R.id.txtNivel);
            txtTempo = v.findViewById(R.id.txtTempo);
            txtTexto = v.findViewById(R.id.txtTexto);
            txtCurtidas = v.findViewById(R.id.txtCurtidas);
            txtPatente = v.findViewById(R.id.txtPatente);
            imgPost = v.findViewById(R.id.imgPost);
            icCurtir = v.findViewById(R.id.icCurtir);
        }
    }
}
