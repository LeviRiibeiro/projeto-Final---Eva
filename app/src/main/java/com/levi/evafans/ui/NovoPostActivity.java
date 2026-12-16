package com.levi.evafans.ui;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.levi.evafans.R;
import com.levi.evafans.data.BancoException;
import com.levi.evafans.data.MembroDao;
import com.levi.evafans.data.PostDao;
import com.levi.evafans.model.Membro;
import com.levi.evafans.model.Post;
import com.levi.evafans.util.Sessao;
import com.levi.evafans.validacao.DadosInvalidosException;
import com.levi.evafans.validacao.ValidadorPost;

/**
 * Publicação de um post no feed (RF08).
 */
public class NovoPostActivity extends AppCompatActivity {

    private final ValidadorPost validador = new ValidadorPost();
    private TextInputLayout campoTexto;
    private TextInputEditText edtTexto;
    private Spinner spnCategoria;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_novo_post);
        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        toolbar.setNavigationOnClickListener(v -> finish());

        campoTexto = findViewById(R.id.campoTexto);
        edtTexto = findViewById(R.id.edtTexto);
        spnCategoria = findViewById(R.id.spnCategoriaPost);
        spnCategoria.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, ValidadorPost.CATEGORIAS));

        findViewById(R.id.btnPublicar).setOnClickListener(v -> publicar());
    }

    private void publicar() {
        campoTexto.setError(null);
        String texto = edtTexto.getText() == null ? "" : edtTexto.getText().toString().trim();
        try {
            validador.validarTexto(texto);
            String apelido = Sessao.getApelido(this);
            Membro eu = new MembroDao(this).buscarPorApelido(apelido);
            Post post = new Post(apelido, eu == null ? "" : eu.getPersonagemFavorito(), texto);
            post.setCategoria((String) spnCategoria.getSelectedItem());
            new PostDao(this).inserir(post);
            Toast.makeText(this, R.string.post_publicado, Toast.LENGTH_SHORT).show();
            finish();
        } catch (DadosInvalidosException e) {
            campoTexto.setError(e.getMessage());
        } catch (BancoException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
