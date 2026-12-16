package com.levi.evafans.ui;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.levi.evafans.R;
import com.levi.evafans.dados_iniciais.CargaInicial;

/**
 * Tela principal: barra de navegação inferior com Início, Quiz, Ranking e Perfil.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        CargaInicial.executar(this);

        BottomNavigationView navegacao = findViewById(R.id.navegacao);
        navegacao.setOnItemSelectedListener(item -> {
            mostrar(criarFragmento(item.getItemId()));
            return true;
        });

        // Na rotação, o FragmentManager recria a aba que estava aberta.
        if (savedInstanceState == null) {
            navegacao.setSelectedItemId(R.id.nav_inicio);
        }
    }

    private Fragment criarFragmento(int idItem) {
        if (idItem == R.id.nav_quiz) {
            return new QuizFragment();
        }
        if (idItem == R.id.nav_ranking) {
            return new RankingFragment();
        }
        if (idItem == R.id.nav_perfil) {
            return new PerfilFragment();
        }
        return new FeedFragment();
    }

    private void mostrar(Fragment fragmento) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.conteudo, fragmento)
                .commit();
    }
}
