package com.example.soccermanager.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.soccermanager.R;
import com.example.soccermanager.model.Team;
import java.util.List;

public class TeamAdapter extends RecyclerView.Adapter<TeamAdapter.ViewHolder> {

    private List<Team> teams;

    public TeamAdapter(List<Team> teams) { this.teams = teams; }

    public void updateData(List<Team> newTeams) {
        this.teams = newTeams;
        notifyDataSetChanged();
    }

    @NonNull @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_team, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        Team t = teams.get(pos);
        h.name.setText(t.getName());
        h.country.setText(t.getCountry());
        h.league.setText(t.getLeague());
    }

    @Override public int getItemCount() { return teams.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView name, country, league;
        ViewHolder(View v) {
            super(v);
            name    = v.findViewById(R.id.tv_team_name);
            country = v.findViewById(R.id.tv_team_country);
            league  = v.findViewById(R.id.tv_team_league);
        }
    }
}