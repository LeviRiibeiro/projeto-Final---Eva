package com.levi.evafans.ui;

import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.widget.TextView;

import com.levi.evafans.quiz.CalculadoraNivel;
import com.levi.evafans.simulacao.ConteudoSimulado;

/**
 * Texto e efeito arco-íris da função ou patente de um membro.
 */
public final class Patentes {

    private static final int[] CORES = {
            0xFFFF5252, 0xFFFF9800, 0xFFFFEB3B, 0xFF7CFC00, 0xFF40C4FF, 0xFF7C4DFF, 0xFFE040FB
    };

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
     * Escreve o texto com um degradê de arco-íris.
     *
     * @param view  TextView que recebe o texto
     * @param texto texto da função ou patente
     */
    public static void aplicarArcoIris(TextView view, String texto) {
        view.setText(texto);
        float largura = view.getPaint().measureText(texto);
        view.getPaint().setShader(new LinearGradient(0, 0, Math.max(1f, largura), 0,
                CORES, null, Shader.TileMode.CLAMP));
        view.invalidate();
    }
}
