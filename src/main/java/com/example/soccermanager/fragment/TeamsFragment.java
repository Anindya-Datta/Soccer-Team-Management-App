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
import com.example.soccermanager.adapter.TeamAdapter;
import com.example.soccermanager.viewmodel.SoccerViewModel;

public class TeamsFragment extends Fragment {

    private SoccerViewModel viewModel;
    private TeamAdapter adapter;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_teams, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        viewModel = new ViewModelProvider(requireActivity()).get(SoccerViewModel.class);

        RecyclerView recyclerView = view.findViewById(R.id.rv_teams);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        // Observe LiveData — lambda #5 as Observer callback
        viewModel.getTeams().observe(getViewLifecycleOwner(), teamList -> {
            if (adapter == null) {
                adapter = new TeamAdapter(teamList);
                recyclerView.setAdapter(adapter);
            } else {
                adapter.updateData(teamList);
            }
        });

        // Sort buttons — lambda #6 as click listener
        view.<Button>findViewById(R.id.btn_sort_name).setOnClickListener(
                v -> viewModel.sortTeams("name"));
        view.<Button>findViewById(R.id.btn_sort_league).setOnClickListener(
                v -> viewModel.sortTeams("league"));
        view.<Button>findViewById(R.id.btn_sort_country).setOnClickListener(
                v -> viewModel.sortTeams("country"));
    }
}