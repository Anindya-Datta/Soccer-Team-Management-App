package com.example.soccermanager.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.soccermanager.R;
import com.example.soccermanager.model.Player;
import java.util.List;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.ViewHolder> {

    private List<Player> players;

    public PlayerAdapter(List<Player> players) { this.players = players; }

    public void updateData(List<Player> newPlayers) {
        this.players = newPlayers;
        notifyDataSetChanged();
    }

    @NonNull @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_player, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        Player p = players.get(pos);
        h.name.setText(p.getName());
        h.position.setText(p.getPosition());
        h.team.setText(p.getTeam());
    }

    @Override public int getItemCount() { return players.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, position, team;
        ViewHolder(View v) {
            super(v);
            name     = v.findViewById(R.id.tv_player_name);
            position = v.findViewById(R.id.tv_player_position);
            team     = v.findViewById(R.id.tv_player_team);
        }
    }
}