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
import com.example.soccermanager.adapter.PlayerAdapter;
import com.example.soccermanager.viewmodel.SoccerViewModel;

public class PlayersFragment extends Fragment {

    private SoccerViewModel viewModel;
    private PlayerAdapter adapter;

    @Nullable @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_players, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(SoccerViewModel.class);

        RecyclerView recyclerView = view.findViewById(R.id.rv_players);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        viewModel.getPlayers().observe(getViewLifecycleOwner(), playerList -> {
            if (adapter == null) {
                adapter = new PlayerAdapter(playerList);
                recyclerView.setAdapter(adapter);
            } else {
                adapter.updateData(playerList);
            }
        });

        view.<Button>findViewById(R.id.btn_sort_name).setOnClickListener(
                v -> viewModel.sortPlayers("name"));
        view.<Button>findViewById(R.id.btn_sort_position).setOnClickListener(
                v -> viewModel.sortPlayers("position"));
        view.<Button>findViewById(R.id.btn_sort_team).setOnClickListener(
                v -> viewModel.sortPlayers("team"));
    }
}