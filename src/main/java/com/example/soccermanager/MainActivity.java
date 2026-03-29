package com.example.soccermanager;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager2.widget.ViewPager2;

import com.example.soccermanager.viewmodel.SoccerViewModel;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private SoccerViewModel viewModel;
    private int currentTab = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewModel = new ViewModelProvider(this).get(SoccerViewModel.class);

        // Set up ViewPager2 + TabLayout
        ViewPager2 viewPager = findViewById(R.id.view_pager);
        viewPager.setAdapter(new SoccerPagerAdapter(this));

        TabLayout tabLayout = findViewById(R.id.tab_layout);
        new TabLayoutMediator(tabLayout, viewPager, (tab, pos) -> {
            switch (pos) {
                case 0: tab.setText("Teams");   break;
                case 1: tab.setText("Players"); break;
                case 2: tab.setText("Matches"); break;
            }
        }).attach();

        // Track which tab is selected so search targets the right data
        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override public void onTabSelected(TabLayout.Tab tab) {
                currentTab = tab.getPosition();
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        // Search bar — uses lambda (TextWatcher) that delegates to ViewModel
        // Lambda usage #7: TextWatcher anonymous class with lambda-like afterTextChanged
        EditText searchBar = findViewById(R.id.et_search);
        searchBar.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int st, int c, int a) {}
            @Override public void onTextChanged(CharSequence s, int st, int b, int c) {}

            @Override
            public void afterTextChanged(Editable s) {
                String query = s.toString();
                // Route search to the currently visible tab
                switch (currentTab) {
                    case 0: viewModel.searchTeams(query);   break;
                    case 1: viewModel.searchPlayers(query); break;
                    case 2: viewModel.searchMatches(query); break;
                }
            }
        });
    }
}