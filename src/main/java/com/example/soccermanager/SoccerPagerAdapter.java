package com.example.soccermanager;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.soccermanager.fragment.MatchesFragment;
import com.example.soccermanager.fragment.PlayersFragment;
import com.example.soccermanager.fragment.TeamsFragment;

public class SoccerPagerAdapter extends FragmentStateAdapter {

    public SoccerPagerAdapter(@NonNull FragmentActivity fa) { super(fa); }

    @NonNull @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 1:  return new PlayersFragment();
            case 2:  return new MatchesFragment();
            default: return new TeamsFragment();
        }
    }

    @Override public int getItemCount() { return 3; }
}