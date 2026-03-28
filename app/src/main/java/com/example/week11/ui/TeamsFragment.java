package com.example.week11.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.week11.R;
import com.example.week11.adapter.TeamAdapter;
import com.example.week11.data.DataProvider;
import com.example.week11.iterator.TeamIterator;
import com.example.week11.model.Team;
import com.example.week11.repository.TeamRepository;

import java.util.ArrayList;
import java.util.List;

public class TeamsFragment extends Fragment {

    private RecyclerView recyclerTeams;
    public TeamAdapter adapter;
    public TeamRepository teamRepository;

    public TeamsFragment() {
        // Required empty public constructor
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_teams, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        initViews(view);
        setupRepository();
        setupRecyclerView();
        demonstrateCustomIterator();
    }


    private void initViews(View view) {
        recyclerTeams = view.findViewById(R.id.recycler_teams);
    }

    private void setupRepository() {
        teamRepository = new TeamRepository();
        DataProvider dataProvider = new DataProvider();

        for (Team team : dataProvider.createSampleTeams()) {
            teamRepository.add(team);
        }
    }


    private void setupRecyclerView() {
        recyclerTeams.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new TeamAdapter(requireContext(), new ArrayList<>(), (team, position) ->
                Toast.makeText(requireContext(),
                        "Selected: " + team.getName(),
                        Toast.LENGTH_SHORT).show()
        );

        recyclerTeams.setAdapter(adapter);
        adapter.updateItems(teamRepository.getAll());
    }


    private void demonstrateCustomIterator() {
        List<Team> teams = teamRepository.getAll();
        TeamIterator iterator = new TeamIterator(teams);

        while (iterator.hasNext()) {
            Team team = iterator.next();
            System.out.println("Iterator Team: " + team.getName());
        }
    }


    public void filterTeams(String query) {
        if (query == null || query.trim().isEmpty()) {
            adapter.updateItems(teamRepository.getAll());
            return;
        }

        String lowerQuery = query.toLowerCase();
        List<Team> filtered = teamRepository.filter(team ->
                team.getName().toLowerCase().contains(lowerQuery) ||
                        team.getLeague().toLowerCase().contains(lowerQuery) ||
                        team.getCountry().toLowerCase().contains(lowerQuery)
        );

        adapter.updateItems(filtered);
    }
}