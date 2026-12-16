package com.levi.evafans.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.chip.Chip;
import com.google.android.material.chip.ChipGroup;
import com.levi.evafans.R;
import com.levi.evafans.data.BancoException;
import com.levi.evafans.data.MembroDao;
import com.levi.evafans.data.PostDao;
import com.levi.evafans.model.Membro;
import com.levi.evafans.model.Post;
import com.levi.evafans.simulacao.SimuladorComunidade;
import com.levi.evafans.validacao.ValidadorPost;

import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 * Aba Início: feed da comunidade (RF08), com filtro por categoria, curtidas e
 * posts novos de membros simulados chegando enquanto a tela está aberta.
 */
public class FeedFragment extends Fragment implements PostAdapter.Listener {

    private static final String ESTADO_FILTRO = "filtro";
    private static final long INTERVALO_MIN = 35_000L;
    private static final long INTERVALO_EXTRA = 35_000L;

    /** Curtidas do usuário nesta execução do app (o total fica salvo no banco). */
    private static final Set<Long> curtidos = new HashSet<>();

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Random aleatorio = new Random();
    private PostDao postDao;
    private MembroDao membroDao;
    private PostAdapter adapter;
    private RecyclerView lista;
    private MaterialButton btnNovos;
    private TextView txtOnline;
    private String filtro;
    private int novosNaoVistos;

    private final Runnable chegadaDePost = new Runnable() {
        @Override
        public void run() {
            if (SimuladorComunidade.publicarAgora(requireContext()) != null) {
                novosNaoVistos++;
                carregar(false);
                mostrarAvisoNovos();
            }
            agendarProximo();
        }
    };

    public FeedFragment() {
        super(R.layout.fragment_feed);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        postDao = new PostDao(requireContext());
        membroDao = new MembroDao(requireContext());
        txtOnline = view.findViewById(R.id.txtOnline);
        btnNovos = view.findViewById(R.id.btnNovosPosts);
        if (savedInstanceState != null) {
            filtro = savedInstanceState.getString(ESTADO_FILTRO);
        }

        lista = view.findViewById(R.id.listaPosts);
        lista.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new PostAdapter(curtidos, this);
        lista.setAdapter(adapter);

        ChipGroup grupo = view.findViewById(R.id.grupoFiltros);
        grupo.addView(criarChip(getString(R.string.todas), null));
        for (String categoria : ValidadorPost.CATEGORIAS) {
            grupo.addView(criarChip(categoria, categoria));
        }

        btnNovos.setOnClickListener(v -> {
            lista.smoothScrollToPosition(0);
            novosNaoVistos = 0;
            btnNovos.setVisibility(View.GONE);
        });
        view.findViewById(R.id.fabNovoPost).setOnClickListener(v ->
                startActivity(new Intent(requireContext(), NovoPostActivity.class)));
    }

    @Override
    public void onResume() {
        super.onResume();
        int novos = SimuladorComunidade.atualizar(requireContext());
        carregar(true);
        if (novos > 0) {
            novosNaoVistos = novos;
            mostrarAvisoNovos();
        }
        agendarProximo();
    }

    @Override
    public void onPause() {
        super.onPause();
        handler.removeCallbacks(chegadaDePost);
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(ESTADO_FILTRO, filtro);
    }

    private void agendarProximo() {
        handler.removeCallbacks(chegadaDePost);
        handler.postDelayed(chegadaDePost, INTERVALO_MIN + (long) (aleatorio.nextDouble() * INTERVALO_EXTRA));
    }

    private Chip criarChip(String texto, String categoria) {
        Chip chip = new Chip(requireContext());
        chip.setText(texto);
        chip.setCheckable(true);
        chip.setChecked(categoria == null ? filtro == null : categoria.equals(filtro));
        chip.setOnCheckedChangeListener((b, marcado) -> {
            if (marcado) {
                filtro = categoria;
                carregar(true);
            }
        });
        return chip;
    }

    private void carregar(boolean irParaTopo) {
        try {
            List<Post> posts = postDao.listarFeed(filtro);
            List<Membro> membros = membroDao.ranking();
            adapter.atualizar(posts, membros);
            txtOnline.setText(getString(R.string.membros_online, membros.size() + 1200, 12 + aleatorio.nextInt(30)));
            if (irParaTopo) {
                lista.scrollToPosition(0);
            }
        } catch (BancoException e) {
            Toast.makeText(requireContext(), e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }

    private void mostrarAvisoNovos() {
        btnNovos.setText(getString(R.string.novos_posts, novosNaoVistos));
        btnNovos.setVisibility(View.VISIBLE);
    }

    @Override
    public void aoCurtir(Post post) {
        try {
            postDao.curtir(post.getId(), 1);
            curtidos.add(post.getId());
            post.setCurtidas(post.getCurtidas() + 1);
            adapter.notifyDataSetChanged();
        } catch (BancoException e) {
            Toast.makeText(requireContext(), e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }
}
