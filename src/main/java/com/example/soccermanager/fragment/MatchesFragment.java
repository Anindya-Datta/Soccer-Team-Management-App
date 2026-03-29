package com.example.soccermanager.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.soccermanager.R;
import com.example.soccermanager.adapter.MatchAdapter;
import com.example.soccermanager.viewmodel.SoccerViewModel;

public class MatchesFragment extends Fragment {

    private SoccerViewModel viewModel;
    private MatchAdapter adapter;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_matches, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(SoccerViewModel.class);

        RecyclerView recyclerView = view.findViewById(R.id.rv_matches);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        viewModel.getMatches().observe(getViewLifecycleOwner(), matchList -> {
            if (adapter == null) {
                adapter = new MatchAdapter(matchList);
                recyclerView.setAdapter(adapter);
            } else {
                adapter.updateData(matchList);
            }
        });

        view.<Button>findViewById(R.id.btn_sort_home).setOnClickListener(
                v -> viewModel.sortMatches("homeTeam"));
        view.<Button>findViewById(R.id.btn_sort_away).setOnClickListener(
                v -> viewModel.sortMatches("awayTeam"));
        view.<Button>findViewById(R.id.btn_sort_score).setOnClickListener(
                v -> viewModel.sortMatches("score"));
    }
}