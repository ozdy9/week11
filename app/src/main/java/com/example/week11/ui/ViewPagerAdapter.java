package com.example.week11.ui;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;


public class ViewPagerAdapter extends FragmentStateAdapter {

    private final TeamsFragment teamsFragment;
    private final PlayersFragment playersFragment;
    private final MatchesFragment matchesFragment;

    public ViewPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        teamsFragment = new TeamsFragment();
        playersFragment = new PlayersFragment();
        matchesFragment = new MatchesFragment();
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0:
                return teamsFragment;
            case 1:
                return playersFragment;
            case 2:
                return matchesFragment;
            default:
                return teamsFragment;
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }

    public TeamsFragment getTeamsFragment() {
        return teamsFragment;
    }

    public PlayersFragment getPlayersFragment() {
        return playersFragment;
    }

    public MatchesFragment getMatchesFragment() {
        return matchesFragment;
    }
}