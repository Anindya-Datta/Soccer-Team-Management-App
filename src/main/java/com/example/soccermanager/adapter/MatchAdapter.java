package com.example.soccermanager.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.soccermanager.R;
import com.example.soccermanager.model.Match;
import java.util.List;

public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.ViewHolder> {

    private List<Match> matches;

    public MatchAdapter(List<Match> matches) { this.matches = matches; }

    public void updateData(List<Match> newMatches) {
        this.matches = newMatches;
        notifyDataSetChanged();
    }

    @NonNull @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_match, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int pos) {
        Match m = matches.get(pos);
        h.homeTeam.setText(m.getHomeTeam());
        h.awayTeam.setText(m.getAwayTeam());
        h.score.setText(m.getScore());
    }

    @Override public int getItemCount() { return matches.size(); }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView homeTeam, awayTeam, score;
        ViewHolder(View v) {
            super(v);
            homeTeam = v.findViewById(R.id.tv_home_team);
            awayTeam = v.findViewById(R.id.tv_away_team);
            score    = v.findViewById(R.id.tv_score);
        }
    }
}