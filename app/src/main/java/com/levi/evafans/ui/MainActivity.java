package com.levi.evafans.ui;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.tabs.TabLayout;
import com.levi.evafans.R;

/**
 * Tela principal do EvaFans, com as abas Feed e Quiz.
 */
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TabLayout tabs = findViewById(R.id.tabs);
        TextView txtConteudo = findViewById(R.id.txtConteudo);

        tabs.addTab(tabs.newTab().setText(R.string.aba_feed));
        tabs.addTab(tabs.newTab().setText(R.string.aba_quiz));

        tabs.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                txtConteudo.setText(getString(R.string.em_construcao) + " (" + tab.getText() + ")");
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) { }

            @Override
            public void onTabReselected(TabLayout.Tab tab) { }
        });
    }
}
