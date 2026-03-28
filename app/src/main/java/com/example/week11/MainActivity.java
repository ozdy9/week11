package com.example.week11;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.example.week11.model.Match;
import com.example.week11.model.Player;
import com.example.week11.model.Team;
import com.example.week11.ui.ViewPagerAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;


public class MainActivity extends AppCompatActivity {

    private TabLayout tabLayout;
    private ViewPager2 viewPager;
    private EditText etSearch;
    private Button btnSort;
    private ViewPagerAdapter viewPagerAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupViewPager();
        setupTabs();
        setupSearch();
        setupSorting();
    }


    private void initViews() {
        tabLayout = findViewById(R.id.tab_layout);
        viewPager = findViewById(R.id.view_pager);
        etSearch = findViewById(R.id.et_search);
        btnSort = findViewById(R.id.btn_sort);
    }

    private void setupViewPager() {
        viewPagerAdapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(viewPagerAdapter);
    }


    private void setupTabs() {
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0:
                    tab.setText("Teams");
                    break;
                case 1:
                    tab.setText("Players");
                    break;
                case 2:
                    tab.setText("Matches");
                    break;
            }
        }).attach();
    }


    private void setupSearch() {
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString();
                int currentTab = viewPager.getCurrentItem();

                if (currentTab == 0) {
                    viewPagerAdapter.getTeamsFragment().filterTeams(query);
                } else if (currentTab == 1) {
                    viewPagerAdapter.getPlayersFragment().filterPlayers(query);
                } else if (currentTab == 2) {
                    viewPagerAdapter.getMatchesFragment().filterMatches(query);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }


    private void setupSorting() {
        btnSort.setOnClickListener(v -> {
            int currentTab = viewPager.getCurrentItem();

            if (currentTab == 0) {
                List<Team> sorted = viewPagerAdapter.getTeamsFragment()
                        .teamRepository.getAll()
                        .stream()
                        .sorted(Comparator.comparing(Team::getName))
                        .collect(Collectors.toList());

                viewPagerAdapter.getTeamsFragment().adapter.updateItems(sorted);

            } else if (currentTab == 1) {
                List<Player> sorted = viewPagerAdapter.getPlayersFragment()
                        .playerRepository.getAll()
                        .stream()
                        .sorted(Comparator.comparing(Player::getName))
                        .collect(Collectors.toList());

                viewPagerAdapter.getPlayersFragment().adapter.updateItems(sorted);

            } else if (currentTab == 2) {
                List<Match> sorted = viewPagerAdapter.getMatchesFragment()
                        .matchRepository.getAll()
                        .stream()
                        .sorted(Comparator.comparing(Match::getName))
                        .collect(Collectors.toList());

                viewPagerAdapter.getMatchesFragment().adapter.updateItems(sorted);
            }
        });
    }
}