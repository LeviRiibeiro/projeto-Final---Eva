package com.levi.evafans.ui;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import com.levi.evafans.R;
import com.levi.evafans.model.Membro;

import java.util.Locale;

/**
 * Monta os avatares (desenho geométrico + inicial do apelido).
 */
public final class Avatares {

    private Avatares() { }

    /**
     * Preenche um avatar já inflado com {@code view_avatar}.
     *
     * @param container FrameLayout que contém o avatar
     * @param apelido   apelido do membro
     * @param membro    dados do membro, ou null se não for encontrado
     */
    public static void aplicar(View container, String apelido, Membro membro) {
        ImageView img = container.findViewById(R.id.imgAvatar);
        TextView inicial = container.findViewById(R.id.txtInicial);
        String nomeAvatar = membro == null || membro.getAvatar() == null ? "avatar_usuario" : membro.getAvatar();
        img.setImageResource(idDrawable(container.getContext(), nomeAvatar, R.drawable.avatar_usuario));
        inicial.setText(apelido == null || apelido.isEmpty() ? "?" : apelido.substring(0, 1).toUpperCase(Locale.ROOT));
        ViewGroup.LayoutParams lp = container.getLayoutParams();
        if (lp != null && lp.height > 0) {
            inicial.setTextSize(TypedValue.COMPLEX_UNIT_PX, lp.height * 0.42f);
        }
    }

    /**
     * Procura um drawable pelo nome salvo no banco.
     *
     * @param context contexto
     * @param nome    nome do drawable (sem extensão)
     * @param padrao  drawable usado se o nome não existir
     * @return id do drawable
     */
    public static int idDrawable(Context context, String nome, int padrao) {
        if (nome == null) {
            return padrao;
        }
        int id = context.getResources().getIdentifier(nome, "drawable", context.getPackageName());
        return id == 0 ? padrao : id;
    }
}
