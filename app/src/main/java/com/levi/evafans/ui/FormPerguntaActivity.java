package com.levi.evafans.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.levi.evafans.R;
import com.levi.evafans.data.BancoException;
import com.levi.evafans.data.PerguntaDao;
import com.levi.evafans.model.Pergunta;
import com.levi.evafans.util.Sessao;
import com.levi.evafans.validacao.DadosInvalidosException;
import com.levi.evafans.validacao.ValidadorPergunta;

import java.util.Arrays;

/**
 * Cadastro (RF01), visualização por id (RF03), edição (RF04) e exclusão (RF05) de uma pergunta.
 * Aberta por Intent explícita a partir da aba Quiz; recebe {@link #EXTRA_ID} quando é edição.
 */
public class FormPerguntaActivity extends AppCompatActivity {

    public static final String EXTRA_ID = "com.levi.evafans.EXTRA_ID_PERGUNTA";

    private final ValidadorPergunta validador = new ValidadorPergunta();
    private PerguntaDao dao;
    private long idEdicao = -1;

    private TextInputLayout campoEnunciado, campoA, campoB, campoC, campoD, campoAutor;
    private TextInputEditText edtEnunciado, edtA, edtB, edtC, edtD, edtAutor;
    private RadioGroup grupoCorreta;
    private TextView txtCorreta;
    private Spinner spnCategoria, spnDificuldade;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_pergunta);
        dao = new PerguntaDao(this);

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        campoEnunciado = findViewById(R.id.campoEnunciado);
        campoA = findViewById(R.id.campoA);
        campoB = findViewById(R.id.campoB);
        campoC = findViewById(R.id.campoC);
        campoD = findViewById(R.id.campoD);
        campoAutor = findViewById(R.id.campoAutor);
        edtEnunciado = findViewById(R.id.edtEnunciado);
        edtA = findViewById(R.id.edtA);
        edtB = findViewById(R.id.edtB);
        edtC = findViewById(R.id.edtC);
        edtD = findViewById(R.id.edtD);
        edtAutor = findViewById(R.id.edtAutor);
        grupoCorreta = findViewById(R.id.grupoCorreta);
        txtCorreta = findViewById(R.id.txtCorreta);
        spnCategoria = findViewById(R.id.spnCategoria);
        spnDificuldade = findViewById(R.id.spnDificuldade);

        ArrayAdapter<String> categorias = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, ValidadorPergunta.CATEGORIAS);
        spnCategoria.setAdapter(categorias);

        idEdicao = getIntent().getLongExtra(EXTRA_ID, -1);
        MaterialButton btnExcluir = findViewById(R.id.btnExcluir);
        if (idEdicao > 0) {
            toolbar.setTitle(R.string.editar_pergunta);
            btnExcluir.setVisibility(android.view.View.VISIBLE);
            btnExcluir.setOnClickListener(v -> confirmarExclusao());
            // Na rotação os campos já são restaurados pelo Android; só carrega do banco na primeira vez.
            if (savedInstanceState == null) {
                carregarPergunta();
            }
        } else {
            toolbar.setTitle(R.string.nova_pergunta);
            if (savedInstanceState == null) {
                edtAutor.setText(Sessao.getApelido(this));
            }
        }

        findViewById(R.id.btnSalvar).setOnClickListener(v -> salvar());
    }

    private void carregarPergunta() {
        try {
            Pergunta p = dao.buscarPorId(idEdicao);
            if (p == null) {
                Toast.makeText(this, R.string.pergunta_nao_encontrada, Toast.LENGTH_LONG).show();
                finish();
                return;
            }
            edtEnunciado.setText(p.getEnunciado());
            edtA.setText(p.getAlternativa(0));
            edtB.setText(p.getAlternativa(1));
            edtC.setText(p.getAlternativa(2));
            edtD.setText(p.getAlternativa(3));
            grupoCorreta.check(idDoRadio(p.getIndiceCorreto()));
            spnCategoria.setSelection(Math.max(0, Arrays.asList(ValidadorPergunta.CATEGORIAS).indexOf(p.getCategoria())));
            spnDificuldade.setSelection(p.getDificuldade() - 1);
            edtAutor.setText(p.getAutor());
        } catch (BancoException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
            finish();
        }
    }

    private Pergunta lerFormulario() {
        Pergunta p = new Pergunta(
                texto(edtEnunciado),
                new String[]{texto(edtA), texto(edtB), texto(edtC), texto(edtD)},
                indiceDoRadio(grupoCorreta.getCheckedRadioButtonId()),
                (String) spnCategoria.getSelectedItem(),
                spnDificuldade.getSelectedItemPosition() + 1,
                texto(edtAutor));
        if (idEdicao > 0) {
            p.setId(idEdicao);
        }
        return p;
    }

    private void salvar() {
        limparErros();
        Pergunta pergunta = lerFormulario();
        try {
            validador.validar(pergunta);
            if (idEdicao > 0) {
                dao.atualizar(pergunta);
                Toast.makeText(this, R.string.pergunta_atualizada, Toast.LENGTH_SHORT).show();
            } else {
                dao.inserir(pergunta);
                Toast.makeText(this, R.string.pergunta_salva, Toast.LENGTH_SHORT).show();
            }
            finish();
        } catch (DadosInvalidosException e) {
            mostrarErro(e);
        } catch (BancoException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void confirmarExclusao() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(R.string.confirmar_exclusao_titulo)
                .setMessage(R.string.confirmar_exclusao_msg)
                .setNegativeButton(R.string.cancelar, null)
                .setPositiveButton(R.string.excluir, (d, w) -> {
                    try {
                        dao.excluir(idEdicao);
                        Toast.makeText(this, R.string.pergunta_excluida, Toast.LENGTH_SHORT).show();
                        finish();
                    } catch (BancoException e) {
                        Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
                    }
                })
                .show();
    }

    private void mostrarErro(DadosInvalidosException e) {
        switch (e.getCampo()) {
            case "enunciado": campoEnunciado.setError(e.getMessage()); break;
            case "alternativaA": campoA.setError(e.getMessage()); break;
            case "alternativaB": campoB.setError(e.getMessage()); break;
            case "alternativaC": campoC.setError(e.getMessage()); break;
            case "alternativaD": campoD.setError(e.getMessage()); break;
            case "apelido": campoAutor.setError(e.getMessage()); break;
            case "correta":
                txtCorreta.setTextColor(getColor(R.color.erro));
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
                break;
            default:
                Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void limparErros() {
        campoEnunciado.setError(null);
        campoA.setError(null);
        campoB.setError(null);
        campoC.setError(null);
        campoD.setError(null);
        campoAutor.setError(null);
        txtCorreta.setTextColor(getColor(R.color.texto_secundario));
    }

    private String texto(TextInputEditText campo) {
        return campo.getText() == null ? "" : campo.getText().toString().trim();
    }

    private int indiceDoRadio(int idRadio) {
        if (idRadio == R.id.radioA) return 0;
        if (idRadio == R.id.radioB) return 1;
        if (idRadio == R.id.radioC) return 2;
        if (idRadio == R.id.radioD) return 3;
        return -1;
    }

    private int idDoRadio(int indice) {
        switch (indice) {
            case 0: return R.id.radioA;
            case 1: return R.id.radioB;
            case 2: return R.id.radioC;
            default: return R.id.radioD;
        }
    }
}
