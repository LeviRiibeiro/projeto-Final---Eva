package com.levi.evafans.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.levi.evafans.R;
import com.levi.evafans.data.BancoException;
import com.levi.evafans.data.MembroDao;
import com.levi.evafans.util.Sessao;

/**
 * Aba Ranking: membros da comunidade ordenados por XP do quiz (RF07).
 */
public class RankingFragment extends Fragment {

    private RankingAdapter adapter;

    public RankingFragment() {
        super(R.layout.fragment_ranking);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView lista = view.findViewById(R.id.listaRanking);
        lista.setLayoutManager(new LinearLayoutManager(requireContext()));
        adapter = new RankingAdapter();
        lista.setAdapter(adapter);
    }

    @Override
    public void onResume() {
        super.onResume();
        try {
            adapter.atualizar(new MembroDao(requireContext()).ranking(), Sessao.getApelido(requireContext()));
        } catch (BancoException e) {
            Toast.makeText(requireContext(), e.getMessage(), Toast.LENGTH_LONG).show();
        }
    }
}
