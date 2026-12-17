package com.levi.evafans.ui;

import android.animation.ValueAnimator;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;

import com.levi.evafans.R;
import com.levi.evafans.quiz.CalculadoraNivel;
import com.levi.evafans.simulacao.ConteudoSimulado;

/**
 * Texto e efeito arco-íris animado da função ou patente de um membro.
 */
public final class Patentes {

    private static final int[] CORES = {
            0xFFFF5252, 0xFFFF9800, 0xFFFFEB3B, 0xFF7CFC00, 0xFF40C4FF, 0xFF7C4DFF, 0xFFE040FB, 0xFFFF5252
    };
    private static final long DURACAO_MS = 2000;

    private Patentes() { }

    /**
     * Função do membro, se ele tiver uma; senão, a patente do seu nível.
     *
     * @param apelido apelido do membro
     * @param xp      XP do membro
     * @return texto a exibir
     */
    public static String texto(String apelido, int xp) {
        String funcao = ConteudoSimulado.funcao(apelido);
        return funcao != null ? funcao : CalculadoraNivel.titulo(CalculadoraNivel.nivel(xp));
    }

    /**
     * Escreve o texto com um arco-íris que fica passando pelas letras, como uma fila de cores.
     *
     * @param view  TextView que recebe o texto
     * @param texto texto da função ou patente
     */
    public static void aplicarArcoIris(TextView view, String texto) {
        view.setText(texto);
        Object anterior = view.getTag(R.id.tag_animacao_arcoiris);
        if (anterior instanceof ValueAnimator) {
            ((ValueAnimator) anterior).cancel();
        }
        float largura = Math.max(1f, view.getPaint().measureText(texto));
        LinearGradient degrade = new LinearGradient(0, 0, largura, 0, CORES, null, Shader.TileMode.REPEAT);
        Matrix matriz = new Matrix();
        view.getPaint().setShader(degrade);

        ValueAnimator animacao = ValueAnimator.ofFloat(0f, largura);
        animacao.setDuration(DURACAO_MS);
        animacao.setRepeatCount(ValueAnimator.INFINITE);
        animacao.setInterpolator(new LinearInterpolator());
        animacao.addUpdateListener(a -> {
            matriz.setTranslate((float) a.getAnimatedValue(), 0);
            degrade.setLocalMatrix(matriz);
            view.invalidate();
        });
        view.setTag(R.id.tag_animacao_arcoiris, animacao);
        if (view.getTag(R.id.tag_ouvinte_arcoiris) == null) {
            view.setTag(R.id.tag_ouvinte_arcoiris, Boolean.TRUE);
            view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() {
                @Override
                public void onViewAttachedToWindow(View v) {
                    Object a = v.getTag(R.id.tag_animacao_arcoiris);
                    if (a instanceof ValueAnimator && !((ValueAnimator) a).isStarted()) {
                        ((ValueAnimator) a).start();
                    }
                }

                @Override
                public void onViewDetachedFromWindow(View v) {
                    Object a = v.getTag(R.id.tag_animacao_arcoiris);
                    if (a instanceof ValueAnimator) {
                        ((ValueAnimator) a).cancel();
                    }
                }
            });
        }
        animacao.start();
    }
}
